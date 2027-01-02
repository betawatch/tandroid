// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fqi {
    public static final img b = img.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public fqi(Context context, dha dhaVar) {
        context.getPackageName();
        um2.a(context);
        synchronized (cri.class) {
            byte b2 = 0;
            if (cri.b == null) {
                cri.b = new cri(b2);
            }
        }
        this.a = "common";
        pk6.u();
        pk6.C(new rh7(this, (byte) 8));
        pk6.u();
        Objects.requireNonNull(dhaVar);
        pk6.C(new kai(dhaVar, (byte) 3));
        img imgVar = b;
        if (imgVar.containsKey("common")) {
            lt3.d(context, (String) imgVar.get("common"), false);
        }
    }
}
