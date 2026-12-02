// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i70 implements xv7 {
    public static final i70 a = new i70();
    public static final ld4 b = ld4.c("timestamp");
    public static final ld4 c = ld4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ld4 d = ld4.c("app");
    public static final ld4 e = ld4.c("device");
    public static final ld4 f = ld4.c("log");
    public static final ld4 g = ld4.c("rollouts");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        u13 u13Var = (u13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((q90) u13Var).a);
        q90 q90Var = (q90) u13Var;
        yv7Var.a(c, q90Var.b);
        yv7Var.a(d, q90Var.c);
        yv7Var.a(e, q90Var.d);
        yv7Var.a(f, q90Var.e);
        yv7Var.a(g, q90Var.f);
    }
}
