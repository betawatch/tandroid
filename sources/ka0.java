// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ka0 implements y68 {
    public static final ka0 a = new ka0();
    public static final jj4 b = jj4.c("packageName");
    public static final jj4 c = jj4.c("versionName");
    public static final jj4 d = jj4.c("appBuildVersion");
    public static final jj4 e = jj4.c("deviceManufacturer");
    public static final jj4 f = jj4.c("currentProcessDetails");
    public static final jj4 g = jj4.c("appProcessDetails");

    @Override // na4
    public final void a(Object obj, Object obj2) {
        tl tlVar = (tl) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, tlVar.a);
        z68Var.a(c, tlVar.b);
        z68Var.a(d, tlVar.c);
        z68Var.a(e, Build.MANUFACTURER);
        z68Var.a(f, tlVar.d);
        z68Var.a(g, tlVar.e);
    }
}
