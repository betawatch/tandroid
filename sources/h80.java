// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h80 implements vt7 {
    public static final h80 a = new h80();
    public static final ob4 b = ob4.c("timestamp");
    public static final ob4 c = ob4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ob4 d = ob4.c("app");
    public static final ob4 e = ob4.c("device");
    public static final ob4 f = ob4.c("log");
    public static final ob4 g = ob4.c("rollouts");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        fz2 fz2Var = (fz2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.g(b, ((pa0) fz2Var).a);
        pa0 pa0Var = (pa0) fz2Var;
        wt7Var.a(c, pa0Var.b);
        wt7Var.a(d, pa0Var.c);
        wt7Var.a(e, pa0Var.d);
        wt7Var.a(f, pa0Var.e);
        wt7Var.a(g, pa0Var.f);
    }
}
