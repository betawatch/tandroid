// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static fq c;
    public sm9 a;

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
                fqVar.a = sm9.d();
                c.a.l(new eq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
