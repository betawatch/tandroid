// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c70 implements wv7 {
    public static final c70 a = new c70();
    public static final kd4 b = kd4.c(TeXSymbolParser.TYPE_ATTR);
    public static final kd4 c = kd4.c("reason");
    public static final kd4 d = kd4.c("frames");
    public static final kd4 e = kd4.c("causedBy");
    public static final kd4 f = kd4.c("overflowCount");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        xv7Var.a(c, v90Var.b);
        xv7Var.a(d, v90Var.c);
        xv7Var.a(e, v90Var.d);
        xv7Var.e(f, v90Var.e);
    }
}
