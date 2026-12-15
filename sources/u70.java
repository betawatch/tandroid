// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u70 implements cz7 {
    public static final u70 a = new u70();
    public static final pe4 b = pe4.c("timestamp");
    public static final pe4 c = pe4.c(TeXSymbolParser.TYPE_ATTR);
    public static final pe4 d = pe4.c("app");
    public static final pe4 e = pe4.c("device");
    public static final pe4 f = pe4.c("log");
    public static final pe4 g = pe4.c("rollouts");

    @Override // j64
    public final void a(Object obj, Object obj2) {
        o23 o23Var = (o23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        dz7Var.a(c, ca0Var.b);
        dz7Var.a(d, ca0Var.c);
        dz7Var.a(e, ca0Var.d);
        dz7Var.a(f, ca0Var.e);
        dz7Var.a(g, ca0Var.f);
    }
}
