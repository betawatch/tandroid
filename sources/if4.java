// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class if4 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf4 b;

    public /* synthetic */ if4(kf4 kf4Var, byte b) {
        this.a = b;
        this.b = kf4Var;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 16;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.O = false;
                break;
            case 1:
                if (kf4Var.L) {
                    kf4Var.O = true;
                }
                if (!kf4Var.s.isEmpty() || kf4Var.J != null) {
                    kf4Var.I = true;
                    ScheduledFuture scheduledFuture = kf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    kf4Var.M = null;
                    kf4Var.M = kf4Var.w.schedule(new f24(kf4Var, b2), kf4.S, timeUnit);
                    break;
                } else {
                    gi3 gi3Var = kf4Var.e;
                    gi3Var.getClass();
                    gi3Var.b();
                    ie3.c();
                    ScheduledFuture scheduledFuture2 = kf4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    kf4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    kf4Var.w();
                    break;
                } catch (RuntimeException e) {
                    kf4Var.P = e;
                    flf.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = kf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                ie3.c();
                if (kf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = kf4Var.s;
                    i05 i05Var = kf4Var.K;
                    i05Var.getClass();
                    concurrentLinkedQueue.add(i05Var);
                }
                if (!kf4Var.O) {
                    if (kf4Var.I) {
                        ScheduledFuture scheduledFuture3 = kf4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        kf4Var.M = null;
                        kf4Var.M = kf4Var.w.schedule(new f24(kf4Var, b2), kf4.S, timeUnit);
                    }
                    kf4Var.H++;
                    kf4Var.v();
                    break;
                } else {
                    kf4Var.n.updateTexImage();
                    kf4Var.s.poll();
                    if (kf4Var.N != null && kf4Var.s.isEmpty()) {
                        kf4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                kf4Var.J = null;
                if (!kf4Var.I || !kf4Var.s.isEmpty()) {
                    kf4Var.v();
                    break;
                } else {
                    kf4Var.I = false;
                    gi3 gi3Var2 = kf4Var.e;
                    gi3Var2.getClass();
                    gi3Var2.b();
                    ie3.c();
                    ScheduledFuture scheduledFuture4 = kf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    kf4Var.M = null;
                    break;
                }
                break;
            default:
                if (kf4Var.H != kf4Var.s.size()) {
                    int size = kf4Var.s.size();
                    long j = kf4.S;
                    int i = kf4Var.H;
                    Locale locale = Locale.US;
                    flf.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    kf4Var.I = false;
                    kf4Var.J = null;
                    kf4Var.O = true;
                    kf4Var.w();
                    kf4Var.s.clear();
                    kf4Var.s();
                    break;
                }
                break;
        }
    }
}
