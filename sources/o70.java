// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class o70 implements nx7 {
    public static final o70 a = new o70();
    public static final yd4 b = yd4.c("timestamp");
    public static final yd4 c = yd4.c(TeXSymbolParser.TYPE_ATTR);
    public static final yd4 d = yd4.c("app");
    public static final yd4 e = yd4.c("device");
    public static final yd4 f = yd4.c("log");
    public static final yd4 g = yd4.c("rollouts");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, ((w90) z13Var).a);
        w90 w90Var = (w90) z13Var;
        ox7Var.a(c, w90Var.b);
        ox7Var.a(d, w90Var.c);
        ox7Var.a(e, w90Var.d);
        ox7Var.a(f, w90Var.e);
        ox7Var.a(g, w90Var.f);
    }
}
