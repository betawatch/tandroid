// default package

import android.content.Context;
import android.content.ContextWrapper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class sbc extends ContextWrapper {
    public static final Object a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof tbc) {
            return;
        }
        context.getResources();
        int i = bxc.a;
    }
}
