// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f80 implements j58 {
    public static final f80 a = new f80();
    public static final fi4 b = fi4.c("timestamp");
    public static final fi4 c = fi4.c(TeXSymbolParser.TYPE_ATTR);
    public static final fi4 d = fi4.c("app");
    public static final fi4 e = fi4.c("device");
    public static final fi4 f = fi4.c("log");
    public static final fi4 g = fi4.c("rollouts");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        t33 t33Var = (t33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((na0) t33Var).a);
        na0 na0Var = (na0) t33Var;
        k58Var.a(c, na0Var.b);
        k58Var.a(d, na0Var.c);
        k58Var.a(e, na0Var.d);
        k58Var.a(f, na0Var.e);
        k58Var.a(g, na0Var.f);
    }
}
