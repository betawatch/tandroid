// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s90 implements mz7 {
    public static final s90 a = new s90();
    public static final kf4 b = kf4.c("packageName");
    public static final kf4 c = kf4.c("versionName");
    public static final kf4 d = kf4.c("appBuildVersion");
    public static final kf4 e = kf4.c("deviceManufacturer");
    public static final kf4 f = kf4.c("currentProcessDetails");
    public static final kf4 g = kf4.c("appProcessDetails");

    @Override // r64
    public final void a(Object obj, Object obj2) {
        el elVar = (el) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, elVar.a);
        nz7Var.a(c, elVar.b);
        nz7Var.a(d, elVar.c);
        nz7Var.a(e, Build.MANUFACTURER);
        nz7Var.a(f, elVar.d);
        nz7Var.a(g, elVar.e);
    }
}
