// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class eq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static eq c;
    public rl9 a;

    public static synchronized eq a() {
        eq eqVar;
        synchronized (eq.class) {
            if (c == null) {
                c();
            }
            eqVar = c;
        }
        return eqVar;
    }

    public static synchronized void c() {
        synchronized (eq.class) {
            if (c == null) {
                eq eqVar = new eq();
                c = eqVar;
                eqVar.a = rl9.d();
                c.a.l(new dq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
