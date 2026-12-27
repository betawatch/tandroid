// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class na0 implements f68 {
    public static final na0 a = new na0();
    public static final bj4 b = bj4.c("sessionId");
    public static final bj4 c = bj4.c("firstSessionId");
    public static final bj4 d = bj4.c("sessionIndex");
    public static final bj4 e = bj4.c("eventTimestampUs");
    public static final bj4 f = bj4.c("dataCollectionStatus");
    public static final bj4 g = bj4.c("firebaseInstallationId");
    public static final bj4 h = bj4.c("firebaseAuthenticationToken");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        pra praVar = (pra) obj;
        g68 g68Var = (g68) obj2;
        g68Var.a(b, praVar.a);
        g68Var.a(c, praVar.b);
        g68Var.e(d, praVar.c);
        g68Var.g(e, praVar.d);
        g68Var.a(f, praVar.e);
        g68Var.a(g, praVar.f);
        g68Var.a(h, praVar.g);
    }
}
