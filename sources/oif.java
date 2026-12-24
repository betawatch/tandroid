// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class oif {
    public static vu7 a(ExecutorService executorService) {
        return executorService instanceof vu7 ? (vu7) executorService : executorService instanceof ScheduledExecutorService ? new yu7((ScheduledExecutorService) executorService) : new vu7(executorService);
    }
}
