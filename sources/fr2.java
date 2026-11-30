// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fr2 implements k09 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fr2(byte b) {
        this.a = b;
    }

    @Override // k09
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                n46 n46Var = ExecutorsRegistrar.a;
                return new ne3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new b63("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                n46 n46Var2 = ExecutorsRegistrar.a;
                return new ne3(Executors.newCachedThreadPool(new b63("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                n46 n46Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new b63("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
