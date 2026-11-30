// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a64 extends z54 implements he3 {
    public final Executor c;

    public a64(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // he3
    public final rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(kwbVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
                if (ix5Var != null) {
                    ix5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new qp3(scheduledFuture) : mb3.w.a(j, kwbVar, xx2Var);
    }

    @Override // he3
    public final void b(long j, xa1 xa1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            avd avdVar = new avd(this, xa1Var, (byte) 8);
            xx2 xx2Var = xa1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(avdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
                if (ix5Var != null) {
                    ix5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            xa1Var.v(new sa1(scheduledFuture, (byte) 0));
        } else {
            mb3.w.b(j, xa1Var);
        }
    }

    @Override // ay2
    public final void c(xx2 xx2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            ix5 ix5Var = (ix5) xx2Var.get(sh5.c);
            if (ix5Var != null) {
                ix5Var.cancel(cancellationException);
            }
            cd3 cd3Var = op3.a;
            cc3.c.c(xx2Var, runnable);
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
        return (obj instanceof a64) && ((a64) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // ay2
    public final String toString() {
        return this.c.toString();
    }
}
