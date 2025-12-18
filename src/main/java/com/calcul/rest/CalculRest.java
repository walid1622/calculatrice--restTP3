package com.calcul.rest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.calcul.metier.Calculatrice;

@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {
    Calculatrice c=new Calculatrice();

    @GET @Path("/add")
    public double add(@QueryParam("a") double a,@QueryParam("b") double b){return c.addition(a,b);}

    @GET @Path("/sub")
    public double sub(@QueryParam("a") double a,@QueryParam("b") double b){return c.soustraction(a,b);}

    @GET @Path("/mul")
    public double mul(@QueryParam("a") double a,@QueryParam("b") double b){return c.multiplication(a,b);}

    @GET @Path("/div")
    public double div(@QueryParam("a") double a,@QueryParam("b") double b){return c.division(a,b);}
}