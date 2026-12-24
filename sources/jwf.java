// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jwf {
    public static final asd b = asd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public jwf(Context context, pua puaVar) {
        context.getPackageName();
        rp2.a(context);
        synchronized (gxf.class) {
            byte b2 = 0;
            if (gxf.b == null) {
                gxf.b = new gxf(b2);
            }
        }
        this.a = "common";
        cq6.Q();
        cq6.V(new no7(this, (byte) 8));
        cq6.Q();
        Objects.requireNonNull(puaVar);
        cq6.V(new lgf(puaVar, (byte) 3));
        asd asdVar = b;
        if (asdVar.containsKey("common")) {
            xv3.d(context, (String) asdVar.get("common"), false);
        }
    }
}
