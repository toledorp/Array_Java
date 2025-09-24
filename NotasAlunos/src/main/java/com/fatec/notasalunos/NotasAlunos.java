/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.fatec.notasalunos;

/**
 *
 * @author fatec-dsm2
 */
public class NotasAlunos {
    
    private double[] notas;
    
    public void setNotas(double[]notas){
        this.notas = notas;
    }
    
    public void calcularMedia(){
        if(notas == null || notas.length == 0){
            System.out.println("Nenhuma nota cadastrada!");
            return;
        }
        
        double soma = 0;
        for(double nota : notas){
            soma += nota;
        }
        
        double media = soma / notas.length;
        System.out.println("Media das notas: " + media);
    }

    public static void main(String[] args) {
        NotasAlunos notas = new NotasAlunos();
        notas.setNotas(new double[]{7.5, 8.0, 6.0, 9.0, 5.5});
        notas.calcularMedia();
    }
}
