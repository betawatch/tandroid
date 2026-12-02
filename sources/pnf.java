// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
