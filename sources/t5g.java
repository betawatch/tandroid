// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class t5g {
    public static final p1e b = p1e.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public t5g(Context context, f2b f2bVar) {
        context.getPackageName();
        as2.a(context);
        synchronized (q6g.class) {
            byte b2 = 0;
            if (q6g.b == null) {
                q6g.b = new q6g(b2);
            }
        }
        this.a = "common";
        ew6.b0();
        ew6.g0(new ou7(this, (byte) 8));
        ew6.b0();
        Objects.requireNonNull(f2bVar);
        ew6.g0(new vpf(f2bVar, (byte) 3));
        p1e p1eVar = b;
        if (p1eVar.containsKey("common")) {
            rz3.d(context, (String) p1eVar.get("common"), false);
        }
    }
}
