// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class do7 {
    public static final Object b = new Object();
    public static do7 c;
    public us2 a;

    public static do7 c() {
        do7 do7Var;
        synchronized (b) {
            ryh.j("MlKitContext has not been initialized", c != null);
            do7Var = c;
            ryh.h(do7Var);
        }
        return do7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static do7 e(Context context, Executor executor) {
        do7 do7Var;
        synchronized (b) {
            ryh.j("MlKitContext is already initialized", c == null);
            do7 do7Var2 = new do7();
            c = do7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList H = new gj2(context, new kq6(MlKitComponentDiscoveryService.class, (byte) 24), (byte) 20).H();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            kp2 kp2Var = rs2.q;
            arrayList.addAll(H);
            arrayList2.add(cs2.c(context, Context.class, new Class[0]));
            arrayList2.add(cs2.c(do7Var2, do7.class, new Class[0]));
            us2 us2Var = new us2(executor, arrayList, arrayList2, kp2Var);
            do7Var2.a = us2Var;
            us2Var.l(true);
            do7Var = c;
        }
        return do7Var;
    }

    public final Object a(Class cls) {
        ryh.j("MlKitContext has been deleted", c == this);
        ryh.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
