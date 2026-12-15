// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt2 implements x59 {
    public final /* synthetic */ byte a;

    public /* synthetic */ gt2(byte b) {
        this.a = b;
    }

    @Override // x59
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                v86 v86Var = ExecutorsRegistrar.a;
                return new wg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new l83("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                v86 v86Var2 = ExecutorsRegistrar.a;
                return new wg3(Executors.newCachedThreadPool(new l83("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                v86 v86Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new l83("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
