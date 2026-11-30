// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fp c;
    public mh9 a;

    public static synchronized fp a() {
        fp fpVar;
        synchronized (fp.class) {
            if (c == null) {
                c();
            }
            fpVar = c;
        }
        return fpVar;
    }

    public static synchronized void c() {
        synchronized (fp.class) {
            if (c == null) {
                fp fpVar = new fp();
                c = fpVar;
                fpVar.a = mh9.d();
                c.a.l(new ep((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
