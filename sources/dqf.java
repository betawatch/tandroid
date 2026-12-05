// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dqf {
    public static final vld b = vld.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public dqf(Context context, hqa hqaVar) {
        context.getPackageName();
        yo2.a(context);
        synchronized (arf.class) {
            byte b2 = 0;
            if (arf.b == null) {
                arf.b = new arf(b2);
            }
        }
        this.a = "common";
        ng9.H0();
        ng9.N0(new jl7(this, (byte) 8));
        ng9.H0();
        Objects.requireNonNull(hqaVar);
        ng9.N0(new faf(hqaVar, (byte) 3));
        vld vldVar = b;
        if (vldVar.containsKey("common")) {
            zu3.d(context, (String) vldVar.get("common"), false);
        }
    }
}
