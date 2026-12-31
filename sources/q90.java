// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q90 implements lw7 {
    public static final q90 a = new q90();
    public static final hd4 b = hd4.c("processName");
    public static final hd4 c = hd4.c("pid");
    public static final hd4 d = hd4.c("importance");
    public static final hd4 e = hd4.c("defaultProcess");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        pt8 pt8Var = (pt8) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, pt8Var.a);
        mw7Var.e(c, pt8Var.b);
        mw7Var.e(d, pt8Var.c);
        mw7Var.d(e, pt8Var.d);
    }
}
