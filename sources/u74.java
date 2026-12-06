// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u74 extends t74 implements bg3 {
    public final Executor c;

    public u74(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // bg3
    public final lr3 a(long j, h0c h0cVar, oz2 oz2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(h0cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
                if (rz5Var != null) {
                    rz5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new kr3(scheduledFuture) : fd3.w.a(j, h0cVar, oz2Var);
    }

    @Override // bg3
    public final void b(long j, bc1 bc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            xyd xydVar = new xyd(this, bc1Var, (byte) 8);
            oz2 oz2Var = bc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(xydVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
                if (rz5Var != null) {
                    rz5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            bc1Var.v(new wb1(scheduledFuture, (byte) 0));
        } else {
            fd3.w.b(j, bc1Var);
        }
    }

    @Override // rz2
    public final void c(oz2 oz2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            rz5 rz5Var = (rz5) oz2Var.get(zj5.c);
            if (rz5Var != null) {
                rz5Var.cancel(cancellationException);
            }
            ve3 ve3Var = ir3.a;
            vd3.c.c(oz2Var, runnable);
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
        return (obj instanceof u74) && ((u74) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // rz2
    public final String toString() {
        return this.c.toString();
    }
}
