// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class me4 implements oyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oe4 b;

    public /* synthetic */ me4(oe4 oe4Var, byte b) {
        this.a = b;
        this.b = oe4Var;
    }

    @Override // oyc
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 13;
        oe4 oe4Var = this.b;
        switch (b) {
            case 0:
                oe4Var.O = false;
                break;
            case 1:
                if (oe4Var.L) {
                    oe4Var.O = true;
                }
                if (!oe4Var.s.isEmpty() || oe4Var.J != null) {
                    oe4Var.I = true;
                    ScheduledFuture scheduledFuture = oe4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    oe4Var.M = null;
                    oe4Var.M = oe4Var.w.schedule(new b24(oe4Var, b2), oe4.S, timeUnit);
                    break;
                } else {
                    lh3 lh3Var = oe4Var.e;
                    lh3Var.getClass();
                    lh3Var.b();
                    nd3.c();
                    ScheduledFuture scheduledFuture2 = oe4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    oe4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    oe4Var.x();
                    break;
                } catch (RuntimeException e) {
                    oe4Var.P = e;
                    v0e.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = oe4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                nd3.c();
                if (oe4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = oe4Var.s;
                    kz4 kz4Var = oe4Var.K;
                    kz4Var.getClass();
                    concurrentLinkedQueue.add(kz4Var);
                }
                if (!oe4Var.O) {
                    if (oe4Var.I) {
                        ScheduledFuture scheduledFuture3 = oe4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        oe4Var.M = null;
                        oe4Var.M = oe4Var.w.schedule(new b24(oe4Var, b2), oe4.S, timeUnit);
                    }
                    oe4Var.H++;
                    oe4Var.w();
                    break;
                } else {
                    oe4Var.n.updateTexImage();
                    oe4Var.s.poll();
                    if (oe4Var.N != null && oe4Var.s.isEmpty()) {
                        oe4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                oe4Var.J = null;
                if (!oe4Var.I || !oe4Var.s.isEmpty()) {
                    oe4Var.w();
                    break;
                } else {
                    oe4Var.I = false;
                    lh3 lh3Var2 = oe4Var.e;
                    lh3Var2.getClass();
                    lh3Var2.b();
                    nd3.c();
                    ScheduledFuture scheduledFuture4 = oe4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    oe4Var.M = null;
                    break;
                }
                break;
            default:
                if (oe4Var.H != oe4Var.s.size()) {
                    int size = oe4Var.s.size();
                    long j = oe4.S;
                    int i = oe4Var.H;
                    Locale locale = Locale.US;
                    v0e.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    oe4Var.I = false;
                    oe4Var.J = null;
                    oe4Var.O = true;
                    oe4Var.x();
                    oe4Var.s.clear();
                    oe4Var.s();
                    break;
                }
                break;
        }
    }
}
