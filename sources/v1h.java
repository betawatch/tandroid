// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class v1h {
    public static ru7 a(ExecutorService executorService) {
        return executorService instanceof ru7 ? (ru7) executorService : executorService instanceof ScheduledExecutorService ? new uu7((ScheduledExecutorService) executorService) : new ru7(executorService);
    }
}
