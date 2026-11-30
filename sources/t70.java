// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class t70 implements cu7 {
    public static final t70 a = new t70();
    public static final ub4 b = ub4.c("processName");
    public static final ub4 c = ub4.c("pid");
    public static final ub4 d = ub4.c("importance");
    public static final ub4 e = ub4.c("defaultProcess");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        as8 as8Var = (as8) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, as8Var.a);
        du7Var.e(c, as8Var.b);
        du7Var.e(d, as8Var.c);
        du7Var.d(e, as8Var.d);
    }
}
