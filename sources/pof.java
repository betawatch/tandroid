// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pof {
    public static final gkd b = gkd.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public pof(Context context, apa apaVar) {
        context.getPackageName();
        xo2.a(context);
        synchronized (mpf.class) {
            byte b2 = 0;
            if (mpf.b == null) {
                mpf.b = new mpf(b2);
            }
        }
        this.a = "common";
        if9.I0();
        if9.O0(new yk7(this, (byte) 8));
        if9.I0();
        Objects.requireNonNull(apaVar);
        if9.O0(new r8f(apaVar, (byte) 3));
        gkd gkdVar = b;
        if (gkdVar.containsKey("common")) {
            xu3.d(context, (String) gkdVar.get("common"), false);
        }
    }
}
