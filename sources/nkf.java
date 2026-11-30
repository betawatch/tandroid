// default package

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nkf extends akf implements ScheduledExecutorService {
    public final ScheduledExecutorService b;

    public nkf(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.b = scheduledExecutorService;
    }

    @Override // akf, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        a3.j(this);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        rkf rkfVar = new rkf(Executors.callable(runnable, null));
        return new ckf(rkfVar, this.b.schedule(rkfVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mkf mkfVar = new mkf(runnable);
        return new ckf(mkfVar, this.b.scheduleAtFixedRate(mkfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        mkf mkfVar = new mkf(runnable);
        return new ckf(mkfVar, this.b.scheduleWithFixedDelay(mkfVar, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        rkf rkfVar = new rkf(callable);
        return new ckf(rkfVar, this.b.schedule(rkfVar, j, timeUnit));
    }
}
