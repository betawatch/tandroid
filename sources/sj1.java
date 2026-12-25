// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj1 b;

    public /* synthetic */ sj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vj1Var.a(countDownLatch, null);
                vj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cn.g3(new sj1(vj1Var, (byte) 3));
                break;
            case 1:
                vj1Var.K = false;
                vj1Var.d(true);
                break;
            case 2:
                vj1Var.K = false;
                vj1Var.d(true);
                break;
            default:
                vj1Var.K = false;
                vj1Var.d(true);
                break;
        }
    }
}
