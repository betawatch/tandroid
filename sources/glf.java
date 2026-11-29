// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class glf {
    public static final xgd b = xgd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public glf(Context context, fma fmaVar) {
        context.getPackageName();
        oo2.a(context);
        synchronized (dmf.class) {
            byte b2 = 0;
            if (dmf.b == null) {
                dmf.b = new dmf(b2);
            }
        }
        this.a = "common";
        rk6.q();
        rk6.F(new xi7(this, (byte) 8));
        rk6.q();
        Objects.requireNonNull(fmaVar);
        rk6.F(new i5f(fmaVar, (byte) 3));
        xgd xgdVar = b;
        if (xgdVar.containsKey("common")) {
            eu3.d(context, (String) xgdVar.get("common"), false);
        }
    }
}
