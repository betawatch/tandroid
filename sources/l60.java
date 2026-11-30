// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l60 implements cu7 {
    public static final l60 a = new l60();
    public static final ub4 b = ub4.c("timestamp");
    public static final ub4 c = ub4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ub4 d = ub4.c("app");
    public static final ub4 e = ub4.c("device");
    public static final ub4 f = ub4.c("log");
    public static final ub4 g = ub4.c("rollouts");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        i03 i03Var = (i03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.g(b, ((t80) i03Var).a);
        t80 t80Var = (t80) i03Var;
        du7Var.a(c, t80Var.b);
        du7Var.a(d, t80Var.c);
        du7Var.a(e, t80Var.d);
        du7Var.a(f, t80Var.e);
        du7Var.a(g, t80Var.f);
    }
}
