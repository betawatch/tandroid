// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ej0 {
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
        int i2 = gsd.a;
        ztd ztdVar = qmd.c;
        Integer valueOf = Integer.valueOf(i);
        return ig4.q("Response Code: ", (!ztdVar.containsKey(valueOf) ? qmd.b : (qmd) ztdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
