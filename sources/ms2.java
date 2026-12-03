// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ms2 implements f29 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ms2(byte b) {
        this.a = b;
    }

    @Override // f29
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                g66 g66Var = ExecutorsRegistrar.a;
                return new bg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new q73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                g66 g66Var2 = ExecutorsRegistrar.a;
                return new bg3(Executors.newCachedThreadPool(new q73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                g66 g66Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new q73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
