// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ TLRPC.TL_payments_paymentResult c;

    public /* synthetic */ dab(pcb pcbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                ep7.s1(pcbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
            default:
                ep7.s1(pcbVar.a).Z3(tL_payments_paymentResult.updates, false);
                break;
        }
    }
}
