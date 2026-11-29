// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fq c;
    public pg9 a;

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
                fqVar.a = pg9.d();
                c.a.l(new eq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
