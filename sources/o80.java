// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o80 implements wv7 {
    public static final o80 a = new o80();
    public static final kd4 b = kd4.c("appId");
    public static final kd4 c = kd4.c("deviceModel");
    public static final kd4 d = kd4.c("sessionSdkVersion");
    public static final kd4 e = kd4.c("osVersion");
    public static final kd4 f = kd4.c("logEnvironment");
    public static final kd4 g = kd4.c("androidAppInfo");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        es esVar = (es) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, esVar.a);
        xv7Var.a(c, Build.MODEL);
        xv7Var.a(d, "3.0.8");
        xv7Var.a(e, Build.VERSION.RELEASE);
        xv7Var.a(f, ai6.b);
        xv7Var.a(g, esVar.b);
    }
}
