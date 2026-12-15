// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c90 implements fz7 {
    public static final c90 a = new c90();
    public static final re4 b = re4.c("processName");
    public static final re4 c = re4.c("pid");
    public static final re4 d = re4.c("importance");
    public static final re4 e = re4.c("defaultProcess");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        gx8 gx8Var = (gx8) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, gx8Var.a);
        gz7Var.e(c, gx8Var.b);
        gz7Var.e(d, gx8Var.c);
        gz7Var.d(e, gx8Var.d);
    }
}
