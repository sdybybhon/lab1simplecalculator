package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.FragmentMainBinding
import net.objecthunter.exp4j.ExpressionBuilder

class MainFragment : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.b0.setOnClickListener { appendToOperation("0") }
        binding.b1.setOnClickListener { appendToOperation("1") }
        binding.b2.setOnClickListener { appendToOperation("2") }
        binding.b3.setOnClickListener { appendToOperation("3") }
        binding.b4.setOnClickListener { appendToOperation("4") }
        binding.b5.setOnClickListener { appendToOperation("5") }
        binding.b6.setOnClickListener { appendToOperation("6") }
        binding.b7.setOnClickListener { appendToOperation("7") }
        binding.b8.setOnClickListener { appendToOperation("8") }
        binding.b9.setOnClickListener { appendToOperation("9") }
        binding.b000.setOnClickListener { appendToOperation("000") }

        binding.bMultiply.setOnClickListener { appendToOperation("x") }
        binding.bDivide.setOnClickListener { appendToOperation("/") }
        binding.bPlus.setOnClickListener { appendToOperation("+") }
        binding.bMinus.setOnClickListener { appendToOperation("-") }
        binding.bDecimal.setOnClickListener { appendToOperation(".") }
        binding.bPower.setOnClickListener { appendToOperation("^") }

        binding.bAc.setOnClickListener {
            binding.operation.text = ""
            binding.result.text = ""
        }

        binding.bC.setOnClickListener {
            val currentText = binding.operation.text.toString()
            if (currentText.isNotEmpty()) {
                binding.operation.text = currentText.substring(0, currentText.length - 1)
            }
        }

        binding.bEquals.setOnClickListener {
            val operationText = binding.operation.text.toString()
            if (operationText.isNotEmpty()) {
                try {
                    val expression = operationText
                        .replace("x", "*")

                    val expr = ExpressionBuilder(expression).build()
                    val evalResult = expr.evaluate()

                    val longRes = evalResult.toLong()
                    if (longRes.toDouble() == evalResult) {
                        binding.result.text = longRes.toString()
                    } else {
                        binding.result.text = String.format("%.10f", evalResult)
                            .trimEnd('0')
                            .trimEnd('.')
                    }

                } catch (e: Exception) {
                    binding.result.text = "Error"
                }
            }
        }

        binding.result.setOnClickListener {
            val resultText = binding.result.text.toString()
            if (resultText != "Error" && resultText.isNotEmpty()) {
                binding.operation.text = resultText
                binding.result.text = ""
            }
        }
    }

    private fun appendToOperation(text: String) {
        val current = binding.operation.text.toString()
        binding.operation.text = current + text
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}