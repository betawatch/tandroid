// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class l60 implements us7 {
    public static final l60 a = new l60();
    public static final ob4 b = ob4.c("timestamp");
    public static final ob4 c = ob4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ob4 d = ob4.c("app");
    public static final ob4 e = ob4.c("device");
    public static final ob4 f = ob4.c("log");
    public static final ob4 g = ob4.c("rollouts");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        h03 h03Var = (h03) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.g(b, ((t80) h03Var).a);
        t80 t80Var = (t80) h03Var;
        vs7Var.a(c, t80Var.b);
        vs7Var.a(d, t80Var.c);
        vs7Var.a(e, t80Var.d);
        vs7Var.a(f, t80Var.e);
        vs7Var.a(g, t80Var.f);
    }
}
