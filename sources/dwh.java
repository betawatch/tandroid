// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class dwh {
    public static to7 a(ExecutorService executorService) {
        return executorService instanceof to7 ? (to7) executorService : executorService instanceof ScheduledExecutorService ? new wo7((ScheduledExecutorService) executorService) : new to7(executorService);
    }
}
