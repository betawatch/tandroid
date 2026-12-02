// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pk7 {
    public static final Object b = new Object();
    public static pk7 c;
    public ns2 a;

    public static pk7 c() {
        pk7 pk7Var;
        synchronized (b) {
            v2f.j("MlKitContext has not been initialized", c != null);
            pk7Var = c;
            v2f.h(pk7Var);
        }
        return pk7Var;
    }

    public static pk7 d(Context context, Executor executor) {
        pk7 pk7Var;
        synchronized (b) {
            boolean z = false;
            v2f.j("MlKitContext is already initialized", c == null);
            pk7 pk7Var2 = new pk7();
            c = pk7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new n17(context, new ls9((Object) MlKitComponentDiscoveryService.class, (byte) 22), z, (byte) 16).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k32 k32Var = ks2.q;
            arrayList.addAll(C);
            arrayList2.add(vr2.c(context, Context.class, new Class[0]));
            arrayList2.add(vr2.c(pk7Var2, pk7.class, new Class[0]));
            ns2 ns2Var = new ns2(executor, arrayList, arrayList2, k32Var);
            pk7Var2.a = ns2Var;
            ns2Var.l(true);
            pk7Var = c;
        }
        return pk7Var;
    }

    public final Object a(Class cls) {
        v2f.j("MlKitContext has been deleted", c == this);
        v2f.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
