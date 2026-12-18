// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gq c;
    public qt9 a;

    public static synchronized gq a() {
        gq gqVar;
        synchronized (gq.class) {
            if (c == null) {
                c();
            }
            gqVar = c;
        }
        return gqVar;
    }

    public static synchronized void c() {
        synchronized (gq.class) {
            if (c == null) {
                gq gqVar = new gq();
                c = gqVar;
                gqVar.a = qt9.d();
                c.a.l(new fq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
