// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ tya(wza wzaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ce7.s1(wzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
