// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k4g {
    public static final g0e b = g0e.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public k4g(Context context, f1b f1bVar) {
        context.getPackageName();
        yr2.a(context);
        synchronized (h5g.class) {
            byte b2 = 0;
            if (h5g.b == null) {
                h5g.b = new h5g(b2);
            }
        }
        this.a = "common";
        bw6.b0();
        bw6.g0(new au7(this, (byte) 8));
        bw6.b0();
        Objects.requireNonNull(f1bVar);
        bw6.g0(new mof(f1bVar, (byte) 3));
        g0e g0eVar = b;
        if (g0eVar.containsKey("common")) {
            pz3.d(context, (String) g0eVar.get("common"), false);
        }
    }
}
