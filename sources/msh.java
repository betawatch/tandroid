// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class msh {
    public static on7 a(ExecutorService executorService) {
        return executorService instanceof on7 ? (on7) executorService : executorService instanceof ScheduledExecutorService ? new rn7((ScheduledExecutorService) executorService) : new on7(executorService);
    }
}
