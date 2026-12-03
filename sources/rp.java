// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rp c;
    public fj9 a;

    public static synchronized rp a() {
        rp rpVar;
        synchronized (rp.class) {
            if (c == null) {
                c();
            }
            rpVar = c;
        }
        return rpVar;
    }

    public static synchronized void c() {
        synchronized (rp.class) {
            if (c == null) {
                rp rpVar = new rp();
                c = rpVar;
                rpVar.a = fj9.d();
                c.a.l(new qp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
