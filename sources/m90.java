// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m90 implements j58 {
    public static final m90 a = new m90();
    public static final fi4 b = fi4.c("performance");
    public static final fi4 c = fi4.c("crashlytics");
    public static final fi4 d = fi4.c("sessionSamplingRate");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        ua3 ua3Var = (ua3) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ua3Var.a);
        k58Var.a(c, ua3Var.b);
        k58Var.f(d, ua3Var.c);
    }
}
