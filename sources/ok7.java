// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ok7 {
    public static final Object b = new Object();
    public static ok7 c;
    public ns2 a;

    public static ok7 c() {
        ok7 ok7Var;
        synchronized (b) {
            u2f.j("MlKitContext has not been initialized", c != null);
            ok7Var = c;
            u2f.h(ok7Var);
        }
        return ok7Var;
    }

    public static ok7 d(Context context, Executor executor) {
        ok7 ok7Var;
        synchronized (b) {
            boolean z = false;
            u2f.j("MlKitContext is already initialized", c == null);
            ok7 ok7Var2 = new ok7();
            c = ok7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new m17(context, new ks9((Object) MlKitComponentDiscoveryService.class, (byte) 22), z, (byte) 16).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k32 k32Var = ks2.q;
            arrayList.addAll(C);
            arrayList2.add(vr2.c(context, Context.class, new Class[0]));
            arrayList2.add(vr2.c(ok7Var2, ok7.class, new Class[0]));
            ns2 ns2Var = new ns2(executor, arrayList, arrayList2, k32Var);
            ok7Var2.a = ns2Var;
            ns2Var.l(true);
            ok7Var = c;
        }
        return ok7Var;
    }

    public final Object a(Class cls) {
        u2f.j("MlKitContext has been deleted", c == this);
        u2f.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
