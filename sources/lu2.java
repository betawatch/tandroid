// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lu2 implements vc9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ lu2(byte b) {
        this.a = b;
    }

    @Override // vc9
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                ee6 ee6Var = ExecutorsRegistrar.a;
                return new lj3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new o93("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                ee6 ee6Var2 = ExecutorsRegistrar.a;
                return new lj3(Executors.newCachedThreadPool(new o93("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                ee6 ee6Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new o93("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
