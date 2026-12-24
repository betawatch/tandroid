// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj1 b;

    public /* synthetic */ uj1(xj1 xj1Var, byte b) {
        this.a = b;
        this.b = xj1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xj1 xj1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                xj1Var.a(countDownLatch, null);
                xj1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                cn.g3(new uj1(xj1Var, (byte) 3));
                break;
            case 1:
                xj1Var.K = false;
                xj1Var.d(true);
                break;
            case 2:
                xj1Var.K = false;
                xj1Var.d(true);
                break;
            default:
                xj1Var.K = false;
                xj1Var.d(true);
                break;
        }
    }
}
