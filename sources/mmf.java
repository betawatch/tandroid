// default package

import android.content.Context;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mmf {
    public static final did b = did.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public mmf(Context context, ena enaVar) {
        context.getPackageName();
        sn2.a(context);
        synchronized (jnf.class) {
            byte b2 = 0;
            if (jnf.b == null) {
                jnf.b = new jnf(b2);
            }
        }
        this.a = "common";
        al6.u();
        al6.F(new ej7(this, (byte) 8));
        al6.u();
        Objects.requireNonNull(enaVar);
        al6.F(new o6f(enaVar, (byte) 3));
        did didVar = b;
        if (didVar.containsKey("common")) {
            jt3.d(context, (String) didVar.get("common"), false);
        }
    }
}
