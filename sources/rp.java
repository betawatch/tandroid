// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static rp c;
    public gj9 a;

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
                rpVar.a = gj9.d();
                c.a.l(new qp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
