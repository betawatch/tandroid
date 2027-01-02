// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tq {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static tq c;
    public he9 a;

    public static synchronized tq a() {
        tq tqVar;
        synchronized (tq.class) {
            if (c == null) {
                c();
            }
            tqVar = c;
        }
        return tqVar;
    }

    public static synchronized void c() {
        synchronized (tq.class) {
            if (c == null) {
                tq tqVar = new tq();
                c = tqVar;
                tqVar.a = he9.d();
                c.a.l(new sq((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
