// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jqf {
    public static final amd b = amd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public jqf(Context context, uqa uqaVar) {
        context.getPackageName();
        cp2.a(context);
        synchronized (grf.class) {
            byte b2 = 0;
            if (grf.b == null) {
                grf.b = new grf(b2);
            }
        }
        this.a = "common";
        in6.u0();
        in6.G0(new pl7(this, (byte) 8));
        in6.u0();
        Objects.requireNonNull(uqaVar);
        in6.G0(new laf(uqaVar, (byte) 3));
        amd amdVar = b;
        if (amdVar.containsKey("common")) {
            dv3.d(context, (String) amdVar.get("common"), false);
        }
    }
}
