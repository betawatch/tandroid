// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ih7 {
    public static final Object b = new Object();
    public static ih7 c;
    public iq2 a;

    public static ih7 c() {
        ih7 ih7Var;
        synchronized (b) {
            c7i.j("MlKitContext has not been initialized", c != null);
            ih7Var = c;
            c7i.h(ih7Var);
        }
        return ih7Var;
    }

    public static void d(Context context) {
        synchronized (b) {
            e(context, TaskExecutors.MAIN_THREAD);
        }
    }

    public static ih7 e(Context context, Executor executor) {
        ih7 ih7Var;
        synchronized (b) {
            boolean z = false;
            c7i.j("MlKitContext is already initialized", c == null);
            ih7 ih7Var2 = new ih7();
            c = ih7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList l = new yg2(context, new pk6(MlKitComponentDiscoveryService.class, (byte) 23), z, (byte) 22).l();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            an2 an2Var = fq2.q;
            arrayList.addAll(l);
            arrayList2.add(qp2.c(context, Context.class, new Class[0]));
            arrayList2.add(qp2.c(ih7Var2, ih7.class, new Class[0]));
            iq2 iq2Var = new iq2(executor, arrayList, arrayList2, an2Var);
            ih7Var2.a = iq2Var;
            iq2Var.l(true);
            ih7Var = c;
        }
        return ih7Var;
    }

    public final Object a(Class cls) {
        c7i.j("MlKitContext has been deleted", c == this);
        c7i.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
