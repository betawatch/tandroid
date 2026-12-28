// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hfi {
    public static final dbg b = dbg.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public hfi(Context context, zqa zqaVar) {
        context.getPackageName();
        dp2.a(context);
        synchronized (egi.class) {
            byte b2 = 0;
            if (egi.b == null) {
                egi.b = new egi(b2);
            }
        }
        this.a = "common";
        pp6.w();
        pp6.F(new hn7(this, (byte) 8));
        pp6.w();
        Objects.requireNonNull(zqaVar);
        pp6.F(new kzh(zqaVar, (byte) 3));
        dbg dbgVar = b;
        if (dbgVar.containsKey("common")) {
            kw3.d(context, (String) dbgVar.get("common"), false);
        }
    }
}
