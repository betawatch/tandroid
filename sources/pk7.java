// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pk7 {
    public static final Object b = new Object();
    public static pk7 c;
    public os2 a;

    public static pk7 c() {
        pk7 pk7Var;
        synchronized (b) {
            u2f.j("MlKitContext has not been initialized", c != null);
            pk7Var = c;
            u2f.h(pk7Var);
        }
        return pk7Var;
    }

    public static pk7 d(Context context, Executor executor) {
        pk7 pk7Var;
        synchronized (b) {
            boolean z = false;
            u2f.j("MlKitContext is already initialized", c == null);
            pk7 pk7Var2 = new pk7();
            c = pk7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new o17(context, new ls9((Object) MlKitComponentDiscoveryService.class, (byte) 22), z, (byte) 16).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            l32 l32Var = ls2.q;
            arrayList.addAll(C);
            arrayList2.add(wr2.c(context, Context.class, new Class[0]));
            arrayList2.add(wr2.c(pk7Var2, pk7.class, new Class[0]));
            os2 os2Var = new os2(executor, arrayList, arrayList2, l32Var);
            pk7Var2.a = os2Var;
            os2Var.l(true);
            pk7Var = c;
        }
        return pk7Var;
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
