// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rq c;
    public pn9 a;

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
                rqVar.a = pn9.d();
                c.a.l(new qq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
