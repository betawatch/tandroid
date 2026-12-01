// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a9d {
    public static final a9d b;
    public b43 a;

    static {
        a9d a9dVar = new a9d();
        a9dVar.a = null;
        b = a9dVar;
    }

    public static b43 a(Context context) {
        b43 b43Var;
        a9d a9dVar = b;
        synchronized (a9dVar) {
            b43Var = a9dVar.a;
            if (b43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                b43Var = new b43(context, (byte) 1);
                a9dVar.a = b43Var;
            }
        }
        return b43Var;
    }
}
