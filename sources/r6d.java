// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r6d {
    public static final r6d b;
    public vk0 a;

    static {
        r6d r6dVar = new r6d();
        r6dVar.a = null;
        b = r6dVar;
    }

    public static vk0 a(Context context) {
        vk0 vk0Var;
        r6d r6dVar = b;
        synchronized (r6dVar) {
            vk0Var = r6dVar.a;
            if (vk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                vk0Var = new vk0(context, 0);
                r6dVar.a = vk0Var;
            }
        }
        return vk0Var;
    }
}
