// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d80 implements j58 {
    public static final d80 a = new d80();
    public static final fi4 b = fi4.c("processName");
    public static final fi4 c = fi4.c("pid");
    public static final fi4 d = fi4.c("importance");
    public static final fi4 e = fi4.c("defaultProcess");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        m33 m33Var = (m33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ((xa0) m33Var).a);
        xa0 xa0Var = (xa0) m33Var;
        k58Var.e(c, xa0Var.b);
        k58Var.e(d, xa0Var.c);
        k58Var.d(e, xa0Var.d);
    }
}
