// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static eq c;
    public jl9 a;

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
                eqVar.a = jl9.d();
                c.a.l(new dq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
