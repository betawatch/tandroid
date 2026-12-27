// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class soh extends foh implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public soh(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // foh, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        a3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        woh wohVar = new woh(Executors.callable(runnable, null));
        return new hoh(wohVar, this.b.schedule(wohVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        roh rohVar = new roh(runnable);
        return new hoh(rohVar, this.b.scheduleAtFixedRate(rohVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        roh rohVar = new roh(runnable);
        return new hoh(rohVar, this.b.scheduleWithFixedDelay(rohVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        woh wohVar = new woh(callable);
        return new hoh(wohVar, this.b.schedule(wohVar, j, timeUnit));
    }
}
