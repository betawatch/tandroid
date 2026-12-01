// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ri0 {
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
        int i2 = grd.a;
        atd atdVar = qld.c;
        Integer valueOf = Integer.valueOf(i);
        return of4.r("Response Code: ", (!atdVar.containsKey(valueOf) ? qld.b : (qld) atdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
