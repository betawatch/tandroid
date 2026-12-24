// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gr {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gr c;
    public hv9 a;

    public static synchronized gr a() {
        gr grVar;
        synchronized (gr.class) {
            if (c == null) {
                c();
            }
            grVar = c;
        }
        return grVar;
    }

    public static synchronized void c() {
        synchronized (gr.class) {
            if (c == null) {
                gr grVar = new gr();
                c = grVar;
                grVar.a = hv9.d();
                c.a.l(new fr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
