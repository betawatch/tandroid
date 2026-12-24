// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ufb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ygb b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ ufb(ygb ygbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = ygbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
            default:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
