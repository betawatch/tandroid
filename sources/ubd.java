// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ubd {
    public static final ubd b;
    public x73 a;

    static {
        ubd ubdVar = new ubd();
        ubdVar.a = null;
        b = ubdVar;
    }

    public static x73 a(Context context) {
        x73 x73Var;
        ubd ubdVar = b;
        synchronized (ubdVar) {
            x73Var = ubdVar.a;
            if (x73Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                x73Var = new x73();
                x73Var.a = context;
                ubdVar.a = x73Var;
            }
        }
        return x73Var;
    }
}
