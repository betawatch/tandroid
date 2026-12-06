// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h70 implements nx7 {
    public static final h70 a = new h70();
    public static final yd4 b = yd4.c("threads");
    public static final yd4 c = yd4.c("exception");
    public static final yd4 d = yd4.c("appExitInfo");
    public static final yd4 e = yd4.c("profilingManagerInfo");
    public static final yd4 f = yd4.c("signal");
    public static final yd4 g = yd4.c("binaries");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((z90) r13Var).a);
        z90 z90Var = (z90) r13Var;
        ox7Var.a(c, z90Var.b);
        ox7Var.a(d, z90Var.c);
        ox7Var.a(e, z90Var.d);
        ox7Var.a(f, z90Var.e);
        ox7Var.a(g, z90Var.f);
    }
}
