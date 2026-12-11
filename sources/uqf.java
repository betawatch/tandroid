// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uqf {
    public static final mmd b = mmd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public uqf(Context context, jra jraVar) {
        context.getPackageName();
        hp2.a(context);
        synchronized (rrf.class) {
            byte b2 = 0;
            if (rrf.b == null) {
                rrf.b = new rrf(b2);
            }
        }
        this.a = "common";
        no6.P0();
        no6.U0(new im7(this, (byte) 8));
        no6.P0();
        Objects.requireNonNull(jraVar);
        no6.U0(new waf(jraVar, (byte) 3));
        mmd mmdVar = b;
        if (mmdVar.containsKey("common")) {
            fv3.d(context, (String) mmdVar.get("common"), false);
        }
    }
}
