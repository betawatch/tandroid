// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o4b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ l3b(o4b o4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = o4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
