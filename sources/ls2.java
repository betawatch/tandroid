// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ls2 implements e29 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ls2(byte b) {
        this.a = b;
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                e66 e66Var = ExecutorsRegistrar.a;
                return new ag3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new p73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                e66 e66Var2 = ExecutorsRegistrar.a;
                return new ag3(Executors.newCachedThreadPool(new p73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                e66 e66Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new p73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
