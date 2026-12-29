// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ub4 implements lef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb4 b;

    public /* synthetic */ ub4(wb4 wb4Var, byte b) {
        this.a = b;
        this.b = wb4Var;
    }

    @Override // lef
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 18;
        wb4 wb4Var = this.b;
        switch (b) {
            case 0:
                wb4Var.O = false;
                break;
            case 1:
                if (wb4Var.L) {
                    wb4Var.O = true;
                }
                if (!wb4Var.s.isEmpty() || wb4Var.J != null) {
                    wb4Var.I = true;
                    ScheduledFuture scheduledFuture = wb4Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    wb4Var.M = null;
                    wb4Var.M = wb4Var.w.schedule(new xy3(wb4Var, b2), wb4.S, timeUnit);
                    break;
                } else {
                    nf3 nf3Var = wb4Var.e;
                    nf3Var.getClass();
                    nf3Var.b();
                    nb3.c();
                    ScheduledFuture scheduledFuture2 = wb4Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    wb4Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    wb4Var.w();
                    break;
                } catch (RuntimeException e) {
                    wb4Var.P = e;
                    tgg.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = wb4Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                nb3.c();
                if (wb4Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = wb4Var.s;
                    kw4 kw4Var = wb4Var.K;
                    kw4Var.getClass();
                    concurrentLinkedQueue.add(kw4Var);
                }
                if (!wb4Var.O) {
                    if (wb4Var.I) {
                        ScheduledFuture scheduledFuture3 = wb4Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        wb4Var.M = null;
                        wb4Var.M = wb4Var.w.schedule(new xy3(wb4Var, b2), wb4.S, timeUnit);
                    }
                    wb4Var.H++;
                    wb4Var.v();
                    break;
                } else {
                    wb4Var.n.updateTexImage();
                    wb4Var.s.poll();
                    if (wb4Var.N != null && wb4Var.s.isEmpty()) {
                        wb4Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                wb4Var.J = null;
                if (!wb4Var.I || !wb4Var.s.isEmpty()) {
                    wb4Var.v();
                    break;
                } else {
                    wb4Var.I = false;
                    nf3 nf3Var2 = wb4Var.e;
                    nf3Var2.getClass();
                    nf3Var2.b();
                    nb3.c();
                    ScheduledFuture scheduledFuture4 = wb4Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    wb4Var.M = null;
                    break;
                }
                break;
            default:
                if (wb4Var.H != wb4Var.s.size()) {
                    int size = wb4Var.s.size();
                    long j = wb4.S;
                    int i = wb4Var.H;
                    Locale locale = Locale.US;
                    tgg.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    wb4Var.I = false;
                    wb4Var.J = null;
                    wb4Var.O = true;
                    wb4Var.w();
                    wb4Var.s.clear();
                    wb4Var.s();
                    break;
                }
                break;
        }
    }
}
