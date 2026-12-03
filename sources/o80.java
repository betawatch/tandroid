// default package

import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class o80 implements xv7 {
    public static final o80 a = new o80();
    public static final ld4 b = ld4.c("packageName");
    public static final ld4 c = ld4.c("versionName");
    public static final ld4 d = ld4.c("appBuildVersion");
    public static final ld4 e = ld4.c("deviceManufacturer");
    public static final ld4 f = ld4.c("currentProcessDetails");
    public static final ld4 g = ld4.c("appProcessDetails");

    @Override // p54
    public final void a(Object obj, Object obj2) {
        gk gkVar = (gk) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, gkVar.a);
        yv7Var.a(c, gkVar.b);
        yv7Var.a(d, gkVar.c);
        yv7Var.a(e, Build.MANUFACTURER);
        yv7Var.a(f, gkVar.d);
        yv7Var.a(g, gkVar.e);
    }
}
