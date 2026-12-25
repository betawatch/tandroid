// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ghf {
    public static hu7 a(ExecutorService executorService) {
        return executorService instanceof hu7 ? (hu7) executorService : executorService instanceof ScheduledExecutorService ? new ku7((ScheduledExecutorService) executorService) : new hu7(executorService);
    }
}
