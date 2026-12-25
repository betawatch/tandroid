// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gr {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static gr c;
    public hu9 a;

    public static synchronized gr a() {
        gr grVar;
        synchronized (gr.class) {
            if (c == null) {
                c();
            }
            grVar = c;
        }
        return grVar;
    }

    public static synchronized void c() {
        synchronized (gr.class) {
            if (c == null) {
                gr grVar = new gr();
                c = grVar;
                grVar.a = hu9.d();
                c.a.l(new fr((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
