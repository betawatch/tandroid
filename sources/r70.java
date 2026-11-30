// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r70 implements us7 {
    public static final r70 a = new r70();
    public static final ob4 b = ob4.c("appId");
    public static final ob4 c = ob4.c("deviceModel");
    public static final ob4 d = ob4.c("sessionSdkVersion");
    public static final ob4 e = ob4.c("osVersion");
    public static final ob4 f = ob4.c("logEnvironment");
    public static final ob4 g = ob4.c("androidAppInfo");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        sr srVar = (sr) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, srVar.a);
        vs7Var.a(c, Build.MODEL);
        vs7Var.a(d, "3.0.8");
        vs7Var.a(e, Build.VERSION.RELEASE);
        vs7Var.a(f, ef6.b);
        vs7Var.a(g, srVar.b);
    }
}
