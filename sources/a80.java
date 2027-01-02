// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a80 implements vt7 {
    public static final a80 a = new a80();
    public static final ob4 b = ob4.c("threads");
    public static final ob4 c = ob4.c("exception");
    public static final ob4 d = ob4.c("appExitInfo");
    public static final ob4 e = ob4.c("profilingManagerInfo");
    public static final ob4 f = ob4.c("signal");
    public static final ob4 g = ob4.c("binaries");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        xy2 xy2Var = (xy2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((sa0) xy2Var).a);
        sa0 sa0Var = (sa0) xy2Var;
        wt7Var.a(c, sa0Var.b);
        wt7Var.a(d, sa0Var.c);
        wt7Var.a(e, sa0Var.d);
        wt7Var.a(f, sa0Var.e);
        wt7Var.a(g, sa0Var.f);
    }
}
