// default package

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class p4i {
    public static yh7 a(ExecutorService executorService) {
        return executorService instanceof yh7 ? (yh7) executorService : executorService instanceof ScheduledExecutorService ? new bi7((ScheduledExecutorService) executorService) : new yh7(executorService);
    }
}
