// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class h0h {
    public static du7 a(ExecutorService executorService) {
        return executorService instanceof du7 ? (du7) executorService : executorService instanceof ScheduledExecutorService ? new gu7((ScheduledExecutorService) executorService) : new du7(executorService);
    }
}
