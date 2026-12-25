// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class of4 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf4 b;

    public /* synthetic */ of4(qf4 qf4Var, byte b) {
        this.a = b;
        this.b = qf4Var;
    }

    @Override // nzc
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 18;
        qf4 qf4Var = this.b;
        switch (b) {
            case 0:
                qf4Var.O = false;
                break;
            case 1:
                if (qf4Var.L) {
                    qf4Var.O = true;
                }
                if (!qf4Var.s.isEmpty() || qf4Var.J != null) {
                    qf4Var.I = true;
                    ScheduledFuture scheduledFuture = qf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    qf4Var.M = null;
                    qf4Var.M = qf4Var.w.schedule(new b24(qf4Var, b2), qf4.S, timeUnit);
                    break;
                } else {
                    oi3 oi3Var = qf4Var.e;
                    oi3Var.getClass();
                    oi3Var.b();
                    pe3.c();
                    ScheduledFuture scheduledFuture2 = qf4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    qf4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    qf4Var.w();
                    break;
                } catch (RuntimeException e) {
                    qf4Var.P = e;
                    b2e.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = qf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                pe3.c();
                if (qf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = qf4Var.s;
                    n05 n05Var = qf4Var.K;
                    n05Var.getClass();
                    concurrentLinkedQueue.add(n05Var);
                }
                if (!qf4Var.O) {
                    if (qf4Var.I) {
                        ScheduledFuture scheduledFuture3 = qf4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        qf4Var.M = null;
                        qf4Var.M = qf4Var.w.schedule(new b24(qf4Var, b2), qf4.S, timeUnit);
                    }
                    qf4Var.H++;
                    qf4Var.v();
                    break;
                } else {
                    qf4Var.n.updateTexImage();
                    qf4Var.s.poll();
                    if (qf4Var.N != null && qf4Var.s.isEmpty()) {
                        qf4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                qf4Var.J = null;
                if (!qf4Var.I || !qf4Var.s.isEmpty()) {
                    qf4Var.v();
                    break;
                } else {
                    qf4Var.I = false;
                    oi3 oi3Var2 = qf4Var.e;
                    oi3Var2.getClass();
                    oi3Var2.b();
                    pe3.c();
                    ScheduledFuture scheduledFuture4 = qf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    qf4Var.M = null;
                    break;
                }
                break;
            default:
                if (qf4Var.H != qf4Var.s.size()) {
                    int size = qf4Var.s.size();
                    long j = qf4.S;
                    int i = qf4Var.H;
                    Locale locale = Locale.US;
                    b2e.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    qf4Var.I = false;
                    qf4Var.J = null;
                    qf4Var.O = true;
                    qf4Var.w();
                    qf4Var.s.clear();
                    qf4Var.s();
                    break;
                }
                break;
        }
    }
}
