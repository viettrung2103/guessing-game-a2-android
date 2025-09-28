package com.example.guessgamea2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.guessgamea2.ui.theme.GuessGameA2Theme
import java.lang.Math.random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuessGameA2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    GuessNumLayout()
                }
            }
        }
    }
}

@Composable
fun GuessNumLayout(modifier: Modifier = Modifier){

    val SECRET_NUM by rememberSaveable { mutableStateOf(generateSecretNum()) }
    var guessInput by rememberSaveable { mutableStateOf("") }
    val guessNum = guessInput.toIntOrNull() ?: 0

    Column (
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = stringResource(R.string.question),
            modifier = Modifier
                .padding(top = 16.dp, bottom = 40.dp)
                .align(alignment = Alignment.Start)
        )
        GuessNumberField(
            value = guessInput,
            onValueChange = { guessInput = it },
            modifier = Modifier.padding(14.dp)
        )
        ResultText(
            guessNum = guessNum,
            secretNum = SECRET_NUM,
            modifier = modifier
        )
    }
}

@Composable
fun GuessNumberField(
    value: String,
    onValueChange: (String)-> Unit,
    modifier: Modifier = Modifier,
){
    TextField(
        label = {Text(stringResource(R.string.guess_num_label))},
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        modifier = modifier,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        )
    )
}

@Composable
fun ResultText(
    guessNum: Int,
    secretNum:Int,

    modifier: Modifier = Modifier){
   val  isCorrect = checkCorrect(guessNum,secretNum)
    if ( isCorrect){
        Text(
            text = stringResource(R.string.correct_answer, guessNum),
            modifier = Modifier
                .padding(14.dp)
        )
    } else{
        if (1> guessNum || guessNum > 100){
            Text(
                text = stringResource(R.string.invalid_answer, guessNum),
                modifier = Modifier
                    .padding(14.dp)
            )
        }else{
            if (guessNum > secretNum){
                Text(
                    text = stringResource(R.string.more_wrong_answer,guessNum),
                    modifier = Modifier
                        .padding(14.dp)
                )
            } else {
                Text(
                    text = stringResource(R.string.less_wrong_answer,guessNum),
                    modifier = Modifier
                        .padding(14.dp)
                )
            }
        }
    }
}



private fun generateSecretNum():Int{
    return (1..100).random()
}

private fun checkCorrect(checkingNum:Int, secretNum: Int): Boolean{
    return checkingNum == secretNum
}

@Preview(showBackground = true)
@Composable
fun GuessGamePreview() {
    GuessGameA2Theme {
        GuessNumLayout()
    }
}