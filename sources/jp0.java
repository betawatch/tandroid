// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp0 b;

    public /* synthetic */ jp0(tp0 tp0Var, byte b) {
        this.a = b;
        this.b = tp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        tp0 tp0Var = this.b;
        switch (b) {
            case 0:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                tp0Var.F0(countDownLatch, null);
                tp0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                dv7.f(tp0Var.T).d(new jp0(tp0Var, (byte) 4));
                break;
            case 2:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                break;
            case 3:
                tp0Var.h0 = false;
                tp0Var.J0(true);
                break;
            default:
                bm.f3(new jp0(tp0Var, b2));
                break;
        }
    }
}
