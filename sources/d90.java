// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d90 implements f68 {
    public static final d90 a = new d90();
    public static final bj4 b = bj4.c("timestamp");
    public static final bj4 c = bj4.c(TeXSymbolParser.TYPE_ATTR);
    public static final bj4 d = bj4.c("app");
    public static final bj4 e = bj4.c("device");
    public static final bj4 f = bj4.c("log");
    public static final bj4 g = bj4.c("rollouts");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        n43 n43Var = (n43) obj;
        g68 g68Var = (g68) obj2;
        g68Var.g(b, ((lb0) n43Var).a);
        lb0 lb0Var = (lb0) n43Var;
        g68Var.a(c, lb0Var.b);
        g68Var.a(d, lb0Var.c);
        g68Var.a(e, lb0Var.d);
        g68Var.a(f, lb0Var.e);
        g68Var.a(g, lb0Var.f);
    }
}
