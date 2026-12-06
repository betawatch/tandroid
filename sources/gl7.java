// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gl7 {
    public static final Object b = new Object();
    public static gl7 c;
    public ss2 a;

    public static gl7 c() {
        gl7 gl7Var;
        synchronized (b) {
            r4f.j("MlKitContext has not been initialized", c != null);
            gl7Var = c;
            r4f.h(gl7Var);
        }
        return gl7Var;
    }

    public static gl7 d(Context context, Executor executor) {
        gl7 gl7Var;
        synchronized (b) {
            boolean z = false;
            r4f.j("MlKitContext is already initialized", c == null);
            gl7 gl7Var2 = new gl7();
            c = gl7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList z2 = new e27(context, new mhd(MlKitComponentDiscoveryService.class), z, (byte) 15).z();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            p32 p32Var = ps2.q;
            arrayList.addAll(z2);
            arrayList2.add(as2.c(context, Context.class, new Class[0]));
            arrayList2.add(as2.c(gl7Var2, gl7.class, new Class[0]));
            ss2 ss2Var = new ss2(executor, arrayList, arrayList2, p32Var);
            gl7Var2.a = ss2Var;
            ss2Var.l(true);
            gl7Var = c;
        }
        return gl7Var;
    }

    public final Object a(Class cls) {
        r4f.j("MlKitContext has been deleted", c == this);
        r4f.h(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
