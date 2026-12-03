// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh1 b;

    public /* synthetic */ rh1(uh1 uh1Var, byte b) {
        this.a = b;
        this.b = uh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uh1 uh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                uh1Var.a(countDownLatch, null);
                uh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ol.d3(new rh1(uh1Var, (byte) 3));
                break;
            case 1:
                uh1Var.H = false;
                uh1Var.d(true);
                break;
            case 2:
                uh1Var.H = false;
                uh1Var.d(true);
                break;
            default:
                uh1Var.H = false;
                uh1Var.d(true);
                break;
        }
    }
}
