// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class u80 implements fz7 {
    public static final u80 a = new u80();
    public static final re4 b = new re4("currentCacheSizeBytes", o40.o(o40.n(s59.class, new ty(1))));
    public static final re4 c = new re4("maxCacheSizeBytes", o40.o(o40.n(s59.class, new ty(2))));

    @Override // l64
    public final void a(Object obj, Object obj2) {
        bfb bfbVar = (bfb) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, bfbVar.a);
        gz7Var.g(c, bfbVar.b);
    }
}
