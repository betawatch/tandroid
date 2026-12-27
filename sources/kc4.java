// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kc4 extends jc4 implements bk3 {
    public final Executor c;

    public kc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // bk3
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(rwdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z76 z76Var = (z76) c23Var.get(ju7.b);
                if (z76Var != null) {
                    z76Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new tv3(scheduledFuture) : mg3.w.a(j, rwdVar, c23Var);
    }

    @Override // bk3
    public final void b(long j, td1 td1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            sxf sxfVar = new sxf(this, td1Var, (byte) 8);
            c23 c23Var = td1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(sxfVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z76 z76Var = (z76) c23Var.get(ju7.b);
                if (z76Var != null) {
                    z76Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            td1Var.v(new od1(scheduledFuture, (byte) 0));
        } else {
            mg3.w.b(j, td1Var);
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

    @Override // f23
    public final void d(c23 c23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            z76 z76Var = (z76) c23Var.get(ju7.b);
            if (z76Var != null) {
                z76Var.cancel(cancellationException);
            }
            di3 di3Var = rv3.a;
            ch3.c.d(c23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kc4) && ((kc4) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // f23
    public final String toString() {
        return this.c.toString();
    }
}
