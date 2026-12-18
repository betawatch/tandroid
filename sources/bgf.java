// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class bgf {
    public static jt7 a(ExecutorService executorService) {
        return executorService instanceof jt7 ? (jt7) executorService : executorService instanceof ScheduledExecutorService ? new mt7((ScheduledExecutorService) executorService) : new jt7(executorService);
    }
}
