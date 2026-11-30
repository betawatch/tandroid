// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class s70 implements cu7 {
    public static final s70 a = new s70();
    public static final ub4 b = ub4.c("performance");
    public static final ub4 c = ub4.c("crashlytics");
    public static final ub4 d = ub4.c("sessionSamplingRate");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        f73 f73Var = (f73) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, f73Var.a);
        du7Var.a(c, f73Var.b);
        du7Var.f(d, f73Var.c);
    }
}
