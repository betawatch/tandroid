// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i2b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ e1b(i2b i2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = i2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        i2b i2bVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                fg7.s1(i2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
