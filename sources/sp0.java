// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp0 b;

    public /* synthetic */ sp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                zp0Var.N0(countDownLatch, null);
                zp0Var.O0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                ws7.f(zp0Var.W).d(new sp0(zp0Var, (byte) 4));
                break;
            case 2:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                break;
            case 3:
                zp0Var.k0 = false;
                zp0Var.R0(true);
                break;
            default:
                pm.h3(new sp0(zp0Var, b2));
                break;
        }
    }
}
