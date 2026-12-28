// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb4 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb4 b;

    public /* synthetic */ tb4(vb4 vb4Var, byte b) {
        this.a = b;
        this.b = vb4Var;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 18;
        vb4 vb4Var = this.b;
        switch (b) {
            case 0:
                vb4Var.O = false;
                break;
            case 1:
                if (vb4Var.L) {
                    vb4Var.O = true;
                }
                if (!vb4Var.s.isEmpty() || vb4Var.J != null) {
                    vb4Var.I = true;
                    ScheduledFuture scheduledFuture = vb4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    vb4Var.M = null;
                    vb4Var.M = vb4Var.w.schedule(new wy3(vb4Var, b2), vb4.S, timeUnit);
                    break;
                } else {
                    mf3 mf3Var = vb4Var.e;
                    mf3Var.getClass();
                    mf3Var.b();
                    mb3.c();
                    ScheduledFuture scheduledFuture2 = vb4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    vb4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    vb4Var.w();
                    break;
                } catch (RuntimeException e) {
                    vb4Var.P = e;
                    cdg.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = vb4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                mb3.c();
                if (vb4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = vb4Var.s;
                    jw4 jw4Var = vb4Var.K;
                    jw4Var.getClass();
                    concurrentLinkedQueue.add(jw4Var);
                }
                if (!vb4Var.O) {
                    if (vb4Var.I) {
                        ScheduledFuture scheduledFuture3 = vb4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        vb4Var.M = null;
                        vb4Var.M = vb4Var.w.schedule(new wy3(vb4Var, b2), vb4.S, timeUnit);
                    }
                    vb4Var.H++;
                    vb4Var.v();
                    break;
                } else {
                    vb4Var.n.updateTexImage();
                    vb4Var.s.poll();
                    if (vb4Var.N != null && vb4Var.s.isEmpty()) {
                        vb4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                vb4Var.J = null;
                if (!vb4Var.I || !vb4Var.s.isEmpty()) {
                    vb4Var.v();
                    break;
                } else {
                    vb4Var.I = false;
                    mf3 mf3Var2 = vb4Var.e;
                    mf3Var2.getClass();
                    mf3Var2.b();
                    mb3.c();
                    ScheduledFuture scheduledFuture4 = vb4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    vb4Var.M = null;
                    break;
                }
                break;
            default:
                if (vb4Var.H != vb4Var.s.size()) {
                    int size = vb4Var.s.size();
                    long j = vb4.S;
                    int i = vb4Var.H;
                    Locale locale = Locale.US;
                    cdg.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    vb4Var.I = false;
                    vb4Var.J = null;
                    vb4Var.O = true;
                    vb4Var.w();
                    vb4Var.s.clear();
                    vb4Var.s();
                    break;
                }
                break;
        }
    }
}
