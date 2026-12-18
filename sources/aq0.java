// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq0 b;

    public /* synthetic */ aq0(kq0 kq0Var, byte b) {
        this.a = b;
        this.b = kq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kq0 kq0Var = this.b;
        switch (b) {
            case 0:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                kq0Var.N0(countDownLatch, null);
                kq0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                v18.f(kq0Var.W).d(new aq0(kq0Var, (byte) 4));
                break;
            case 2:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                break;
            case 3:
                kq0Var.k0 = false;
                kq0Var.R0(true);
                break;
            default:
                cm.f3(new aq0(kq0Var, b2));
                break;
        }
    }
}
