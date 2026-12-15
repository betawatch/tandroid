// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class e90 implements fz7 {
    public static final e90 a = new e90();
    public static final re4 b = re4.c("sessionId");
    public static final re4 c = re4.c("firstSessionId");
    public static final re4 d = re4.c("sessionIndex");
    public static final re4 e = re4.c("eventTimestampUs");
    public static final re4 f = re4.c("dataCollectionStatus");
    public static final re4 g = re4.c("firebaseInstallationId");
    public static final re4 h = re4.c("firebaseAuthenticationToken");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        fja fjaVar = (fja) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, fjaVar.a);
        gz7Var.a(c, fjaVar.b);
        gz7Var.e(d, fjaVar.c);
        gz7Var.g(e, fjaVar.d);
        gz7Var.a(f, fjaVar.e);
        gz7Var.a(g, fjaVar.f);
        gz7Var.a(h, fjaVar.g);
    }
}
