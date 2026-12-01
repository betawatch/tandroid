// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class f80 implements hv7 {
    public static final f80 a = new f80();
    public static final pc4 b = pc4.c("sessionId");
    public static final pc4 c = pc4.c("firstSessionId");
    public static final pc4 d = pc4.c("sessionIndex");
    public static final pc4 e = pc4.c("eventTimestampUs");
    public static final pc4 f = pc4.c("dataCollectionStatus");
    public static final pc4 g = pc4.c("firebaseInstallationId");
    public static final pc4 h = pc4.c("firebaseAuthenticationToken");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        yea yeaVar = (yea) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, yeaVar.a);
        iv7Var.a(c, yeaVar.b);
        iv7Var.e(d, yeaVar.c);
        iv7Var.g(e, yeaVar.d);
        iv7Var.a(f, yeaVar.e);
        iv7Var.a(g, yeaVar.f);
        iv7Var.a(h, yeaVar.g);
    }
}
