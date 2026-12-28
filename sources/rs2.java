// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs2 implements n59 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rs2(byte b) {
        this.a = b;
    }

    @Override // n59
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                d96 d96Var = ExecutorsRegistrar.a;
                return new lh3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new n73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                d96 d96Var2 = ExecutorsRegistrar.a;
                return new lh3(Executors.newCachedThreadPool(new n73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                d96 d96Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new n73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
