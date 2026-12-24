// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fu7 {
    public static final Object b = new Object();
    public static fu7 c;
    public qv2 a;

    public static fu7 c() {
        fu7 fu7Var;
        synchronized (b) {
            zkf.j("MlKitContext has not been initialized", c != null);
            fu7Var = c;
            zkf.h(fu7Var);
        }
        return fu7Var;
    }

    public static fu7 d(Context context, Executor executor) {
        fu7 fu7Var;
        synchronized (b) {
            zkf.j("MlKitContext is already initialized", c == null);
            fu7 fu7Var2 = new fu7();
            c = fu7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList m = new ab7((Object) context, (Object) new ew6(MlKitComponentDiscoveryService.class), (byte) 16).m();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gs2 gs2Var = nv2.q;
            arrayList.addAll(m);
            arrayList2.add(yu2.c(context, Context.class, new Class[0]));
            arrayList2.add(yu2.c(fu7Var2, fu7.class, new Class[0]));
            qv2 qv2Var = new qv2(executor, arrayList, arrayList2, gs2Var);
            fu7Var2.a = qv2Var;
            qv2Var.m(true);
            fu7Var = c;
        }
        return fu7Var;
    }

    public final Object a(Class cls) {
        zkf.j("MlKitContext has been deleted", c == this);
        zkf.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
