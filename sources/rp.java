// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
