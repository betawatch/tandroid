// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class mbb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ mbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.getClass();
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: fab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ndb ndbVar2 = ndbVar;
                        switch (b3) {
                            case 0:
                                ndbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u51 Z = ndbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm.users, false);
                                    ndbVar2.w3 = paymentForm;
                                    ndbVar2.e2();
                                    break;
                                }
                            default:
                                u9b u9bVar = ndbVar2.y3;
                                ndbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u51 Z2 = ndbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm2.users, false);
                                    ndbVar2.w3 = paymentForm2;
                                    cn.r(u9bVar);
                                    cn.g3(u9bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: fab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ndb ndbVar2 = ndbVar;
                        switch (b32) {
                            case 0:
                                ndbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u51 Z = ndbVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm.users, false);
                                    ndbVar2.w3 = paymentForm;
                                    ndbVar2.e2();
                                    break;
                                }
                            default:
                                u9b u9bVar = ndbVar2.y3;
                                ndbVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u51 Z2 = ndbVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm2.users, false);
                                    ndbVar2.w3 = paymentForm2;
                                    cn.r(u9bVar);
                                    cn.g3(u9bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
