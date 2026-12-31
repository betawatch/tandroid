// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n70 implements lw7 {
    public static final n70 a = new n70();
    public static final hd4 b = hd4.c("arch");
    public static final hd4 c = hd4.c("libraryName");
    public static final hd4 d = hd4.c("buildId");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        iz2 iz2Var = (iz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((da0) iz2Var).a);
        da0 da0Var = (da0) iz2Var;
        mw7Var.a(c, da0Var.b);
        mw7Var.a(d, da0Var.c);
    }
}
