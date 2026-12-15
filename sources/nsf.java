// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nsf {
    public static final fod b = fod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public nsf(Context context, ssa ssaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (ktf.class) {
            byte b2 = 0;
            if (ktf.b == null) {
                ktf.b = new ktf(b2);
            }
        }
        this.a = "common";
        ui9.O();
        ui9.T(new fn7(this, (byte) 8));
        ui9.O();
        Objects.requireNonNull(ssaVar);
        ui9.T(new ocf(ssaVar, (byte) 3));
        fod fodVar = b;
        if (fodVar.containsKey("common")) {
            tv3.d(context, (String) fodVar.get("common"), false);
        }
    }
}
