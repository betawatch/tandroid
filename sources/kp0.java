// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up0 b;

    public /* synthetic */ kp0(up0 up0Var, byte b) {
        this.a = b;
        this.b = up0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        up0 up0Var = this.b;
        switch (b) {
            case 0:
                up0Var.h0 = false;
                up0Var.K0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                up0Var.G0(countDownLatch, null);
                up0Var.H0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ov7.f(up0Var.T).d(new kp0(up0Var, (byte) 4));
                break;
            case 2:
                up0Var.h0 = false;
                up0Var.K0(true);
                break;
            case 3:
                up0Var.h0 = false;
                up0Var.K0(true);
                break;
            default:
                bm.f3(new kp0(up0Var, b2));
                break;
        }
    }
}
