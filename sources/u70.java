// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u70 implements iz7 {
    public static final u70 a = new u70();
    public static final se4 b = se4.c("timestamp");
    public static final se4 c = se4.c(TeXSymbolParser.TYPE_ATTR);
    public static final se4 d = se4.c("app");
    public static final se4 e = se4.c("device");
    public static final se4 f = se4.c("log");
    public static final se4 g = se4.c("rollouts");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        jz7Var.a(c, ca0Var.b);
        jz7Var.a(d, ca0Var.c);
        jz7Var.a(e, ca0Var.d);
        jz7Var.a(f, ca0Var.e);
        jz7Var.a(g, ca0Var.f);
    }
}
