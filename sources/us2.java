// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class us2 implements v49 {
    public final /* synthetic */ byte a;

    public /* synthetic */ us2(byte b) {
        this.a = b;
    }

    @Override // v49
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                z76 z76Var = ExecutorsRegistrar.a;
                return new kg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new x73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                z76 z76Var2 = ExecutorsRegistrar.a;
                return new kg3(Executors.newCachedThreadPool(new x73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                z76 z76Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new x73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
