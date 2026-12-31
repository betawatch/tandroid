// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a80 implements lw7 {
    public static final a80 a = new a80();
    public static final hd4 b = hd4.c("baseAddress");
    public static final hd4 c = hd4.c("size");
    public static final hd4 d = hd4.c("name");
    public static final hd4 e = hd4.c("uuid");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        sz2 sz2Var = (sz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((ua0) sz2Var).a);
        ua0 ua0Var = (ua0) sz2Var;
        mw7Var.g(c, ua0Var.b);
        mw7Var.a(d, ua0Var.c);
        String str = ua0Var.d;
        mw7Var.a(e, str != null ? str.getBytes(j03.a) : null);
    }
}
