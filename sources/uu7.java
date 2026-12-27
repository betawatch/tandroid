// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uu7 extends ru7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public uu7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // ru7, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        a3.g(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        sae saeVar = new sae(Executors.callable(runnable, null));
        return new su7(saeVar, this.b.schedule(saeVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tu7 tu7Var = new tu7(runnable);
        return new su7(tu7Var, this.b.scheduleAtFixedRate(tu7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        tu7 tu7Var = new tu7(runnable);
        return new su7(tu7Var, this.b.scheduleWithFixedDelay(tu7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        sae saeVar = new sae(callable);
        return new su7(saeVar, this.b.schedule(saeVar, j, timeUnit));
    }
}
