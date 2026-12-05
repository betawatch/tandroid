// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static sp c;
    public mk9 a;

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
                spVar.a = mk9.d();
                c.a.l(new rp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
