// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fj0 {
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
        return en4.q("Response Code: ", (!ztdVar.containsKey(valueOf) ? qmd.b : (qmd) ztdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
