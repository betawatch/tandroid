// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;

    public /* synthetic */ ip0(sp0 sp0Var, byte b) {
        this.a = b;
        this.b = sp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                sp0Var.G0(countDownLatch, null);
                sp0Var.H0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                xw7.f(sp0Var.T).d(new ip0(sp0Var, (byte) 4));
                break;
            case 2:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                break;
            case 3:
                sp0Var.h0 = false;
                sp0Var.K0(true);
                break;
            default:
                bm.g3(new ip0(sp0Var, b2));
                break;
        }
    }
}
