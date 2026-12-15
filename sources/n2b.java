// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p4b b;

    public /* synthetic */ n2b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: j1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p4b p4bVar2 = p4bVar;
                        switch (b3) {
                            case 0:
                                x0b x0bVar = p4bVar2.s3;
                                p4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = p4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm.users, false);
                                    p4bVar2.q3 = paymentForm;
                                    bm.r(x0bVar);
                                    bm.f3(x0bVar);
                                    break;
                                }
                            default:
                                p4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = p4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm2.users, false);
                                    p4bVar2.q3 = paymentForm2;
                                    p4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: j1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p4b p4bVar2 = p4bVar;
                        switch (b32) {
                            case 0:
                                x0b x0bVar = p4bVar2.s3;
                                p4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = p4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm.users, false);
                                    p4bVar2.q3 = paymentForm;
                                    bm.r(x0bVar);
                                    bm.f3(x0bVar);
                                    break;
                                }
                            default:
                                p4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = p4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm2.users, false);
                                    p4bVar2.q3 = paymentForm2;
                                    p4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
