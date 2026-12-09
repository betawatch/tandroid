// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ b1b(h3b h3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                xi7.s1(h3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                xi7.s1(h3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
