package com.example.bmi

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import java.text.DecimalFormat

class BMIViewModel: ViewModel() {
    var heightInput: String by mutableStateOf("")
    var weightInput: String by mutableStateOf("")
    val height:Float get() = heightInput.toFloatOrNull() ?: 0.0f
    val weight:Int get() = weightInput.toIntOrNull() ?: 0
    val bmi:Float get() = if (weight > 0 && height > 0) weight / (height * height) else 0.0f
    val bmiFormatted:String get() = DecimalFormat("0.00").format(bmi)
}