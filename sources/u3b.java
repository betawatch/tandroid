// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class u3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ u3b(x4b x4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = x4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        x4b x4bVar = this.b;
        switch (b) {
            case 0:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 1:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 2:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            case 3:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
