// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class h3g {
    public static final bzd b = bzd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public h3g(Context context, r0b r0bVar) {
        context.getPackageName();
        xq2.a(context);
        synchronized (e4g.class) {
            byte b2 = 0;
            if (e4g.b == null) {
                e4g.b = new e4g(b2);
            }
        }
        this.a = "common";
        uu6.c0();
        uu6.h0(new ct7(this, (byte) 8));
        uu6.c0();
        Objects.requireNonNull(r0bVar);
        uu6.h0(new inf(r0bVar, (byte) 3));
        bzd bzdVar = b;
        if (bzdVar.containsKey("common")) {
            jy3.d(context, (String) bzdVar.get("common"), false);
        }
    }
}
