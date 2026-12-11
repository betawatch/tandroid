// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ l4b(o5b o5bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = o5bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
