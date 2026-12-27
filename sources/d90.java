// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class d90 implements t68 {
    public static final d90 a = new d90();
    public static final cj4 b = cj4.c("timestamp");
    public static final cj4 c = cj4.c(TeXSymbolParser.TYPE_ATTR);
    public static final cj4 d = cj4.c("app");
    public static final cj4 e = cj4.c("device");
    public static final cj4 f = cj4.c("log");
    public static final cj4 g = cj4.c("rollouts");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        o43 o43Var = (o43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, ((lb0) o43Var).a);
        lb0 lb0Var = (lb0) o43Var;
        u68Var.a(c, lb0Var.b);
        u68Var.a(d, lb0Var.c);
        u68Var.a(e, lb0Var.d);
        u68Var.a(f, lb0Var.e);
        u68Var.a(g, lb0Var.f);
    }
}
