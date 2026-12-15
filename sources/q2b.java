// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;

    public /* synthetic */ q2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: m1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        s4b s4bVar2 = s4bVar;
                        switch (b3) {
                            case 0:
                                a1b a1bVar = s4bVar2.s3;
                                s4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = s4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm.users, false);
                                    s4bVar2.q3 = paymentForm;
                                    bm.r(a1bVar);
                                    bm.f3(a1bVar);
                                    break;
                                }
                            default:
                                s4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = s4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm2.users, false);
                                    s4bVar2.q3 = paymentForm2;
                                    s4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: m1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        s4b s4bVar2 = s4bVar;
                        switch (b32) {
                            case 0:
                                a1b a1bVar = s4bVar2.s3;
                                s4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = s4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm.users, false);
                                    s4bVar2.q3 = paymentForm;
                                    bm.r(a1bVar);
                                    bm.f3(a1bVar);
                                    break;
                                }
                            default:
                                s4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = s4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm2.users, false);
                                    s4bVar2.q3 = paymentForm2;
                                    s4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
