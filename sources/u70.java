// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class u70 implements gz7 {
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
        hz7 hz7Var = (hz7) obj2;
        hz7Var.g(b, ((ca0) o23Var).a);
        ca0 ca0Var = (ca0) o23Var;
        hz7Var.a(c, ca0Var.b);
        hz7Var.a(d, ca0Var.c);
        hz7Var.a(e, ca0Var.d);
        hz7Var.a(f, ca0Var.e);
        hz7Var.a(g, ca0Var.f);
    }
}
