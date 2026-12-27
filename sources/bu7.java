// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bu7 {
    public static final Object b = new Object();
    public static bu7 c;
    public iv2 a;

    public static bu7 c() {
        bu7 bu7Var;
        synchronized (b) {
            g4h.j("MlKitContext has not been initialized", c != null);
            bu7Var = c;
            g4h.h(bu7Var);
        }
        return bu7Var;
    }

    public static bu7 d(Context context, Executor executor) {
        bu7 bu7Var;
        synchronized (b) {
            g4h.j("MlKitContext is already initialized", c == null);
            bu7 bu7Var2 = new bu7();
            c = bu7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList h = new sa7((Object) context, (Object) new mgf((Object) MlKitComponentDiscoveryService.class, (byte) 23), (byte) 16).h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            yr2 yr2Var = fv2.q;
            arrayList.addAll(h);
            arrayList2.add(qu2.c(context, Context.class, new Class[0]));
            arrayList2.add(qu2.c(bu7Var2, bu7.class, new Class[0]));
            iv2 iv2Var = new iv2(executor, arrayList, arrayList2, yr2Var);
            bu7Var2.a = iv2Var;
            iv2Var.l(true);
            bu7Var = c;
        }
        return bu7Var;
    }

    public final Object a(Class cls) {
        g4h.j("MlKitContext has been deleted", c == this);
        g4h.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
