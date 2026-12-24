// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bl0 {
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
        int i2 = o9e.a;
        hbe hbeVar = z3e.c;
        Integer valueOf = Integer.valueOf(i);
        return yz6.n("Response Code: ", (!hbeVar.containsKey(valueOf) ? z3e.b : (z3e) hbeVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
