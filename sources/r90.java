// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r90 implements vt7 {
    public static final r90 a = new r90();
    public static final ob4 b = ob4.c("sessionId");
    public static final ob4 c = ob4.c("firstSessionId");
    public static final ob4 d = ob4.c("sessionIndex");
    public static final ob4 e = ob4.c("eventTimestampUs");
    public static final ob4 f = ob4.c("dataCollectionStatus");
    public static final ob4 g = ob4.c("firebaseInstallationId");
    public static final ob4 h = ob4.c("firebaseAuthenticationToken");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        f9a f9aVar = (f9a) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, f9aVar.a);
        wt7Var.a(c, f9aVar.b);
        wt7Var.e(d, f9aVar.c);
        wt7Var.g(e, f9aVar.d);
        wt7Var.a(f, f9aVar.e);
        wt7Var.a(g, f9aVar.f);
        wt7Var.a(h, f9aVar.g);
    }
}
