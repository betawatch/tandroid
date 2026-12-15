// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class b90 implements fz7 {
    public static final b90 a = new b90();
    public static final re4 b = re4.c("performance");
    public static final re4 c = re4.c("crashlytics");
    public static final re4 d = re4.c("sessionSamplingRate");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        o93 o93Var = (o93) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, o93Var.a);
        gz7Var.a(c, o93Var.b);
        gz7Var.f(d, o93Var.c);
    }
}
