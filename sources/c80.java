// default package

import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c80 implements lw7 {
    public static final c80 a = new c80();
    public static final hd4 b = hd4.c(TeXSymbolParser.TYPE_ATTR);
    public static final hd4 c = hd4.c("reason");
    public static final hd4 d = hd4.c("frames");
    public static final hd4 e = hd4.c("causedBy");
    public static final hd4 f = hd4.c("overflowCount");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        tz2 tz2Var = (tz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((va0) tz2Var).a);
        va0 va0Var = (va0) tz2Var;
        mw7Var.a(c, va0Var.b);
        mw7Var.a(d, va0Var.c);
        mw7Var.a(e, va0Var.d);
        mw7Var.e(f, va0Var.e);
    }
}
