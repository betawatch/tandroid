// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;

    public /* synthetic */ r2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: n1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        t4b t4bVar2 = t4bVar;
                        switch (b3) {
                            case 0:
                                b1b b1bVar = t4bVar2.s3;
                                t4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = t4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm.users, false);
                                    t4bVar2.q3 = paymentForm;
                                    bm.r(b1bVar);
                                    bm.f3(b1bVar);
                                    break;
                                }
                            default:
                                t4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = t4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm2.users, false);
                                    t4bVar2.q3 = paymentForm2;
                                    t4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: n1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        t4b t4bVar2 = t4bVar;
                        switch (b32) {
                            case 0:
                                b1b b1bVar = t4bVar2.s3;
                                t4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = t4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm.users, false);
                                    t4bVar2.q3 = paymentForm;
                                    bm.r(b1bVar);
                                    bm.f3(b1bVar);
                                    break;
                                }
                            default:
                                t4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = t4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm2.users, false);
                                    t4bVar2.q3 = paymentForm2;
                                    t4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
