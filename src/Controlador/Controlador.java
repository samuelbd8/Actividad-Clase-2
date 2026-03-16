/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controlador;

import Modelo.NotaModelo;
import Vista.Vista;


/**
 *
 * @author samue
 */
public class Controlador {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Vista vista = new Vista();
        NotaModelo modelo = new NotaModelo();
        
        int nota = vista.pedirNota();
        
        modelo.setNota(nota);
        
        String resultado = modelo.clasificarNota();
        
        vista.mostrarResultado(resultado);
        // TODO code application logic here
    }
    
}
