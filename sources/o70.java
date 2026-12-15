// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o70 implements gz7 {
    public static final o70 a = new o70();
    public static final se4 b = se4.c(TeXSymbolParser.TYPE_ATTR);
    public static final se4 c = se4.c("reason");
    public static final se4 d = se4.c("frames");
    public static final se4 e = se4.c("causedBy");
    public static final se4 f = se4.c("overflowCount");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        c23 c23Var = (c23) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((ha0) c23Var).a);
        ha0 ha0Var = (ha0) c23Var;
        hz7Var.a(c, ha0Var.b);
        hz7Var.a(d, ha0Var.c);
        hz7Var.a(e, ha0Var.d);
        hz7Var.e(f, ha0Var.e);
    }
}
