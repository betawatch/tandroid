// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class aad {
    public static final aad b;
    public u43 a;

    static {
        aad aadVar = new aad();
        aadVar.a = null;
        b = aadVar;
    }

    public static u43 a(Context context) {
        u43 u43Var;
        aad aadVar = b;
        synchronized (aadVar) {
            u43Var = aadVar.a;
            if (u43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                u43Var = new u43(context, false);
                aadVar.a = u43Var;
            }
        }
        return u43Var;
    }
}
