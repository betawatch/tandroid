// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h60 implements cu7 {
    public static final h60 a = new h60();
    public static final ub4 b = ub4.c("name");
    public static final ub4 c = ub4.c("importance");
    public static final ub4 d = ub4.c("frames");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        zz2 zz2Var = (zz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((a90) zz2Var).a);
        a90 a90Var = (a90) zz2Var;
        du7Var.e(c, a90Var.b);
        du7Var.a(d, a90Var.c);
    }
}
