// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class o90 implements lw7 {
    public static final o90 a = new o90();
    public static final hd4 b = hd4.c("appId");
    public static final hd4 c = hd4.c("deviceModel");
    public static final hd4 d = hd4.c("sessionSdkVersion");
    public static final hd4 e = hd4.c("osVersion");
    public static final hd4 f = hd4.c("logEnvironment");
    public static final hd4 g = hd4.c("androidAppInfo");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        ft ftVar = (ft) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ftVar.a);
        mw7Var.a(c, Build.MODEL);
        mw7Var.a(d, "3.0.8");
        mw7Var.a(e, Build.VERSION.RELEASE);
        mw7Var.a(f, ai6.b);
        mw7Var.a(g, ftVar.b);
    }
}
