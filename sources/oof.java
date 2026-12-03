// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oof {
    public static final fkd b = fkd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public oof(Context context, zoa zoaVar) {
        context.getPackageName();
        xo2.a(context);
        synchronized (lpf.class) {
            byte b2 = 0;
            if (lpf.b == null) {
                lpf.b = new lpf(b2);
            }
        }
        this.a = "common";
        hf9.I0();
        hf9.O0(new xk7(this, (byte) 8));
        hf9.I0();
        Objects.requireNonNull(zoaVar);
        hf9.O0(new q8f(zoaVar, (byte) 3));
        fkd fkdVar = b;
        if (fkdVar.containsKey("common")) {
            xu3.d(context, (String) fkdVar.get("common"), false);
        }
    }
}
