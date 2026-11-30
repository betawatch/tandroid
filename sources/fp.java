// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fp c;
    public fg9 a;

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
                fpVar.a = fg9.d();
                c.a.l(new ep((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
