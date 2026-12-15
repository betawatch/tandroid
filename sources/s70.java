// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s70 implements iz7 {
    public static final s70 a = new s70();
    public static final se4 b = se4.c("processName");
    public static final se4 c = se4.c("pid");
    public static final se4 d = se4.c("importance");
    public static final se4 e = se4.c("defaultProcess");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((ma0) h23Var).a);
        ma0 ma0Var = (ma0) h23Var;
        jz7Var.e(c, ma0Var.b);
        jz7Var.e(d, ma0Var.c);
        jz7Var.d(e, ma0Var.d);
    }
}
