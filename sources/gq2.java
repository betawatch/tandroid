// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gq2 implements oy8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ gq2(byte b) {
        this.a = b;
    }

    @Override // oy8
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                r36 r36Var = ExecutorsRegistrar.a;
                return new re3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new u43("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                r36 r36Var2 = ExecutorsRegistrar.a;
                return new re3(Executors.newCachedThreadPool(new u43("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                r36 r36Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new u43("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
