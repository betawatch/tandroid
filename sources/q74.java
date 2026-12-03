// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q74 extends p74 implements vf3 {
    public final Executor c;

    public q74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // vf3
    public final fr3 a(long j, kyb kybVar, jz2 jz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(kybVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                az5 az5Var = (az5) jz2Var.get(jj5.c);
                if (az5Var != null) {
                    az5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new er3(scheduledFuture) : zc3.w.a(j, kybVar, jz2Var);
    }

    @Override // vf3
    public final void b(long j, vb1 vb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            cxd cxdVar = new cxd(this, vb1Var, (byte) 8);
            jz2 jz2Var = vb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(cxdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                az5 az5Var = (az5) jz2Var.get(jj5.c);
                if (az5Var != null) {
                    az5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            vb1Var.v(new qb1(scheduledFuture, (byte) 0));
        } else {
            zc3.w.b(j, vb1Var);
        }
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            az5 az5Var = (az5) jz2Var.get(jj5.c);
            if (az5Var != null) {
                az5Var.cancel(cancellationException);
            }
            pe3 pe3Var = cr3.a;
            pd3.c.c(jz2Var, runnable);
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
        return (obj instanceof q74) && ((q74) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // mz2
    public final String toString() {
        return this.c.toString();
    }
}
