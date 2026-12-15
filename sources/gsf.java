// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class gsf extends trf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public gsf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // trf, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        a3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ksf ksfVar = new ksf(Executors.callable(runnable, null));
        return new vrf(ksfVar, this.b.schedule(ksfVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fsf fsfVar = new fsf(runnable);
        return new vrf(fsfVar, this.b.scheduleAtFixedRate(fsfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        fsf fsfVar = new fsf(runnable);
        return new vrf(fsfVar, this.b.scheduleWithFixedDelay(fsfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        ksf ksfVar = new ksf(callable);
        return new vrf(ksfVar, this.b.schedule(ksfVar, j, timeUnit));
    }
}
