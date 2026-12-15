// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ t2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.getClass();
                final byte b2 = 1;
                bm.f3(new Runnable() { // from class: p1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b3) {
                            case 0:
                                d1b d1bVar = v4bVar2.s3;
                                v4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = v4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm.users, false);
                                    v4bVar2.q3 = paymentForm;
                                    bm.r(d1bVar);
                                    bm.f3(d1bVar);
                                    break;
                                }
                            default:
                                v4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = v4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm2.users, false);
                                    v4bVar2.q3 = paymentForm2;
                                    v4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: p1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b32) {
                            case 0:
                                d1b d1bVar = v4bVar2.s3;
                                v4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = v4bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm.users, false);
                                    v4bVar2.q3 = paymentForm;
                                    bm.r(d1bVar);
                                    bm.f3(d1bVar);
                                    break;
                                }
                            default:
                                v4bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = v4bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm2.users, false);
                                    v4bVar2.q3 = paymentForm2;
                                    v4bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
