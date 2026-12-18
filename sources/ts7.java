// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ts7 {
    public static final Object b = new Object();
    public static ts7 c;
    public nu2 a;

    public static ts7 c() {
        ts7 ts7Var;
        synchronized (b) {
            mif.j("MlKitContext has not been initialized", c != null);
            ts7Var = c;
            mif.h(ts7Var);
        }
        return ts7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static ts7 e(Context context, Executor executor) {
        ts7 ts7Var;
        synchronized (b) {
            mif.j("MlKitContext is already initialized", c == null);
            ts7 ts7Var2 = new ts7();
            c = ts7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList p = new yk2((Object) context, (Object) new uu6(MlKitComponentDiscoveryService.class), (byte) 17).p();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            dr2 dr2Var = ku2.q;
            arrayList.addAll(p);
            arrayList2.add(vt2.c(context, Context.class, new Class[0]));
            arrayList2.add(vt2.c(ts7Var2, ts7.class, new Class[0]));
            nu2 nu2Var = new nu2(executor, arrayList, arrayList2, dr2Var);
            ts7Var2.a = nu2Var;
            nu2Var.m(true);
            ts7Var = c;
        }
        return ts7Var;
    }

    public final Object a(Class cls) {
        mif.j("MlKitContext has been deleted", c == this);
        mif.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
