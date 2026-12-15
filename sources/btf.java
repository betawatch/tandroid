// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class btf {
    public static final sod b = sod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public btf(Context context, ysa ysaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (ytf.class) {
            byte b2 = 0;
            if (ytf.b == null) {
                ytf.b = new ytf(b2);
            }
        }
        this.a = "common";
        aj9.O();
        aj9.T(new ln7(this, (byte) 8));
        aj9.O();
        Objects.requireNonNull(ysaVar);
        aj9.T(new cdf(ysaVar, (byte) 3));
        sod sodVar = b;
        if (sodVar.containsKey("common")) {
            wv3.d(context, (String) sodVar.get("common"), false);
        }
    }
}
