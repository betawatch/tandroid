// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a90 implements gz7 {
    public static final a90 a = new a90();
    public static final se4 b = se4.c("appId");
    public static final se4 c = se4.c("deviceModel");
    public static final se4 d = se4.c("sessionSdkVersion");
    public static final se4 e = se4.c("osVersion");
    public static final se4 f = se4.c("logEnvironment");
    public static final se4 g = se4.c("androidAppInfo");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        rs rsVar = (rs) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, rsVar.a);
        hz7Var.a(c, Build.MODEL);
        hz7Var.a(d, "3.0.8");
        hz7Var.a(e, Build.VERSION.RELEASE);
        hz7Var.a(f, uk6.b);
        hz7Var.a(g, rsVar.b);
    }
}
