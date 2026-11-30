// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e60 implements cu7 {
    public static final e60 a = new e60();
    public static final ub4 b = ub4.c("threads");
    public static final ub4 c = ub4.c("exception");
    public static final ub4 d = ub4.c("appExitInfo");
    public static final ub4 e = ub4.c("profilingManagerInfo");
    public static final ub4 f = ub4.c("signal");
    public static final ub4 g = ub4.c("binaries");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        a03 a03Var = (a03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((w80) a03Var).a);
        w80 w80Var = (w80) a03Var;
        du7Var.a(c, w80Var.b);
        du7Var.a(d, w80Var.c);
        du7Var.a(e, w80Var.d);
        du7Var.a(f, w80Var.e);
        du7Var.a(g, w80Var.f);
    }
}
