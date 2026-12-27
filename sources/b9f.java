// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class b9f {
    public static final b9f b;
    public wl0 a;

    static {
        b9f b9fVar = new b9f();
        b9fVar.a = null;
        b = b9fVar;
    }

    public static wl0 a(Context context) {
        wl0 wl0Var;
        b9f b9fVar = b;
        synchronized (b9fVar) {
            wl0Var = b9fVar.a;
            if (wl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                wl0Var = new wl0(context, (byte) 2);
                b9fVar.a = wl0Var;
            }
        }
        return wl0Var;
    }
}
