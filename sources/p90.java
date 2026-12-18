// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p90 implements j58 {
    public static final p90 a = new p90();
    public static final fi4 b = fi4.c("sessionId");
    public static final fi4 c = fi4.c("firstSessionId");
    public static final fi4 d = fi4.c("sessionIndex");
    public static final fi4 e = fi4.c("eventTimestampUs");
    public static final fi4 f = fi4.c("dataCollectionStatus");
    public static final fi4 g = fi4.c("firebaseInstallationId");
    public static final fi4 h = fi4.c("firebaseAuthenticationToken");

    @Override // g94
    public final void a(Object obj, Object obj2) {
        fra fraVar = (fra) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, fraVar.a);
        k58Var.a(c, fraVar.b);
        k58Var.e(d, fraVar.c);
        k58Var.g(e, fraVar.d);
        k58Var.a(f, fraVar.e);
        k58Var.a(g, fraVar.f);
        k58Var.a(h, fraVar.g);
    }
}
