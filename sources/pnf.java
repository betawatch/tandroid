// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class pnf {
    public static final hjd b = hjd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public pnf(Context context, loa loaVar) {
        context.getPackageName();
        ko2.a(context);
        synchronized (mof.class) {
            byte b2 = 0;
            if (mof.b == null) {
                mof.b = new mof(b2);
            }
        }
        this.a = "common";
        xl6.I0();
        xl6.O0(new fk7(this, (byte) 8));
        xl6.I0();
        Objects.requireNonNull(loaVar);
        xl6.O0(new r7f(loaVar, (byte) 3));
        hjd hjdVar = b;
        if (hjdVar.containsKey("common")) {
            du3.d(context, (String) hjdVar.get("common"), false);
        }
    }
}
