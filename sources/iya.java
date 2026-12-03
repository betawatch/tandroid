// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ iya(q0b q0bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                zg7.s1(q0bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
            default:
                zg7.s1(q0bVar.a).X3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
