// default package

import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class a80 implements hv7 {
    public static final a80 a = new a80();
    public static final pc4 b = pc4.c("packageName");
    public static final pc4 c = pc4.c("versionName");
    public static final pc4 d = pc4.c("appBuildVersion");
    public static final pc4 e = pc4.c("deviceManufacturer");
    public static final pc4 f = pc4.c("currentProcessDetails");
    public static final pc4 g = pc4.c("appProcessDetails");

    @Override // t44
    public final void a(Object obj, Object obj2) {
        xj xjVar = (xj) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, xjVar.a);
        iv7Var.a(c, xjVar.b);
        iv7Var.a(d, xjVar.c);
        iv7Var.a(e, Build.MANUFACTURER);
        iv7Var.a(f, xjVar.d);
        iv7Var.a(g, xjVar.e);
    }
}
