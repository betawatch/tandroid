// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q50 implements cu7 {
    public static final q50 a = new q50();
    public static final ub4 b = ub4.c("arch");
    public static final ub4 c = ub4.c("libraryName");
    public static final ub4 d = ub4.c("buildId");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        lz2 lz2Var = (lz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((g80) lz2Var).a);
        g80 g80Var = (g80) lz2Var;
        du7Var.a(c, g80Var.b);
        du7Var.a(d, g80Var.c);
    }
}
