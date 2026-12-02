// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ pxa(xza xzaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(xzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                fg7.s1(xzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
