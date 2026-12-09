// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d90 implements sy7 {
    public static final d90 a = new d90();
    public static final ce4 b = ce4.c("sessionId");
    public static final ce4 c = ce4.c("firstSessionId");
    public static final ce4 d = ce4.c("sessionIndex");
    public static final ce4 e = ce4.c("eventTimestampUs");
    public static final ce4 f = ce4.c("dataCollectionStatus");
    public static final ce4 g = ce4.c("firebaseInstallationId");
    public static final ce4 h = ce4.c("firebaseAuthenticationToken");

    @Override // x54
    public final void a(Object obj, Object obj2) {
        aia aiaVar = (aia) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, aiaVar.a);
        ty7Var.a(c, aiaVar.b);
        ty7Var.e(d, aiaVar.c);
        ty7Var.g(e, aiaVar.d);
        ty7Var.a(f, aiaVar.e);
        ty7Var.a(g, aiaVar.f);
        ty7Var.a(h, aiaVar.g);
    }
}
