// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pa0 implements k68 {
    public static final pa0 a = new pa0();
    public static final hj4 b = hj4.c("sessionId");
    public static final hj4 c = hj4.c("firstSessionId");
    public static final hj4 d = hj4.c("sessionIndex");
    public static final hj4 e = hj4.c("eventTimestampUs");
    public static final hj4 f = hj4.c("dataCollectionStatus");
    public static final hj4 g = hj4.c("firebaseInstallationId");
    public static final hj4 h = hj4.c("firebaseAuthenticationToken");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        wra wraVar = (wra) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, wraVar.a);
        l68Var.a(c, wraVar.b);
        l68Var.e(d, wraVar.c);
        l68Var.g(e, wraVar.d);
        l68Var.a(f, wraVar.e);
        l68Var.a(g, wraVar.f);
        l68Var.a(h, wraVar.g);
    }
}
