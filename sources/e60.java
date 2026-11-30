// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e60 implements us7 {
    public static final e60 a = new e60();
    public static final ob4 b = ob4.c("threads");
    public static final ob4 c = ob4.c("exception");
    public static final ob4 d = ob4.c("appExitInfo");
    public static final ob4 e = ob4.c("profilingManagerInfo");
    public static final ob4 f = ob4.c("signal");
    public static final ob4 g = ob4.c("binaries");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        zz2 zz2Var = (zz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((w80) zz2Var).a);
        w80 w80Var = (w80) zz2Var;
        vs7Var.a(c, w80Var.b);
        vs7Var.a(d, w80Var.c);
        vs7Var.a(e, w80Var.d);
        vs7Var.a(f, w80Var.e);
        vs7Var.a(g, w80Var.f);
    }
}
