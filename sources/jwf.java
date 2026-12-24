// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        cq6.V(new kgf(puaVar, (byte) 3));
        asd asdVar = b;
        if (asdVar.containsKey("common")) {
            xv3.d(context, (String) asdVar.get("common"), false);
        }
    }
}
