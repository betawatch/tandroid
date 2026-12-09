// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ p4b(s5b s5bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = s5bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        s5b s5bVar = this.b;
        switch (b) {
            case 0:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                xi7.s1(s5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
