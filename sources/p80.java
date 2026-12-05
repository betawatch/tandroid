// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p80 implements gx7 {
    public static final p80 a = new p80();
    public static final ud4 b = ud4.c("appId");
    public static final ud4 c = ud4.c("deviceModel");
    public static final ud4 d = ud4.c("sessionSdkVersion");
    public static final ud4 e = ud4.c("osVersion");
    public static final ud4 f = ud4.c("logEnvironment");
    public static final ud4 g = ud4.c("androidAppInfo");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        fs fsVar = (fs) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, fsVar.a);
        hx7Var.a(c, Build.MODEL);
        hx7Var.a(d, "3.0.8");
        hx7Var.a(e, Build.VERSION.RELEASE);
        hx7Var.a(f, mi6.b);
        hx7Var.a(g, fsVar.b);
    }
}
