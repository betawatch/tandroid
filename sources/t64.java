// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t64 extends s64 implements ff3 {
    public final Executor c;

    public t64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // ff3
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(pvbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
                if (ax5Var != null) {
                    ax5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new kq3(scheduledFuture) : ic3.w.a(j, pvbVar, sy2Var);
    }

    @Override // ff3
    public final void b(long j, xb1 xb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            ttd ttdVar = new ttd(this, xb1Var, (byte) 8);
            sy2 sy2Var = xb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(ttdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
                if (ax5Var != null) {
                    ax5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xb1Var.v(new sb1(scheduledFuture, (byte) 0));
        } else {
            ic3.w.b(j, xb1Var);
        }
    }

    @Override // vy2
    public final void c(sy2 sy2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            ax5 ax5Var = (ax5) sy2Var.get(jh5.c);
            if (ax5Var != null) {
                ax5Var.cancel(cancellationException);
            }
            yd3 yd3Var = iq3.a;
            yc3.c.c(sy2Var, runnable);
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
        return (obj instanceof t64) && ((t64) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // vy2
    public final String toString() {
        return this.c.toString();
    }
}
