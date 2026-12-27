// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dcb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ dcb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.getClass();
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: xab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        geb gebVar2 = gebVar;
                        switch (b3) {
                            case 0:
                                gebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    q51 Z = gebVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm.users, false);
                                    gebVar2.w3 = paymentForm;
                                    gebVar2.e2();
                                    break;
                                }
                            default:
                                mab mabVar = gebVar2.y3;
                                gebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    q51 Z2 = gebVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm2.users, false);
                                    gebVar2.w3 = paymentForm2;
                                    an.r(mabVar);
                                    an.h3(mabVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: xab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        geb gebVar2 = gebVar;
                        switch (b32) {
                            case 0:
                                gebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    q51 Z = gebVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm.users, false);
                                    gebVar2.w3 = paymentForm;
                                    gebVar2.e2();
                                    break;
                                }
                            default:
                                mab mabVar = gebVar2.y3;
                                gebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    q51 Z2 = gebVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm2.users, false);
                                    gebVar2.w3 = paymentForm2;
                                    an.r(mabVar);
                                    an.h3(mabVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
