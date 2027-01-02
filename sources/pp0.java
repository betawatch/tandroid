// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp0 b;

    public /* synthetic */ pp0(wp0 wp0Var, byte b) {
        this.a = b;
        this.b = wp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        wp0 wp0Var = this.b;
        switch (b) {
            case 0:
                wp0Var.k0 = false;
                wp0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                wp0Var.N0(countDownLatch, null);
                wp0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                jq7.f(wp0Var.W).d(new pp0(wp0Var, (byte) 4));
                break;
            case 2:
                wp0Var.k0 = false;
                wp0Var.R0(true);
                break;
            case 3:
                wp0Var.k0 = false;
                wp0Var.R0(true);
                break;
            default:
                pm.h3(new pp0(wp0Var, b2));
                break;
        }
    }
}
