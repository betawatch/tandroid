// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public final gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(a0cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
                if (mz5Var != null) {
                    mz5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new fr3(scheduledFuture) : zc3.w.a(j, a0cVar, jz2Var);
    }

    @Override // vf3
    public final void b(long j, wb1 wb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            syd sydVar = new syd(this, wb1Var, (byte) 8);
            jz2 jz2Var = wb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(sydVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
                if (mz5Var != null) {
                    mz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            wb1Var.v(new rb1(scheduledFuture, (byte) 0));
        } else {
            zc3.w.b(j, wb1Var);
        }
    }

    @Override // mz2
    public final void c(jz2 jz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            mz5 mz5Var = (mz5) jz2Var.get(tj5.c);
            if (mz5Var != null) {
                mz5Var.cancel(cancellationException);
            }
            pe3 pe3Var = dr3.a;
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
