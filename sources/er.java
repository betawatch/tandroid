// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class er {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static er c;
    public cv9 a;

    public static synchronized er a() {
        er erVar;
        synchronized (er.class) {
            if (c == null) {
                c();
            }
            erVar = c;
        }
        return erVar;
    }

    public static synchronized void c() {
        synchronized (er.class) {
            if (c == null) {
                er erVar = new er();
                c = erVar;
                erVar.a = cv9.d();
                c.a.l(new dr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
