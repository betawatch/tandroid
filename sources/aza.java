// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ aza(e0b e0bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e0bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e0b e0bVar = this.b;
        switch (b) {
            case 0:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
