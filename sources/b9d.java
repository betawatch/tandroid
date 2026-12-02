// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
