// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n60 implements cu7 {
    public static final n60 a = new n60();
    public static final ub4 b = ub4.c("rolloutVariant");
    public static final ub4 c = ub4.c("parameterKey");
    public static final ub4 d = ub4.c("parameterValue");
    public static final ub4 e = ub4.c("templateVersion");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        g03 g03Var = (g03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((i90) g03Var).a);
        i90 i90Var = (i90) g03Var;
        du7Var.a(c, i90Var.b);
        du7Var.a(d, i90Var.c);
        du7Var.g(e, i90Var.d);
    }
}
