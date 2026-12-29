// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bji {
    public static final xeg b = xeg.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public bji(Context context, ssa ssaVar) {
        context.getPackageName();
        ep2.a(context);
        synchronized (yji.class) {
            byte b2 = 0;
            if (yji.b == null) {
                yji.b = new yji(b2);
            }
        }
        this.a = "common";
        kq6.w();
        kq6.F(new mo7(this, (byte) 8));
        kq6.w();
        Objects.requireNonNull(ssaVar);
        kq6.F(new d3i(ssaVar, (byte) 3));
        xeg xegVar = b;
        if (xegVar.containsKey("common")) {
            lw3.d(context, (String) xegVar.get("common"), false);
        }
    }
}
