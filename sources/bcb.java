// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ bcb(meb mebVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                pq7.v1(mebVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
            default:
                pq7.v1(mebVar.a).d4(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
