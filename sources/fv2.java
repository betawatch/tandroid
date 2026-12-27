// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv2 implements kd9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fv2(byte b) {
        this.a = b;
    }

    @Override // kd9
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                df6 df6Var = ExecutorsRegistrar.a;
                return new fk3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new ia3("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                df6 df6Var2 = ExecutorsRegistrar.a;
                return new fk3(Executors.newCachedThreadPool(new ia3("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                df6 df6Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new ia3("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
