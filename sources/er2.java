// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class er2 implements bz8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ er2(byte b) {
        this.a = b;
    }

    @Override // bz8
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                k36 k36Var = ExecutorsRegistrar.a;
                return new ke3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new z53("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                k36 k36Var2 = ExecutorsRegistrar.a;
                return new ke3(Executors.newCachedThreadPool(new z53("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                k36 k36Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new z53("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
