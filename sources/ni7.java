// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ni7 {
    public static final Object b = new Object();
    public static ni7 c;
    public ds2 a;

    public static ni7 c() {
        ni7 ni7Var;
        synchronized (b) {
            hze.j("MlKitContext has not been initialized", c != null);
            ni7Var = c;
            hze.h(ni7Var);
        }
        return ni7Var;
    }

    public static ni7 d(Context context, Executor executor) {
        ni7 ni7Var;
        synchronized (b) {
            hze.j("MlKitContext is already initialized", c == null);
            ni7 ni7Var2 = new ni7();
            c = ni7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList p = new nz6(context, new rk6(MlKitComponentDiscoveryService.class, (byte) 19), (byte) 16).p();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            d32 d32Var = as2.q;
            arrayList.addAll(p);
            arrayList2.add(lr2.c(context, Context.class, new Class[0]));
            arrayList2.add(lr2.c(ni7Var2, ni7.class, new Class[0]));
            ds2 ds2Var = new ds2(executor, arrayList, arrayList2, d32Var);
            ni7Var2.a = ds2Var;
            ds2Var.n(true);
            ni7Var = c;
        }
        return ni7Var;
    }

    public final Object a(Class cls) {
        hze.j("MlKitContext has been deleted", c == this);
        hze.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
