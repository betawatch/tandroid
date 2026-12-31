// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fqi extends spi implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public fqi(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // spi, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        b3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        jqi jqiVar = new jqi(Executors.callable(runnable, null));
        return new upi(jqiVar, this.b.schedule(jqiVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        eqi eqiVar = new eqi(runnable);
        return new upi(eqiVar, this.b.scheduleAtFixedRate(eqiVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        eqi eqiVar = new eqi(runnable);
        return new upi(eqiVar, this.b.scheduleWithFixedDelay(eqiVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        jqi jqiVar = new jqi(callable);
        return new upi(jqiVar, this.b.schedule(jqiVar, j, timeUnit));
    }
}
