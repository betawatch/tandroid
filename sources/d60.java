// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d60 implements cu7 {
    public static final d60 a = new d60();
    public static final ub4 b = ub4.c("baseAddress");
    public static final ub4 c = ub4.c("size");
    public static final ub4 d = ub4.c("name");
    public static final ub4 e = ub4.c("uuid");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        vz2 vz2Var = (vz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.g(b, ((x80) vz2Var).a);
        x80 x80Var = (x80) vz2Var;
        du7Var.g(c, x80Var.b);
        du7Var.a(d, x80Var.c);
        String str = x80Var.d;
        du7Var.a(e, str != null ? str.getBytes(m03.a) : null);
    }
}
