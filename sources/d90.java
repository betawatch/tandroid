// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d90 implements fy7 {
    public static final d90 a = new d90();
    public static final be4 b = be4.c("sessionId");
    public static final be4 c = be4.c("firstSessionId");
    public static final be4 d = be4.c("sessionIndex");
    public static final be4 e = be4.c("eventTimestampUs");
    public static final be4 f = be4.c("dataCollectionStatus");
    public static final be4 g = be4.c("firebaseInstallationId");
    public static final be4 h = be4.c("firebaseAuthenticationToken");

    @Override // v54
    public final void a(Object obj, Object obj2) {
        sha shaVar = (sha) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.a(b, shaVar.a);
        gy7Var.a(c, shaVar.b);
        gy7Var.e(d, shaVar.c);
        gy7Var.g(e, shaVar.d);
        gy7Var.a(f, shaVar.e);
        gy7Var.a(g, shaVar.f);
        gy7Var.a(h, shaVar.g);
    }
}
