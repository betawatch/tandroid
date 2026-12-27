// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class er {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static er c;
    public du9 a;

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
                erVar.a = du9.d();
                c.a.l(new dr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
