// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u70 implements m08 {
    public static final u70 a = new u70();
    public static final pe4 b = pe4.c("timestamp");
    public static final pe4 c = pe4.c(TeXSymbolParser.TYPE_ATTR);
    public static final pe4 d = pe4.c("app");
    public static final pe4 e = pe4.c("device");
    public static final pe4 f = pe4.c("log");
    public static final pe4 g = pe4.c("rollouts");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        m23 m23Var = (m23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ((ca0) m23Var).a);
        ca0 ca0Var = (ca0) m23Var;
        n08Var.a(c, ca0Var.b);
        n08Var.a(d, ca0Var.c);
        n08Var.a(e, ca0Var.d);
        n08Var.a(f, ca0Var.e);
        n08Var.a(g, ca0Var.f);
    }
}
