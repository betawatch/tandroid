// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ncd {
    public static final ncd b;
    public e53 a;

    static {
        ncd ncdVar = new ncd();
        ncdVar.a = null;
        b = ncdVar;
    }

    public static e53 a(Context context) {
        e53 e53Var;
        ncd ncdVar = b;
        synchronized (ncdVar) {
            e53Var = ncdVar.a;
            if (e53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                e53Var = new e53(context, (byte) 1);
                ncdVar.a = e53Var;
            }
        }
        return e53Var;
    }
}
