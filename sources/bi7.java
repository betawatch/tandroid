// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bi7 extends yh7 implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public bi7(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // yh7, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        b3.g(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        idf idfVar = new idf(Executors.callable(runnable, null));
        return new zh7(idfVar, this.b.schedule(idfVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ai7 ai7Var = new ai7(runnable);
        return new zh7(ai7Var, this.b.scheduleAtFixedRate(ai7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ai7 ai7Var = new ai7(runnable);
        return new zh7(ai7Var, this.b.scheduleWithFixedDelay(ai7Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        idf idfVar = new idf(callable);
        return new zh7(idfVar, this.b.schedule(idfVar, j, timeUnit));
    }
}
