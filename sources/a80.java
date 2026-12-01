// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a80 implements gv7 {
    public static final a80 a = new a80();
    public static final qc4 b = qc4.c("packageName");
    public static final qc4 c = qc4.c("versionName");
    public static final qc4 d = qc4.c("appBuildVersion");
    public static final qc4 e = qc4.c("deviceManufacturer");
    public static final qc4 f = qc4.c("currentProcessDetails");
    public static final qc4 g = qc4.c("appProcessDetails");

    @Override // u44
    public final void a(Object obj, Object obj2) {
        xj xjVar = (xj) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, xjVar.a);
        hv7Var.a(c, xjVar.b);
        hv7Var.a(d, xjVar.c);
        hv7Var.a(e, Build.MANUFACTURER);
        hv7Var.a(f, xjVar.d);
        hv7Var.a(g, xjVar.e);
    }
}
