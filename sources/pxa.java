// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
