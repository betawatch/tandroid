// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qaf {
    public static final qaf b;
    public wl0 a;

    static {
        qaf qafVar = new qaf();
        qafVar.a = null;
        b = qafVar;
    }

    public static wl0 a(Context context) {
        wl0 wl0Var;
        qaf qafVar = b;
        synchronized (qafVar) {
            wl0Var = qafVar.a;
            if (wl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                wl0Var = new wl0(context, (byte) 2);
                qafVar.a = wl0Var;
            }
        }
        return wl0Var;
    }
}
