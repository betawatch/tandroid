// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
