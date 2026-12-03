// default package

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class n80 implements wv7 {
    public static final n80 a = new n80();
    public static final kd4 b = kd4.c("packageName");
    public static final kd4 c = kd4.c("versionName");
    public static final kd4 d = kd4.c("appBuildVersion");
    public static final kd4 e = kd4.c("deviceManufacturer");
    public static final kd4 f = kd4.c("currentProcessDetails");
    public static final kd4 g = kd4.c("appProcessDetails");

    @Override // o54
    public final void a(Object obj, Object obj2) {
        fk fkVar = (fk) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.a(b, fkVar.a);
        xv7Var.a(c, fkVar.b);
        xv7Var.a(d, fkVar.c);
        xv7Var.a(e, Build.MANUFACTURER);
        xv7Var.a(f, fkVar.d);
        xv7Var.a(g, fkVar.e);
    }
}
