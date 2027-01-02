// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j70 implements vt7 {
    public static final j70 a = new j70();
    public static final ob4 b = ob4.c("eventTimeMs");
    public static final ob4 c = ob4.c("eventCode");
    public static final ob4 d = ob4.c("complianceData");
    public static final ob4 e = ob4.c("eventUptimeMs");
    public static final ob4 f = ob4.c("sourceExtension");
    public static final ob4 g = ob4.c("sourceExtensionJsonProto3");
    public static final ob4 h = ob4.c("timezoneOffsetSeconds");
    public static final ob4 i = ob4.c("networkConnectionInfo");
    public static final ob4 j = ob4.c("experimentIds");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        wf6 wf6Var = (wf6) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.g(b, ((yb0) wf6Var).a);
        yb0 yb0Var = (yb0) wf6Var;
        wt7Var.a(c, yb0Var.b);
        wt7Var.a(d, yb0Var.c);
        wt7Var.g(e, yb0Var.d);
        wt7Var.a(f, yb0Var.e);
        wt7Var.a(g, yb0Var.f);
        wt7Var.g(h, yb0Var.g);
        wt7Var.a(i, yb0Var.h);
        wt7Var.a(j, yb0Var.i);
    }
}
