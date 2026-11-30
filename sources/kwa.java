// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ kwa(sya syaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                ef7.s1(syaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ef7.s1(syaVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
