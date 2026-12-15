// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ j2b(v4b v4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                oj7.s1(v4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                oj7.s1(v4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
