// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class t80 implements nx7 {
    public static final t80 a = new t80();
    public static final yd4 b = yd4.c("packageName");
    public static final yd4 c = yd4.c("versionName");
    public static final yd4 d = yd4.c("appBuildVersion");
    public static final yd4 e = yd4.c("deviceManufacturer");
    public static final yd4 f = yd4.c("currentProcessDetails");
    public static final yd4 g = yd4.c("appProcessDetails");

    @Override // t54
    public final void a(Object obj, Object obj2) {
        mk mkVar = (mk) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, mkVar.a);
        ox7Var.a(c, mkVar.b);
        ox7Var.a(d, mkVar.c);
        ox7Var.a(e, Build.MANUFACTURER);
        ox7Var.a(f, mkVar.d);
        ox7Var.a(g, mkVar.e);
    }
}
