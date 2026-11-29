// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th1 b;

    public /* synthetic */ qh1(th1 th1Var, byte b) {
        this.a = b;
        this.b = th1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        th1 th1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                th1Var.a(countDownLatch, null);
                th1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                hm.c3(new qh1(th1Var, (byte) 3));
                break;
            case 1:
                th1Var.H = false;
                th1Var.d(true);
                break;
            case 2:
                th1Var.H = false;
                th1Var.d(true);
                break;
            default:
                th1Var.H = false;
                th1Var.d(true);
                break;
        }
    }
}
