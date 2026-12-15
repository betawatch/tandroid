// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hed {
    public static final hed b;
    public q53 a;

    static {
        hed hedVar = new hed();
        hedVar.a = null;
        b = hedVar;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        hed hedVar = b;
        synchronized (hedVar) {
            q53Var = hedVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                hedVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
