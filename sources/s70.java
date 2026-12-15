// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s70 implements fz7 {
    public static final s70 a = new s70();
    public static final re4 b = re4.c("processName");
    public static final re4 c = re4.c("pid");
    public static final re4 d = re4.c("importance");
    public static final re4 e = re4.c("defaultProcess");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        h23 h23Var = (h23) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((ma0) h23Var).a);
        ma0 ma0Var = (ma0) h23Var;
        gz7Var.e(c, ma0Var.b);
        gz7Var.e(d, ma0Var.c);
        gz7Var.d(e, ma0Var.d);
    }
}
