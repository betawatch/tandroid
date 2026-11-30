// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e6d {
    public static final e6d b;
    public aj4 a;

    static {
        e6d e6dVar = new e6d();
        e6dVar.a = null;
        b = e6dVar;
    }

    public static aj4 a(Context context) {
        aj4 aj4Var;
        e6d e6dVar = b;
        synchronized (e6dVar) {
            aj4Var = e6dVar.a;
            if (aj4Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                aj4Var = new aj4(context);
                e6dVar.a = aj4Var;
            }
        }
        return aj4Var;
    }
}
