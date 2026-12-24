// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rc4 extends qc4 implements kk3 {
    public final Executor c;

    public rc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // kk3
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(ndcVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h86 h86Var = (h86) k23Var.get(nu7.b);
                if (h86Var != null) {
                    h86Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new zv3(scheduledFuture) : ug3.w.a(j, ndcVar, k23Var);
    }

    @Override // kk3
    public final void b(long j, zd1 zd1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            mee meeVar = new mee(this, zd1Var, (byte) 8);
            k23 k23Var = zd1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(meeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                h86 h86Var = (h86) k23Var.get(nu7.b);
                if (h86Var != null) {
                    h86Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            zd1Var.v(new ud1(scheduledFuture, (byte) 0));
        } else {
            ug3.w.b(j, zd1Var);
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

    @Override // n23
    public final void d(k23 k23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            h86 h86Var = (h86) k23Var.get(nu7.b);
            if (h86Var != null) {
                h86Var.cancel(cancellationException);
            }
            mi3 mi3Var = xv3.a;
            kh3.c.d(k23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof rc4) && ((rc4) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // n23
    public final String toString() {
        return this.c.toString();
    }
}
