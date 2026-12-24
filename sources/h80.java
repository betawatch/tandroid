// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h80 implements y68 {
    public static final h80 a = new h80();
    public static final jj4 b = jj4.c("eventTimeMs");
    public static final jj4 c = jj4.c("eventCode");
    public static final jj4 d = jj4.c("complianceData");
    public static final jj4 e = jj4.c("eventUptimeMs");
    public static final jj4 f = jj4.c("sourceExtension");
    public static final jj4 g = jj4.c("sourceExtensionJsonProto3");
    public static final jj4 h = jj4.c("timezoneOffsetSeconds");
    public static final jj4 i = jj4.c("networkConnectionInfo");
    public static final jj4 j = jj4.c("experimentIds");

    @Override // na4
    public final void a(Object obj, Object obj2) {
        lr6 lr6Var = (lr6) obj;
        z68 z68Var = (z68) obj2;
        z68Var.g(b, ((wc0) lr6Var).a);
        wc0 wc0Var = (wc0) lr6Var;
        z68Var.a(c, wc0Var.b);
        z68Var.a(d, wc0Var.c);
        z68Var.g(e, wc0Var.d);
        z68Var.a(f, wc0Var.e);
        z68Var.a(g, wc0Var.f);
        z68Var.g(h, wc0Var.g);
        z68Var.a(i, wc0Var.h);
        z68Var.a(j, wc0Var.i);
    }
}
