// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class al7 {
    public static final Object b = new Object();
    public static al7 c;
    public os2 a;

    public static al7 c() {
        al7 al7Var;
        synchronized (b) {
            n4f.j("MlKitContext has not been initialized", c != null);
            al7Var = c;
            n4f.h(al7Var);
        }
        return al7Var;
    }

    public static al7 d(Context context, Executor executor) {
        al7 al7Var;
        synchronized (b) {
            boolean z = false;
            n4f.j("MlKitContext is already initialized", c == null);
            al7 al7Var2 = new al7();
            c = al7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList F = new y17(context, new qt9((Object) MlKitComponentDiscoveryService.class, (byte) 22), z, (byte) 16).F();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            k32 k32Var = ls2.q;
            arrayList.addAll(F);
            arrayList2.add(wr2.c(context, Context.class, new Class[0]));
            arrayList2.add(wr2.c(al7Var2, al7.class, new Class[0]));
            os2 os2Var = new os2(executor, arrayList, arrayList2, k32Var);
            al7Var2.a = os2Var;
            os2Var.n(true);
            al7Var = c;
        }
        return al7Var;
    }

    public final Object a(Class cls) {
        n4f.j("MlKitContext has been deleted", c == this);
        n4f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
