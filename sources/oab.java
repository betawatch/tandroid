// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    public /* synthetic */ oab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.getClass();
                final byte b2 = 1;
                cm.f3(new Runnable() { // from class: m9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pcb pcbVar2 = pcbVar;
                        switch (b3) {
                            case 0:
                                u8b u8bVar = pcbVar2.w3;
                                pcbVar2.t3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w41 Z = pcbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm.users, false);
                                    pcbVar2.u3 = paymentForm;
                                    cm.r(u8bVar);
                                    cm.f3(u8bVar);
                                    break;
                                }
                            default:
                                pcbVar2.t3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w41 Z2 = pcbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm2.users, false);
                                    pcbVar2.u3 = paymentForm2;
                                    pcbVar2.c2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                cm.f3(new Runnable() { // from class: m9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pcb pcbVar2 = pcbVar;
                        switch (b32) {
                            case 0:
                                u8b u8bVar = pcbVar2.w3;
                                pcbVar2.t3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w41 Z = pcbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm.users, false);
                                    pcbVar2.u3 = paymentForm;
                                    cm.r(u8bVar);
                                    cm.f3(u8bVar);
                                    break;
                                }
                            default:
                                pcbVar2.t3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w41 Z2 = pcbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm2.users, false);
                                    pcbVar2.u3 = paymentForm2;
                                    pcbVar2.c2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
