// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rt7 {
    public static final Object b = new Object();
    public static rt7 c;
    public ov2 a;

    public static rt7 c() {
        rt7 rt7Var;
        synchronized (b) {
            rjf.j("MlKitContext has not been initialized", c != null);
            rt7Var = c;
            rjf.h(rt7Var);
        }
        return rt7Var;
    }

    public static rt7 d(Context context, Executor executor) {
        rt7 rt7Var;
        synchronized (b) {
            rjf.j("MlKitContext is already initialized", c == null);
            rt7 rt7Var2 = new rt7();
            c = rt7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList m = new la7((Object) context, (Object) new bw6(MlKitComponentDiscoveryService.class), (byte) 16).m();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            es2 es2Var = lv2.q;
            arrayList.addAll(m);
            arrayList2.add(wu2.c(context, Context.class, new Class[0]));
            arrayList2.add(wu2.c(rt7Var2, rt7.class, new Class[0]));
            ov2 ov2Var = new ov2(executor, arrayList, arrayList2, es2Var);
            rt7Var2.a = ov2Var;
            ov2Var.m(true);
            rt7Var = c;
        }
        return rt7Var;
    }

    public final Object a(Class cls) {
        rjf.j("MlKitContext has been deleted", c == this);
        rjf.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
