// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ a6b(d7b d7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = d7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
