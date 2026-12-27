// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class knh {
    public static final hjf b = hjf.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public knh(Context context, y0b y0bVar) {
        context.getPackageName();
        rr2.a(context);
        synchronized (hoh.class) {
            byte b2 = 0;
            if (hoh.b == null) {
                hoh.b = new hoh(b2);
            }
        }
        this.a = "common";
        vv6.G();
        vv6.K(new wt7(this, (byte) 8));
        vv6.G();
        Objects.requireNonNull(y0bVar);
        vv6.K(new m7h(y0bVar, (byte) 3));
        hjf hjfVar = b;
        if (hjfVar.containsKey("common")) {
            kz3.d(context, (String) hjfVar.get("common"), false);
        }
    }
}
