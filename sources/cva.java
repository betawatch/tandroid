// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ cva(kxa kxaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                ce7.s1(kxaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ce7.s1(kxaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
