// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ukf {
    public static final lgd b = lgd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public ukf(Context context, xla xlaVar) {
        context.getPackageName();
        rn2.a(context);
        synchronized (rlf.class) {
            byte b2 = 0;
            if (rlf.b == null) {
                rlf.b = new rlf(b2);
            }
        }
        this.a = "common";
        wj6.v();
        wj6.G(new bi7(this, (byte) 8));
        wj6.v();
        Objects.requireNonNull(xlaVar);
        wj6.G(new w4f(xlaVar, (byte) 3));
        lgd lgdVar = b;
        if (lgdVar.containsKey("common")) {
            ft3.d(context, (String) lgdVar.get("common"), false);
        }
    }
}
