// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jc4 extends ic4 implements ak3 {
    public final Executor c;

    public jc4(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // ak3
    public final tv3 a(long j, evd evdVar, b23 b23Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(evdVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                x76 x76Var = (x76) b23Var.get(vt7.b);
                if (x76Var != null) {
                    x76Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new sv3(scheduledFuture) : lg3.w.a(j, evdVar, b23Var);
    }

    @Override // ak3
    public final void b(long j, sd1 sd1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            dwf dwfVar = new dwf(this, sd1Var, (byte) 8);
            b23 b23Var = sd1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(dwfVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                x76 x76Var = (x76) b23Var.get(vt7.b);
                if (x76Var != null) {
                    x76Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            sd1Var.v(new nd1(scheduledFuture, (byte) 0));
        } else {
            lg3.w.b(j, sd1Var);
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

    @Override // e23
    public final void d(b23 b23Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            x76 x76Var = (x76) b23Var.get(vt7.b);
            if (x76Var != null) {
                x76Var.cancel(cancellationException);
            }
            ci3 ci3Var = qv3.a;
            bh3.c.d(b23Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jc4) && ((jc4) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // e23
    public final String toString() {
        return this.c.toString();
    }
}
