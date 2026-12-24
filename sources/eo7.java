// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eo7 {
    public static final Object b = new Object();
    public static eo7 c;
    public gt2 a;

    public static eo7 c() {
        eo7 eo7Var;
        synchronized (b) {
            raf.j("MlKitContext has not been initialized", c != null);
            eo7Var = c;
            raf.h(eo7Var);
        }
        return eo7Var;
    }

    public static eo7 d(Context context, Executor executor) {
        eo7 eo7Var;
        synchronized (b) {
            raf.j("MlKitContext is already initialized", c == null);
            eo7 eo7Var2 = new eo7();
            c = eo7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList E = new vj2((Object) context, (Object) new cq6(MlKitComponentDiscoveryService.class, (byte) 18), (byte) 17).E();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i32 i32Var = dt2.q;
            arrayList.addAll(E);
            arrayList2.add(os2.c(context, Context.class, new Class[0]));
            arrayList2.add(os2.c(eo7Var2, eo7.class, new Class[0]));
            gt2 gt2Var = new gt2(executor, arrayList, arrayList2, i32Var);
            eo7Var2.a = gt2Var;
            gt2Var.m(true);
            eo7Var = c;
        }
        return eo7Var;
    }

    public final Object a(Class cls) {
        raf.j("MlKitContext has been deleted", c == this);
        raf.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
