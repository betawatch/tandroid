// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj1 b;

    public /* synthetic */ nj1(qj1 qj1Var, byte b) {
        this.a = b;
        this.b = qj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qj1 qj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                qj1Var.a(countDownLatch, null);
                qj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                an.h3(new nj1(qj1Var, (byte) 3));
                break;
            case 1:
                qj1Var.K = false;
                qj1Var.d(true);
                break;
            case 2:
                qj1Var.K = false;
                qj1Var.d(true);
                break;
            default:
                qj1Var.K = false;
                qj1Var.d(true);
                break;
        }
    }
}
