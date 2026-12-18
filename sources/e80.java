// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e80 implements j58 {
    public static final e80 a = new e80();
    public static final fi4 b = fi4.c("batteryLevel");
    public static final fi4 c = fi4.c("batteryVelocity");
    public static final fi4 d = fi4.c("proximityOn");
    public static final fi4 e = fi4.c("orientation");
    public static final fi4 f = fi4.c("ramUsed");
    public static final fi4 g = fi4.c("diskUsed");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        o33 o33Var = (o33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ((za0) o33Var).a);
        za0 za0Var = (za0) o33Var;
        k58Var.e(c, za0Var.b);
        k58Var.d(d, za0Var.c);
        k58Var.e(e, za0Var.d);
        k58Var.g(f, za0Var.e);
        k58Var.g(g, za0Var.f);
    }
}
