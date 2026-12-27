// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f80 implements t68 {
    public static final f80 a = new f80();
    public static final cj4 b = cj4.c("eventTimeMs");
    public static final cj4 c = cj4.c("eventCode");
    public static final cj4 d = cj4.c("complianceData");
    public static final cj4 e = cj4.c("eventUptimeMs");
    public static final cj4 f = cj4.c("sourceExtension");
    public static final cj4 g = cj4.c("sourceExtensionJsonProto3");
    public static final cj4 h = cj4.c("timezoneOffsetSeconds");
    public static final cj4 i = cj4.c("networkConnectionInfo");
    public static final cj4 j = cj4.c("experimentIds");

    @Override // ha4
    public final void a(Object obj, Object obj2) {
        er6 er6Var = (er6) obj;
        u68 u68Var = (u68) obj2;
        u68Var.g(b, ((uc0) er6Var).a);
        uc0 uc0Var = (uc0) er6Var;
        u68Var.a(c, uc0Var.b);
        u68Var.a(d, uc0Var.c);
        u68Var.g(e, uc0Var.d);
        u68Var.a(f, uc0Var.e);
        u68Var.a(g, uc0Var.f);
        u68Var.g(h, uc0Var.g);
        u68Var.a(i, uc0Var.h);
        u68Var.a(j, uc0Var.i);
    }
}
