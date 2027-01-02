// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b80 implements vt7 {
    public static final b80 a = new b80();
    public static final ob4 b = ob4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ob4 c = ob4.c("reason");
    public static final ob4 d = ob4.c("frames");
    public static final ob4 e = ob4.c("causedBy");
    public static final ob4 f = ob4.c("overflowCount");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        ty2 ty2Var = (ty2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((ua0) ty2Var).a);
        ua0 ua0Var = (ua0) ty2Var;
        wt7Var.a(c, ua0Var.b);
        wt7Var.a(d, ua0Var.c);
        wt7Var.a(e, ua0Var.d);
        wt7Var.e(f, ua0Var.e);
    }
}
