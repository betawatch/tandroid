// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pa0 implements y68 {
    public static final pa0 a = new pa0();
    public static final jj4 b = jj4.c("sessionId");
    public static final jj4 c = jj4.c("firstSessionId");
    public static final jj4 d = jj4.c("sessionIndex");
    public static final jj4 e = jj4.c("eventTimestampUs");
    public static final jj4 f = jj4.c("dataCollectionStatus");
    public static final jj4 g = jj4.c("firebaseInstallationId");
    public static final jj4 h = jj4.c("firebaseAuthenticationToken");

    @Override // na4
    public final void a(Object obj, Object obj2) {
        wsa wsaVar = (wsa) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, wsaVar.a);
        z68Var.a(c, wsaVar.b);
        z68Var.e(d, wsaVar.c);
        z68Var.g(e, wsaVar.d);
        z68Var.a(f, wsaVar.e);
        z68Var.a(g, wsaVar.f);
        z68Var.a(h, wsaVar.g);
    }
}
