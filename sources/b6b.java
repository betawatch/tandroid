// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ b6b(e7b e7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
