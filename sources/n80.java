// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class n80 implements lw7 {
    public static final n80 a = new n80();
    public static final hd4 b = hd4.c("platform");
    public static final hd4 c = hd4.c("version");
    public static final hd4 d = hd4.c("buildVersion");
    public static final hd4 e = hd4.c("jailbroken");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        g03 g03Var = (g03) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.e(b, ((jb0) g03Var).a);
        jb0 jb0Var = (jb0) g03Var;
        mw7Var.a(c, jb0Var.b);
        mw7Var.a(d, jb0Var.c);
        mw7Var.d(e, jb0Var.d);
    }
}
