// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n70 implements iz7 {
    public static final n70 a = new n70();
    public static final se4 b = se4.c("threads");
    public static final se4 c = se4.c("exception");
    public static final se4 d = se4.c("appExitInfo");
    public static final se4 e = se4.c("profilingManagerInfo");
    public static final se4 f = se4.c("signal");
    public static final se4 g = se4.c("binaries");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        g23 g23Var = (g23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((fa0) g23Var).a);
        fa0 fa0Var = (fa0) g23Var;
        jz7Var.a(c, fa0Var.b);
        jz7Var.a(d, fa0Var.c);
        jz7Var.a(e, fa0Var.d);
        jz7Var.a(f, fa0Var.e);
        jz7Var.a(g, fa0Var.f);
    }
}
