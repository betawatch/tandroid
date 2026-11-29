// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sva implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;

    public /* synthetic */ sva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.getClass();
                final byte b2 = 1;
                hm.c3(new Runnable() { // from class: lua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sxa sxaVar2 = sxaVar;
                        switch (b3) {
                            case 0:
                                eua euaVar = sxaVar2.s3;
                                sxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    v31 Z = sxaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm.users, false);
                                    sxaVar2.q3 = paymentForm;
                                    hm.r(euaVar);
                                    hm.c3(euaVar);
                                    break;
                                }
                            default:
                                sxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    v31 Z2 = sxaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm2.users, false);
                                    sxaVar2.q3 = paymentForm2;
                                    sxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hm.c3(new Runnable() { // from class: lua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sxa sxaVar2 = sxaVar;
                        switch (b32) {
                            case 0:
                                eua euaVar = sxaVar2.s3;
                                sxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    v31 Z = sxaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm.users, false);
                                    sxaVar2.q3 = paymentForm;
                                    hm.r(euaVar);
                                    hm.c3(euaVar);
                                    break;
                                }
                            default:
                                sxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    v31 Z2 = sxaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm2.users, false);
                                    sxaVar2.q3 = paymentForm2;
                                    sxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
