// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ f0b(m2b m2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                qh7.s1(m2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                qh7.s1(m2bVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
