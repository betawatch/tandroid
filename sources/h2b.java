// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ h2b(t4b t4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                mj7.s1(t4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                mj7.s1(t4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
