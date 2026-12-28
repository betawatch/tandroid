// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a1g {
    public static final a1g b;
    public cl0 a;

    static {
        a1g a1gVar = new a1g();
        a1gVar.a = null;
        b = a1gVar;
    }

    public static cl0 a(Context context) {
        cl0 cl0Var;
        a1g a1gVar = b;
        synchronized (a1gVar) {
            cl0Var = a1gVar.a;
            if (cl0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                cl0Var = new cl0(context, false);
                a1gVar.a = cl0Var;
            }
        }
        return cl0Var;
    }
}
