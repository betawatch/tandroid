// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e1b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ a0b(e1b e1bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e1bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
