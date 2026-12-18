// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bk0 {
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
        int i2 = z6e.a;
        s8e s8eVar = l1e.c;
        Integer valueOf = Integer.valueOf(i);
        return ny6.n("Response Code: ", (!s8eVar.containsKey(valueOf) ? l1e.b : (l1e) s8eVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
