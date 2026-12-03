// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static sp c;
    public gj9 a;

    public static synchronized sp a() {
        sp spVar;
        synchronized (sp.class) {
            if (c == null) {
                c();
            }
            spVar = c;
        }
        return spVar;
    }

    public static synchronized void c() {
        synchronized (sp.class) {
            if (c == null) {
                sp spVar = new sp();
                c = spVar;
                spVar.a = gj9.d();
                c.a.l(new rp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
