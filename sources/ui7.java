// default package

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ui7 {
    public static final Object b = new Object();
    public static ui7 c;
    public hr2 a;

    public static ui7 c() {
        ui7 ui7Var;
        synchronized (b) {
            r0f.j("MlKitContext has not been initialized", c != null);
            ui7Var = c;
            r0f.h(ui7Var);
        }
        return ui7Var;
    }

    public static ui7 d(Context context, Executor executor) {
        ui7 ui7Var;
        synchronized (b) {
            r0f.j("MlKitContext is already initialized", c == null);
            ui7 ui7Var2 = new ui7();
            c = ui7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList C = new uh2(context, new al6(MlKitComponentDiscoveryService.class, (byte) 19), (byte) 17).C();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            h22 h22Var = er2.q;
            arrayList.addAll(C);
            arrayList2.add(pq2.c(context, Context.class, new Class[0]));
            arrayList2.add(pq2.c(ui7Var2, ui7.class, new Class[0]));
            hr2 hr2Var = new hr2(executor, arrayList, arrayList2, h22Var);
            ui7Var2.a = hr2Var;
            hr2Var.n(true);
            ui7Var = c;
        }
        return ui7Var;
    }

    public final Object a(Class cls) {
        r0f.j("MlKitContext has been deleted", c == this);
        r0f.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
