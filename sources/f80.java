// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f80 implements f68 {
    public static final f80 a = new f80();
    public static final bj4 b = bj4.c("eventTimeMs");
    public static final bj4 c = bj4.c("eventCode");
    public static final bj4 d = bj4.c("complianceData");
    public static final bj4 e = bj4.c("eventUptimeMs");
    public static final bj4 f = bj4.c("sourceExtension");
    public static final bj4 g = bj4.c("sourceExtensionJsonProto3");
    public static final bj4 h = bj4.c("timezoneOffsetSeconds");
    public static final bj4 i = bj4.c("networkConnectionInfo");
    public static final bj4 j = bj4.c("experimentIds");

    @Override // ga4
    public final void a(Object obj, Object obj2) {
        cr6 cr6Var = (cr6) obj;
        g68 g68Var = (g68) obj2;
        g68Var.g(b, ((uc0) cr6Var).a);
        uc0 uc0Var = (uc0) cr6Var;
        g68Var.a(c, uc0Var.b);
        g68Var.a(d, uc0Var.c);
        g68Var.g(e, uc0Var.d);
        g68Var.a(f, uc0Var.e);
        g68Var.a(g, uc0Var.f);
        g68Var.g(h, uc0Var.g);
        g68Var.a(i, uc0Var.h);
        g68Var.a(j, uc0Var.i);
    }
}
