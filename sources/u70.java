// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class u70 implements fz7 {
    public static final u70 a = new u70();
    public static final re4 b = re4.c("timestamp");
    public static final re4 c = re4.c(TeXSymbolParser.TYPE_ATTR);
    public static final re4 d = re4.c("app");
    public static final re4 e = re4.c("device");
    public static final re4 f = re4.c("log");
    public static final re4 g = re4.c("rollouts");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        gz7Var.a(c, ca0Var.b);
        gz7Var.a(d, ca0Var.c);
        gz7Var.a(e, ca0Var.d);
        gz7Var.a(f, ca0Var.e);
        gz7Var.a(g, ca0Var.f);
    }
}
