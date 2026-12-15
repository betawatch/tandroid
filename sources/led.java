// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class led {
    public static final led b;
    public q53 a;

    static {
        led ledVar = new led();
        ledVar.a = null;
        b = ledVar;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        led ledVar = b;
        synchronized (ledVar) {
            q53Var = ledVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                ledVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
