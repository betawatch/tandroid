// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
