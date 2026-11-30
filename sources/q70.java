// default package

import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class q70 implements us7 {
    public static final q70 a = new q70();
    public static final ob4 b = ob4.c("packageName");
    public static final ob4 c = ob4.c("versionName");
    public static final ob4 d = ob4.c("appBuildVersion");
    public static final ob4 e = ob4.c("deviceManufacturer");
    public static final ob4 f = ob4.c("currentProcessDetails");
    public static final ob4 g = ob4.c("appProcessDetails");

    @Override // u34
    public final void a(Object obj, Object obj2) {
        xj xjVar = (xj) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, xjVar.a);
        vs7Var.a(c, xjVar.b);
        vs7Var.a(d, xjVar.c);
        vs7Var.a(e, Build.MANUFACTURER);
        vs7Var.a(f, xjVar.d);
        vs7Var.a(g, xjVar.e);
    }
}
