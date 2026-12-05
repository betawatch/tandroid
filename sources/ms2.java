// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ms2 implements m39 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms2(byte b) {
        this.a = b;
    }

    @Override // m39
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                p66 p66Var = ExecutorsRegistrar.a;
                return new ag3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new p73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                p66 p66Var2 = ExecutorsRegistrar.a;
                return new ag3(Executors.newCachedThreadPool(new p73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                p66 p66Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new p73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
