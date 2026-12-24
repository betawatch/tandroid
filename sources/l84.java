// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class l84 extends k84 implements og3 {
    public final Executor c;

    public l84(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // og3
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(p5cVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                f26 f26Var = (f26) a03Var.get(nm5.c);
                if (f26Var != null) {
                    f26Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new gs3(scheduledFuture) : qd3.w.a(j, p5cVar, a03Var);
    }

    @Override // og3
    public final void b(long j, gc1 gc1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            y4e y4eVar = new y4e(this, gc1Var, (byte) 8);
            a03 a03Var = gc1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(y4eVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                f26 f26Var = (f26) a03Var.get(nm5.c);
                if (f26Var != null) {
                    f26Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            gc1Var.v(new bc1(scheduledFuture, (byte) 0));
        } else {
            qd3.w.b(j, gc1Var);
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

    @Override // d03
    public final void d(a03 a03Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            f26 f26Var = (f26) a03Var.get(nm5.c);
            if (f26Var != null) {
                f26Var.cancel(cancellationException);
            }
            if3 if3Var = es3.a;
            he3.c.d(a03Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l84) && ((l84) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // d03
    public final String toString() {
        return this.c.toString();
    }
}
