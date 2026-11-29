// default package

import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r80 implements et7 {
    public static final r80 a = new r80();
    public static final vb4 b = vb4.c("appId");
    public static final vb4 c = vb4.c("deviceModel");
    public static final vb4 d = vb4.c("sessionSdkVersion");
    public static final vb4 e = vb4.c("osVersion");
    public static final vb4 f = vb4.c("logEnvironment");
    public static final vb4 g = vb4.c("androidAppInfo");

    @Override // q44
    public final void a(Object obj, Object obj2) {
        ss ssVar = (ss) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ssVar.a);
        ft7Var.a(c, Build.MODEL);
        ft7Var.a(d, "3.0.8");
        ft7Var.a(e, Build.VERSION.RELEASE);
        ft7Var.a(f, zf6.b);
        ft7Var.a(g, ssVar.b);
    }
}
