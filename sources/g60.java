// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g60 implements cu7 {
    public static final g60 a = new g60();
    public static final ub4 b = ub4.c("name");
    public static final ub4 c = ub4.c("code");
    public static final ub4 d = ub4.c("address");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        xz2 xz2Var = (xz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((z80) xz2Var).a);
        z80 z80Var = (z80) xz2Var;
        du7Var.a(c, z80Var.b);
        du7Var.g(d, z80Var.c);
    }
}
