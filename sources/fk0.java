// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class fk0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        g1 g1Var = new g1();
        g1Var.b = 0;
        g1Var.c = "";
        return g1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = djg.a;
        wkg wkgVar = odg.c;
        Integer valueOf = Integer.valueOf(i);
        return ss6.p("Response Code: ", (!wkgVar.containsKey(valueOf) ? odg.b : (odg) wkgVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
