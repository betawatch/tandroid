// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class qf4 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf4 b;

    public /* synthetic */ qf4(sf4 sf4Var, byte b) {
        this.a = b;
        this.b = sf4Var;
    }

    @Override // z0d
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 17;
        sf4 sf4Var = this.b;
        switch (b) {
            case 0:
                sf4Var.O = false;
                break;
            case 1:
                if (sf4Var.L) {
                    sf4Var.O = true;
                }
                if (!sf4Var.s.isEmpty() || sf4Var.J != null) {
                    sf4Var.I = true;
                    ScheduledFuture scheduledFuture = sf4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    sf4Var.M = null;
                    sf4Var.M = sf4Var.w.schedule(new j24(sf4Var, b2), sf4.S, timeUnit);
                    break;
                } else {
                    qi3 qi3Var = sf4Var.e;
                    qi3Var.getClass();
                    qi3Var.b();
                    re3.c();
                    ScheduledFuture scheduledFuture2 = sf4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    sf4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    sf4Var.w();
                    break;
                } catch (RuntimeException e) {
                    sf4Var.P = e;
                    j3e.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = sf4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                re3.c();
                if (sf4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = sf4Var.s;
                    p05 p05Var = sf4Var.K;
                    p05Var.getClass();
                    concurrentLinkedQueue.add(p05Var);
                }
                if (!sf4Var.O) {
                    if (sf4Var.I) {
                        ScheduledFuture scheduledFuture3 = sf4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        sf4Var.M = null;
                        sf4Var.M = sf4Var.w.schedule(new j24(sf4Var, b2), sf4.S, timeUnit);
                    }
                    sf4Var.H++;
                    sf4Var.v();
                    break;
                } else {
                    sf4Var.n.updateTexImage();
                    sf4Var.s.poll();
                    if (sf4Var.N != null && sf4Var.s.isEmpty()) {
                        sf4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                sf4Var.J = null;
                if (!sf4Var.I || !sf4Var.s.isEmpty()) {
                    sf4Var.v();
                    break;
                } else {
                    sf4Var.I = false;
                    qi3 qi3Var2 = sf4Var.e;
                    qi3Var2.getClass();
                    qi3Var2.b();
                    re3.c();
                    ScheduledFuture scheduledFuture4 = sf4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    sf4Var.M = null;
                    break;
                }
                break;
            default:
                if (sf4Var.H != sf4Var.s.size()) {
                    int size = sf4Var.s.size();
                    long j = sf4.S;
                    int i = sf4Var.H;
                    Locale locale = Locale.US;
                    j3e.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    sf4Var.I = false;
                    sf4Var.J = null;
                    sf4Var.O = true;
                    sf4Var.w();
                    sf4Var.s.clear();
                    sf4Var.s();
                    break;
                }
                break;
        }
    }
}
