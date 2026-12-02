// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ep {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static ep c;
    public qi9 a;

    public static synchronized ep a() {
        ep epVar;
        synchronized (ep.class) {
            if (c == null) {
                c();
            }
            epVar = c;
        }
        return epVar;
    }

    public static synchronized void c() {
        synchronized (ep.class) {
            if (c == null) {
                ep epVar = new ep();
                c = epVar;
                epVar.a = qi9.d();
                c.a.l(new dp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
