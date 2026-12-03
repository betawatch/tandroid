// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class i70 implements wv7 {
    public static final i70 a = new i70();
    public static final kd4 b = kd4.c("timestamp");
    public static final kd4 c = kd4.c(TeXSymbolParser.TYPE_ATTR);
    public static final kd4 d = kd4.c("app");
    public static final kd4 e = kd4.c("device");
    public static final kd4 f = kd4.c("log");
    public static final kd4 g = kd4.c("rollouts");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((q90) u13Var).a);
        q90 q90Var = (q90) u13Var;
        xv7Var.a(c, q90Var.b);
        xv7Var.a(d, q90Var.c);
        xv7Var.a(e, q90Var.d);
        xv7Var.a(f, q90Var.e);
        xv7Var.a(g, q90Var.f);
    }
}
