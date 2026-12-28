// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi1 b;

    public /* synthetic */ di1(gi1 gi1Var, byte b) {
        this.a = b;
        this.b = gi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gi1 gi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                gi1Var.a(countDownLatch, null);
                gi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                nm.h3(new di1(gi1Var, (byte) 3));
                break;
            case 1:
                gi1Var.K = false;
                gi1Var.d(true);
                break;
            case 2:
                gi1Var.K = false;
                gi1Var.d(true);
                break;
            default:
                gi1Var.K = false;
                gi1Var.d(true);
                break;
        }
    }
}
