// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf4 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf4 b;

    public /* synthetic */ jf4(lf4 lf4Var, byte b) {
        this.a = b;
        this.b = lf4Var;
    }

    @Override // eke
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 16;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.O = false;
                break;
            case 1:
                if (lf4Var.L) {
                    lf4Var.O = true;
                }
                if (!lf4Var.s.isEmpty() || lf4Var.J != null) {
                    lf4Var.I = true;
                    ScheduledFuture scheduledFuture = lf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    lf4Var.M = null;
                    lf4Var.M = lf4Var.w.schedule(new g24(lf4Var, b2), lf4.S, timeUnit);
                    break;
                } else {
                    hi3 hi3Var = lf4Var.e;
                    hi3Var.getClass();
                    hi3Var.b();
                    je3.c();
                    ScheduledFuture scheduledFuture2 = lf4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    lf4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    lf4Var.w();
                    break;
                } catch (RuntimeException e) {
                    lf4Var.P = e;
                    rmf.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = lf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                je3.c();
                if (lf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = lf4Var.s;
                    j05 j05Var = lf4Var.K;
                    j05Var.getClass();
                    concurrentLinkedQueue.add(j05Var);
                }
                if (!lf4Var.O) {
                    if (lf4Var.I) {
                        ScheduledFuture scheduledFuture3 = lf4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        lf4Var.M = null;
                        lf4Var.M = lf4Var.w.schedule(new g24(lf4Var, b2), lf4.S, timeUnit);
                    }
                    lf4Var.H++;
                    lf4Var.v();
                    break;
                } else {
                    lf4Var.n.updateTexImage();
                    lf4Var.s.poll();
                    if (lf4Var.N != null && lf4Var.s.isEmpty()) {
                        lf4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                lf4Var.J = null;
                if (!lf4Var.I || !lf4Var.s.isEmpty()) {
                    lf4Var.v();
                    break;
                } else {
                    lf4Var.I = false;
                    hi3 hi3Var2 = lf4Var.e;
                    hi3Var2.getClass();
                    hi3Var2.b();
                    je3.c();
                    ScheduledFuture scheduledFuture4 = lf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    lf4Var.M = null;
                    break;
                }
                break;
            default:
                if (lf4Var.H != lf4Var.s.size()) {
                    int size = lf4Var.s.size();
                    long j = lf4.S;
                    int i = lf4Var.H;
                    Locale locale = Locale.US;
                    rmf.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    lf4Var.I = false;
                    lf4Var.J = null;
                    lf4Var.O = true;
                    lf4Var.w();
                    lf4Var.s.clear();
                    lf4Var.s();
                    break;
                }
                break;
        }
    }
}
