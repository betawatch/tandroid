// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ f1b(j2b j2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = j2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        j2b j2bVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
            default:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
