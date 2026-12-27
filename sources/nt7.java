// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nt7 {
    public static final Object b = new Object();
    public static nt7 c;
    public hv2 a;

    public static nt7 c() {
        nt7 nt7Var;
        synchronized (b) {
            t2h.j("MlKitContext has not been initialized", c != null);
            nt7Var = c;
            t2h.h(nt7Var);
        }
        return nt7Var;
    }

    public static nt7 d(Context context, Executor executor) {
        nt7 nt7Var;
        synchronized (b) {
            t2h.j("MlKitContext is already initialized", c == null);
            nt7 nt7Var2 = new nt7();
            c = nt7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList h = new ea7((Object) context, (Object) new xef((Object) MlKitComponentDiscoveryService.class, (byte) 23), (byte) 16).h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            xr2 xr2Var = ev2.q;
            arrayList.addAll(h);
            arrayList2.add(pu2.c(context, Context.class, new Class[0]));
            arrayList2.add(pu2.c(nt7Var2, nt7.class, new Class[0]));
            hv2 hv2Var = new hv2(executor, arrayList, arrayList2, xr2Var);
            nt7Var2.a = hv2Var;
            hv2Var.l(true);
            nt7Var = c;
        }
        return nt7Var;
    }

    public final Object a(Class cls) {
        t2h.j("MlKitContext has been deleted", c == this);
        t2h.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
