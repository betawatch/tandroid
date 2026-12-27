// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ebb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ ebb(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.getClass();
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: y9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        hdb hdbVar2 = hdbVar;
                        switch (b3) {
                            case 0:
                                hdbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    p51 Z = hdbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    wp7.w1(hdbVar2.a).q4(paymentForm.users, false);
                                    hdbVar2.w3 = paymentForm;
                                    hdbVar2.e2();
                                    break;
                                }
                            default:
                                n9b n9bVar = hdbVar2.y3;
                                hdbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    p51 Z2 = hdbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    wp7.w1(hdbVar2.a).q4(paymentForm2.users, false);
                                    hdbVar2.w3 = paymentForm2;
                                    an.r(n9bVar);
                                    an.h3(n9bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: y9b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        hdb hdbVar2 = hdbVar;
                        switch (b32) {
                            case 0:
                                hdbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    p51 Z = hdbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    wp7.w1(hdbVar2.a).q4(paymentForm.users, false);
                                    hdbVar2.w3 = paymentForm;
                                    hdbVar2.e2();
                                    break;
                                }
                            default:
                                n9b n9bVar = hdbVar2.y3;
                                hdbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    p51 Z2 = hdbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    wp7.w1(hdbVar2.a).q4(paymentForm2.users, false);
                                    hdbVar2.w3 = paymentForm2;
                                    an.r(n9bVar);
                                    an.h3(n9bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
