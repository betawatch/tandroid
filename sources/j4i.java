// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class j4i {
    public static nk7 a(ExecutorService executorService) {
        return executorService instanceof nk7 ? (nk7) executorService : executorService instanceof ScheduledExecutorService ? new qk7((ScheduledExecutorService) executorService) : new nk7(executorService);
    }
}
