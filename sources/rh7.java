// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rh7 {
    public static final Object b = new Object();
    public static rh7 c;
    public gr2 a;

    public static rh7 c() {
        rh7 rh7Var;
        synchronized (b) {
            vye.j("MlKitContext has not been initialized", c != null);
            rh7Var = c;
            vye.h(rh7Var);
        }
        return rh7Var;
    }

    public static rh7 d(Context context, Executor executor) {
        rh7 rh7Var;
        synchronized (b) {
            vye.j("MlKitContext is already initialized", c == null);
            rh7 rh7Var2 = new rh7();
            c = rh7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList q = new th2(context, new wj6(MlKitComponentDiscoveryService.class, (byte) 20), (byte) 17).q();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            h22 h22Var = dr2.q;
            arrayList.addAll(q);
            arrayList2.add(oq2.c(context, Context.class, new Class[0]));
            arrayList2.add(oq2.c(rh7Var2, rh7.class, new Class[0]));
            gr2 gr2Var = new gr2(executor, arrayList, arrayList2, h22Var);
            rh7Var2.a = gr2Var;
            gr2Var.o(true);
            rh7Var = c;
        }
        return rh7Var;
    }

    public final Object a(Class cls) {
        vye.j("MlKitContext has been deleted", c == this);
        vye.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
