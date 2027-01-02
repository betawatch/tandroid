// default package

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d54 extends c54 implements me3 {
    public final Executor c;

    public d54(Executor executor) {
        this.c = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // me3
    public final vp3 a(long j, vze vzeVar, uw2 uw2Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(vzeVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
                if (vw5Var != null) {
                    vw5Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new up3(scheduledFuture) : wa3.w.a(j, vzeVar, uw2Var);
    }

    @Override // me3
    public final void b(long j, rb1 rb1Var) {
        Executor executor = this.c;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            azg azgVar = new azg(this, rb1Var, (byte) 8);
            uw2 uw2Var = rb1Var.e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(azgVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
                if (vw5Var != null) {
                    vw5Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            rb1Var.v(new mb1(scheduledFuture, (byte) 0));
        } else {
            wa3.w.b(j, rb1Var);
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

    @Override // xw2
    public final void d(uw2 uw2Var, Runnable runnable) {
        try {
            this.c.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            vw5 vw5Var = (vw5) uw2Var.get(qh7.c);
            if (vw5Var != null) {
                vw5Var.cancel(cancellationException);
            }
            oc3 oc3Var = sp3.a;
            nb3.c.d(uw2Var, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d54) && ((d54) obj).c == this.c;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c);
    }

    @Override // xw2
    public final String toString() {
        return this.c.toString();
    }
}
