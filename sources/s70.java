// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s70 implements m08 {
    public static final s70 a = new s70();
    public static final pe4 b = pe4.c("processName");
    public static final pe4 c = pe4.c("pid");
    public static final pe4 d = pe4.c("importance");
    public static final pe4 e = pe4.c("defaultProcess");

    @Override // k64
    public final void a(Object obj, Object obj2) {
        f23 f23Var = (f23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((ma0) f23Var).a);
        ma0 ma0Var = (ma0) f23Var;
        n08Var.e(c, ma0Var.b);
        n08Var.e(d, ma0Var.c);
        n08Var.d(e, ma0Var.d);
    }
}
