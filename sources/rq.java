// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rq c;
    public wl9 a;

    public static synchronized rq a() {
        rq rqVar;
        synchronized (rq.class) {
            if (c == null) {
                c();
            }
            rqVar = c;
        }
        return rqVar;
    }

    public static synchronized void c() {
        synchronized (rq.class) {
            if (c == null) {
                rq rqVar = new rq();
                c = rqVar;
                rqVar.a = wl9.d();
                c.a.l(new qq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
