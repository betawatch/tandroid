// default package

import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class r70 implements cu7 {
    public static final r70 a = new r70();
    public static final ub4 b = ub4.c("appId");
    public static final ub4 c = ub4.c("deviceModel");
    public static final ub4 d = ub4.c("sessionSdkVersion");
    public static final ub4 e = ub4.c("osVersion");
    public static final ub4 f = ub4.c("logEnvironment");
    public static final ub4 g = ub4.c("androidAppInfo");

    @Override // x34
    public final void a(Object obj, Object obj2) {
        sr srVar = (sr) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, srVar.a);
        du7Var.a(c, Build.MODEL);
        du7Var.a(d, "3.0.8");
        du7Var.a(e, Build.VERSION.RELEASE);
        du7Var.a(f, jg6.b);
        du7Var.a(g, srVar.b);
    }
}
