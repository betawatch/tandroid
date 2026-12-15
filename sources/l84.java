// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l84 extends k84 implements rg3 {
    public final Executor c;

    public l84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // rg3
    public final bs3 a(long j, n2c n2cVar, d03 d03Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(n2cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                p16 p16Var = (p16) d03Var.get(xl5.c);
                if (p16Var != null) {
                    p16Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new as3(scheduledFuture) : wd3.w.a(j, n2cVar, d03Var);
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            b1e b1eVar = new b1e(this, jc1Var, (byte) 8);
            d03 d03Var = jc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(b1eVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                p16 p16Var = (p16) d03Var.get(xl5.c);
                if (p16Var != null) {
                    p16Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            jc1Var.v(new ec1(scheduledFuture, (byte) 0));
        } else {
            wd3.w.b(j, jc1Var);
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            p16 p16Var = (p16) d03Var.get(xl5.c);
            if (p16Var != null) {
                p16Var.cancel(cancellationException);
            }
            mf3 mf3Var = yr3.a;
            me3.c.c(d03Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.c;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l84) && ((l84) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // g03
    public final String toString() {
        return this.c.toString();
    }
}
