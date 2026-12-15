// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class an7 {
    public static final Object b = new Object();
    public static an7 c;
    public it2 a;

    public static an7 c() {
        an7 an7Var;
        synchronized (b) {
            l7f.j("MlKitContext has not been initialized", c != null);
            an7Var = c;
            l7f.h(an7Var);
        }
        return an7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static an7 e(Context context, Executor executor) {
        an7 an7Var;
        synchronized (b) {
            boolean z = false;
            l7f.j("MlKitContext is already initialized", c == null);
            an7 an7Var2 = new an7();
            c = an7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList A = new v37(context, new pv2(MlKitComponentDiscoveryService.class), z, (byte) 15).A();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            p32 p32Var = ft2.q;
            arrayList.addAll(A);
            arrayList2.add(qs2.c(context, Context.class, new Class[0]));
            arrayList2.add(qs2.c(an7Var2, an7.class, new Class[0]));
            it2 it2Var = new it2(executor, arrayList, arrayList2, p32Var);
            an7Var2.a = it2Var;
            it2Var.n(true);
            an7Var = c;
        }
        return an7Var;
    }

    public final Object a(Class cls) {
        l7f.j("MlKitContext has been deleted", c == this);
        l7f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
