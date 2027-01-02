// default package

import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class b84 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d84 b;

    public /* synthetic */ b84(d84 d84Var, byte b) {
        this.a = b;
        this.b = d84Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte b2 = 15;
        d84 d84Var = this.b;
        switch (b) {
            case 0:
                d84Var.O = false;
                break;
            case 1:
                if (d84Var.L) {
                    d84Var.O = true;
                }
                if (!d84Var.s.isEmpty() || d84Var.J != null) {
                    d84Var.I = true;
                    ScheduledFuture scheduledFuture = d84Var.M;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    d84Var.M = null;
                    d84Var.M = d84Var.w.schedule(new mw3(d84Var, b2), d84.S, timeUnit);
                    break;
                } else {
                    sc3 sc3Var = d84Var.e;
                    sc3Var.getClass();
                    sc3Var.b();
                    t83.c();
                    ScheduledFuture scheduledFuture2 = d84Var.M;
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.cancel(false);
                    }
                    d84Var.M = null;
                    break;
                }
                break;
            case 2:
                try {
                    d84Var.x();
                    break;
                } catch (RuntimeException e) {
                    d84Var.P = e;
                    dog.e("ExtTexMgr", "Failed to remove texture frames", e);
                    CountDownLatch countDownLatch = d84Var.N;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                        return;
                    }
                    return;
                }
            case 3:
                t83.c();
                if (d84Var.L) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = d84Var.s;
                    as4 as4Var = d84Var.K;
                    as4Var.getClass();
                    concurrentLinkedQueue.add(as4Var);
                }
                if (!d84Var.O) {
                    if (d84Var.I) {
                        ScheduledFuture scheduledFuture3 = d84Var.M;
                        if (scheduledFuture3 != null) {
                            scheduledFuture3.cancel(false);
                        }
                        d84Var.M = null;
                        d84Var.M = d84Var.w.schedule(new mw3(d84Var, b2), d84.S, timeUnit);
                    }
                    d84Var.H++;
                    d84Var.w();
                    break;
                } else {
                    d84Var.n.updateTexImage();
                    d84Var.s.poll();
                    if (d84Var.N != null && d84Var.s.isEmpty()) {
                        d84Var.N.countDown();
                        break;
                    }
                }
                break;
            case 4:
                d84Var.J = null;
                if (!d84Var.I || !d84Var.s.isEmpty()) {
                    d84Var.w();
                    break;
                } else {
                    d84Var.I = false;
                    sc3 sc3Var2 = d84Var.e;
                    sc3Var2.getClass();
                    sc3Var2.b();
                    t83.c();
                    ScheduledFuture scheduledFuture4 = d84Var.M;
                    if (scheduledFuture4 != null) {
                        scheduledFuture4.cancel(false);
                    }
                    d84Var.M = null;
                    break;
                }
                break;
            default:
                if (d84Var.H != d84Var.s.size()) {
                    int size = d84Var.s.size();
                    long j = d84.S;
                    int i = d84Var.H;
                    Locale locale = Locale.US;
                    dog.g("ExtTexMgr", "Forcing EOS after missing " + size + " frames for " + j + " ms, with available frame count: " + i);
                    d84Var.I = false;
                    d84Var.J = null;
                    d84Var.O = true;
                    d84Var.x();
                    d84Var.s.clear();
                    d84Var.t();
                    break;
                }
                break;
        }
    }
}
