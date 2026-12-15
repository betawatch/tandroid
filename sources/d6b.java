// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ d6b(g7b g7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = g7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
