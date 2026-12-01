// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class f80 implements gv7 {
    public static final f80 a = new f80();
    public static final qc4 b = qc4.c("sessionId");
    public static final qc4 c = qc4.c("firstSessionId");
    public static final qc4 d = qc4.c("sessionIndex");
    public static final qc4 e = qc4.c("eventTimestampUs");
    public static final qc4 f = qc4.c("dataCollectionStatus");
    public static final qc4 g = qc4.c("firebaseInstallationId");
    public static final qc4 h = qc4.c("firebaseAuthenticationToken");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        xea xeaVar = (xea) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, xeaVar.a);
        hv7Var.a(c, xeaVar.b);
        hv7Var.e(d, xeaVar.c);
        hv7Var.g(e, xeaVar.d);
        hv7Var.a(f, xeaVar.e);
        hv7Var.a(g, xeaVar.f);
        hv7Var.a(h, xeaVar.g);
    }
}
