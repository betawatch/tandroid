// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fcd {
    public static final fcd b;
    public c53 a;

    static {
        fcd fcdVar = new fcd();
        fcdVar.a = null;
        b = fcdVar;
    }

    public static c53 a(Context context) {
        c53 c53Var;
        fcd fcdVar = b;
        synchronized (fcdVar) {
            c53Var = fcdVar.a;
            if (c53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                c53Var = new c53(context, (byte) 1);
                fcdVar.a = c53Var;
            }
        }
        return c53Var;
    }
}
