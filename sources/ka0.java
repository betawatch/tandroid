// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ka0 implements k68 {
    public static final ka0 a = new ka0();
    public static final hj4 b = hj4.c("packageName");
    public static final hj4 c = hj4.c("versionName");
    public static final hj4 d = hj4.c("appBuildVersion");
    public static final hj4 e = hj4.c("deviceManufacturer");
    public static final hj4 f = hj4.c("currentProcessDetails");
    public static final hj4 g = hj4.c("appProcessDetails");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        tl tlVar = (tl) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, tlVar.a);
        l68Var.a(c, tlVar.b);
        l68Var.a(d, tlVar.c);
        l68Var.a(e, Build.MANUFACTURER);
        l68Var.a(f, tlVar.d);
        l68Var.a(g, tlVar.e);
    }
}
