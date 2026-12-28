// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g80 implements mz7 {
    public static final g80 a = new g80();
    public static final kf4 b = kf4.c("threads");
    public static final kf4 c = kf4.c("exception");
    public static final kf4 d = kf4.c("appExitInfo");
    public static final kf4 e = kf4.c("profilingManagerInfo");
    public static final kf4 f = kf4.c("signal");
    public static final kf4 g = kf4.c("binaries");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        l13 l13Var = (l13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((ya0) l13Var).a);
        ya0 ya0Var = (ya0) l13Var;
        nz7Var.a(c, ya0Var.b);
        nz7Var.a(d, ya0Var.c);
        nz7Var.a(e, ya0Var.d);
        nz7Var.a(f, ya0Var.e);
        nz7Var.a(g, ya0Var.f);
    }
}
