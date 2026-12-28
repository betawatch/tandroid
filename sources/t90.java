// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t90 implements mz7 {
    public static final t90 a = new t90();
    public static final kf4 b = kf4.c("appId");
    public static final kf4 c = kf4.c("deviceModel");
    public static final kf4 d = kf4.c("sessionSdkVersion");
    public static final kf4 e = kf4.c("osVersion");
    public static final kf4 f = kf4.c("logEnvironment");
    public static final kf4 g = kf4.c("androidAppInfo");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        dt dtVar = (dt) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, dtVar.a);
        nz7Var.a(c, Build.MODEL);
        nz7Var.a(d, "3.0.8");
        nz7Var.a(e, Build.VERSION.RELEASE);
        nz7Var.a(f, wk6.b);
        nz7Var.a(g, dtVar.b);
    }
}
