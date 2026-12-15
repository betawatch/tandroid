// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fq c;
    public qm9 a;

    public static synchronized fq a() {
        fq fqVar;
        synchronized (fq.class) {
            if (c == null) {
                c();
            }
            fqVar = c;
        }
        return fqVar;
    }

    public static synchronized void c() {
        synchronized (fq.class) {
            if (c == null) {
                fq fqVar = new fq();
                c = fqVar;
                fqVar.a = qm9.d();
                c.a.l(new eq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
