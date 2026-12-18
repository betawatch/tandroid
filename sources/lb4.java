// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lb4 extends kb4 implements fj3 {
    public final Executor c;

    public lb4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // fj3
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(ibcVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z66 z66Var = (z66) i13Var.get(bt7.b);
                if (z66Var != null) {
                    z66Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new su3(scheduledFuture) : qf3.w.a(j, ibcVar, i13Var);
    }

    @Override // fj3
    public final void b(long j, ad1 ad1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            vbe vbeVar = new vbe(this, ad1Var, (byte) 8);
            i13 i13Var = ad1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(vbeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                z66 z66Var = (z66) i13Var.get(bt7.b);
                if (z66Var != null) {
                    z66Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            ad1Var.v(new vc1(scheduledFuture, (byte) 0));
        } else {
            qf3.w.b(j, ad1Var);
        }
    }

    @Override // l13
    public final void c(i13 i13Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            z66 z66Var = (z66) i13Var.get(bt7.b);
            if (z66Var != null) {
                z66Var.cancel(cancellationException);
            }
            ih3 ih3Var = qu3.a;
            gg3.c.c(i13Var, runnable);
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
        return (obj instanceof lb4) && ((lb4) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // l13
    public final String toString() {
        return this.c.toString();
    }
}
