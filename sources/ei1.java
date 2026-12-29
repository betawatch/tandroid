// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi1 b;

    public /* synthetic */ ei1(hi1 hi1Var, byte b) {
        this.a = b;
        this.b = hi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi1 hi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hi1Var.a(countDownLatch, null);
                hi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                nm.h3(new ei1(hi1Var, (byte) 3));
                break;
            case 1:
                hi1Var.K = false;
                hi1Var.d(true);
                break;
            case 2:
                hi1Var.K = false;
                hi1Var.d(true);
                break;
            default:
                hi1Var.K = false;
                hi1Var.d(true);
                break;
        }
    }
}
