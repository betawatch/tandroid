// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l70 implements et7 {
    public static final l70 a = new l70();
    public static final vb4 b = vb4.c("timestamp");
    public static final vb4 c = vb4.c(TeXSymbolParser.TYPE_ATTR);
    public static final vb4 d = vb4.c("app");
    public static final vb4 e = vb4.c("device");
    public static final vb4 f = vb4.c("log");
    public static final vb4 g = vb4.c("rollouts");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        d13 d13Var = (d13) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, ((t90) d13Var).a);
        t90 t90Var = (t90) d13Var;
        ft7Var.a(c, t90Var.b);
        ft7Var.a(d, t90Var.c);
        ft7Var.a(e, t90Var.d);
        ft7Var.a(f, t90Var.e);
        ft7Var.a(g, t90Var.f);
    }
}
