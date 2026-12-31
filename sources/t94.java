// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class t94 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v94 b;

    public /* synthetic */ t94(v94 v94Var, byte b) {
        this.a = b;
        this.b = v94Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 15;
        v94 v94Var = this.b;
        switch (b) {
            case 0:
                v94Var.O = false;
                break;
            case 1:
                if (v94Var.L) {
                    v94Var.O = true;
                }
                if (!v94Var.s.isEmpty() || v94Var.J != null) {
                    v94Var.I = true;
                    ScheduledFuture scheduledFuture = v94Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    v94Var.M = null;
                    v94Var.M = v94Var.w.schedule(new xx3(v94Var, b2), v94.S, timeUnit);
                    break;
                } else {
                    wd3 wd3Var = v94Var.e;
                    wd3Var.getClass();
                    wd3Var.b();
                    y93.c();
                    ScheduledFuture scheduledFuture2 = v94Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    v94Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    v94Var.w();
                    break;
                } catch (RuntimeException e) {
                    v94Var.P = e;
                    log.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = v94Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                y93.c();
                if (v94Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = v94Var.s;
                    ut4 ut4Var = v94Var.K;
                    ut4Var.getClass();
                    concurrentLinkedQueue.add(ut4Var);
                }
                if (!v94Var.O) {
                    if (v94Var.I) {
                        ScheduledFuture scheduledFuture3 = v94Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        v94Var.M = null;
                        v94Var.M = v94Var.w.schedule(new xx3(v94Var, b2), v94.S, timeUnit);
                    }
                    v94Var.H++;
                    v94Var.v();
                    break;
                } else {
                    v94Var.n.updateTexImage();
                    v94Var.s.poll();
                    if (v94Var.N != null && v94Var.s.isEmpty()) {
                        v94Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                v94Var.J = null;
                if (!v94Var.I || !v94Var.s.isEmpty()) {
                    v94Var.v();
                    break;
                } else {
                    v94Var.I = false;
                    wd3 wd3Var2 = v94Var.e;
                    wd3Var2.getClass();
                    wd3Var2.b();
                    y93.c();
                    ScheduledFuture scheduledFuture4 = v94Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    v94Var.M = null;
                    break;
                }
                break;
            default:
                if (v94Var.H != v94Var.s.size()) {
                    int size = v94Var.s.size();
                    long j = v94.S;
                    int i = v94Var.H;
                    Locale locale = Locale.US;
                    log.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    v94Var.I = false;
                    v94Var.J = null;
                    v94Var.O = true;
                    v94Var.w();
                    v94Var.s.clear();
                    v94Var.s();
                    break;
                }
                break;
        }
    }
}
