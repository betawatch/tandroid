// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b80 implements lw7 {
    public static final b80 a = new b80();
    public static final hd4 b = hd4.c("threads");
    public static final hd4 c = hd4.c("exception");
    public static final hd4 d = hd4.c("appExitInfo");
    public static final hd4 e = hd4.c("profilingManagerInfo");
    public static final hd4 f = hd4.c("signal");
    public static final hd4 g = hd4.c("binaries");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        xz2 xz2Var = (xz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((ta0) xz2Var).a);
        ta0 ta0Var = (ta0) xz2Var;
        mw7Var.a(c, ta0Var.b);
        mw7Var.a(d, ta0Var.c);
        mw7Var.a(e, ta0Var.d);
        mw7Var.a(f, ta0Var.e);
        mw7Var.a(g, ta0Var.f);
    }
}
