// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class c70 implements xv7 {
    public static final c70 a = new c70();
    public static final ld4 b = ld4.c(TeXSymbolParser.TYPE_ATTR);
    public static final ld4 c = ld4.c("reason");
    public static final ld4 d = ld4.c("frames");
    public static final ld4 e = ld4.c("causedBy");
    public static final ld4 f = ld4.c("overflowCount");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, ((v90) i13Var).a);
        v90 v90Var = (v90) i13Var;
        yv7Var.a(c, v90Var.b);
        yv7Var.a(d, v90Var.c);
        yv7Var.a(e, v90Var.d);
        yv7Var.e(f, v90Var.e);
    }
}
