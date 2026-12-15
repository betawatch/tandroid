// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class h70 implements gz7 {
    public static final h70 a = new h70();
    public static final se4 b = se4.c("identifier");
    public static final se4 c = se4.c("version");
    public static final se4 d = se4.c("displayVersion");
    public static final se4 e = se4.c("organization");
    public static final se4 f = se4.c("installationUuid");
    public static final se4 g = se4.c("developmentPlatform");
    public static final se4 h = se4.c("developmentPlatformVersion");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        z13 z13Var = (z13) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((x90) z13Var).a);
        x90 x90Var = (x90) z13Var;
        hz7Var.a(c, x90Var.b);
        hz7Var.a(d, x90Var.c);
        hz7Var.a(e, null);
        hz7Var.a(f, x90Var.d);
        hz7Var.a(g, x90Var.e);
        hz7Var.a(h, x90Var.f);
    }
}
