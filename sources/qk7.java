// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qk7 extends nk7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public qk7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // nk7, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        b3.g(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        jdf jdfVar = new jdf(Executors.callable(runnable, null));
        return new ok7(jdfVar, this.b.schedule(jdfVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        pk7 pk7Var = new pk7(runnable);
        return new ok7(pk7Var, this.b.scheduleAtFixedRate(pk7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        pk7 pk7Var = new pk7(runnable);
        return new ok7(pk7Var, this.b.scheduleWithFixedDelay(pk7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        jdf jdfVar = new jdf(callable);
        return new ok7(jdfVar, this.b.schedule(jdfVar, j, timeUnit));
    }
}
