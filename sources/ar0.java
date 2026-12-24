// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kr0 b;

    public /* synthetic */ ar0(kr0 kr0Var, byte b) {
        this.a = b;
        this.b = kr0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kr0 kr0Var = this.b;
        switch (b) {
            case 0:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                kr0Var.N0(countDownLatch, null);
                kr0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                j38.f(kr0Var.W).d(new ar0(kr0Var, (byte) 4));
                break;
            case 2:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                break;
            case 3:
                kr0Var.k0 = false;
                kr0Var.R0(true);
                break;
            default:
                cn.g3(new ar0(kr0Var, b2));
                break;
        }
    }
}
