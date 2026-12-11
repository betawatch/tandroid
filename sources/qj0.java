// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qj0 {
    public int a;
    public int b;
    public String c;

    public static h1 a() {
        h1 h1Var = new h1();
        h1Var.b = 0;
        h1Var.c = "";
        return h1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = nud.a;
        gwd gwdVar = xod.c;
        Integer valueOf = Integer.valueOf(i);
        return ah4.q("Response Code: ", (!gwdVar.containsKey(valueOf) ? xod.b : (xod) gwdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
