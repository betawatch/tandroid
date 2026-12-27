// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ka0 implements f68 {
    public static final ka0 a = new ka0();
    public static final bj4 b = bj4.c("performance");
    public static final bj4 c = bj4.c("crashlytics");
    public static final bj4 d = bj4.c("sessionSamplingRate");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        pb3 pb3Var = (pb3) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, pb3Var.a);
        g68Var.a(c, pb3Var.b);
        g68Var.f(d, pb3Var.c);
    }
}
