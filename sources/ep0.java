// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op0 b;

    public /* synthetic */ ep0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        op0 op0Var = this.b;
        switch (b) {
            case 0:
                op0Var.h0 = false;
                op0Var.J0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                op0Var.F0(countDownLatch, null);
                op0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                yt7.f(op0Var.T).d(new ep0(op0Var, (byte) 4));
                break;
            case 2:
                op0Var.h0 = false;
                op0Var.J0(true);
                break;
            case 3:
                op0Var.h0 = false;
                op0Var.J0(true);
                break;
            default:
                ul.e3(new ep0(op0Var, b2));
                break;
        }
    }
}
