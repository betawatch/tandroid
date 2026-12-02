// default package

import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class o80 implements xv7 {
    public static final o80 a = new o80();
    public static final ld4 b = ld4.c("appId");
    public static final ld4 c = ld4.c("deviceModel");
    public static final ld4 d = ld4.c("sessionSdkVersion");
    public static final ld4 e = ld4.c("osVersion");
    public static final ld4 f = ld4.c("logEnvironment");
    public static final ld4 g = ld4.c("androidAppInfo");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        es esVar = (es) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, esVar.a);
        yv7Var.a(c, Build.MODEL);
        yv7Var.a(d, "3.0.8");
        yv7Var.a(e, Build.VERSION.RELEASE);
        yv7Var.a(f, bi6.b);
        yv7Var.a(g, esVar.b);
    }
}
