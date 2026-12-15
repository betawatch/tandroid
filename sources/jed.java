// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jed {
    public static final jed b;
    public q53 a;

    static {
        jed jedVar = new jed();
        jedVar.a = null;
        b = jedVar;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        jed jedVar = b;
        synchronized (jedVar) {
            q53Var = jedVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                jedVar.a = q53Var;
            }
        }
        return q53Var;
    }
}
