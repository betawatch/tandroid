// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj1 b;

    public /* synthetic */ oj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                rj1Var.a(countDownLatch, null);
                rj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                an.h3(new oj1(rj1Var, (byte) 3));
                break;
            case 1:
                rj1Var.K = false;
                rj1Var.d(true);
                break;
            case 2:
                rj1Var.K = false;
                rj1Var.d(true);
                break;
            default:
                rj1Var.K = false;
                rj1Var.d(true);
                break;
        }
    }
}
