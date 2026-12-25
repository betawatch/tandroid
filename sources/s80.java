// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s80 implements k68 {
    public static final s80 a = new s80();
    public static final hj4 b = hj4.c("identifier");
    public static final hj4 c = hj4.c("version");
    public static final hj4 d = hj4.c("displayVersion");
    public static final hj4 e = hj4.c("organization");
    public static final hj4 f = hj4.c("installationUuid");
    public static final hj4 g = hj4.c("developmentPlatform");
    public static final hj4 h = hj4.c("developmentPlatformVersion");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        f43 f43Var = (f43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ((ib0) f43Var).a);
        ib0 ib0Var = (ib0) f43Var;
        l68Var.a(c, ib0Var.b);
        l68Var.a(d, ib0Var.c);
        l68Var.a(e, null);
        l68Var.a(f, ib0Var.d);
        l68Var.a(g, ib0Var.e);
        l68Var.a(h, ib0Var.f);
    }
}
