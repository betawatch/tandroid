// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ss2 implements f79 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ss2(byte b) {
        this.a = b;
    }

    @Override // f79
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                h96 h96Var = ExecutorsRegistrar.a;
                return new mh3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new o73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                h96 h96Var2 = ExecutorsRegistrar.a;
                return new mh3(Executors.newCachedThreadPool(new o73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                h96 h96Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new o73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
