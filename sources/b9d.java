// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class b9d {
    public static final b9d b;
    public b43 a;

    static {
        b9d b9dVar = new b9d();
        b9dVar.a = null;
        b = b9dVar;
    }

    public static b43 a(Context context) {
        b43 b43Var;
        b9d b9dVar = b;
        synchronized (b9dVar) {
            b43Var = b9dVar.a;
            if (b43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                b43Var = new b43(context, (byte) 1);
                b9dVar.a = b43Var;
            }
        }
        return b43Var;
    }
}
