// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;

    public /* synthetic */ d1b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.getClass();
                final byte b2 = 1;
                am.f3(new Runnable() { // from class: uza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d3b d3bVar2 = d3bVar;
                        switch (b3) {
                            case 0:
                                nza nzaVar = d3bVar2.s3;
                                d3bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = d3bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm.users, false);
                                    d3bVar2.q3 = paymentForm;
                                    am.r(nzaVar);
                                    am.f3(nzaVar);
                                    break;
                                }
                            default:
                                d3bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = d3bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm2.users, false);
                                    d3bVar2.q3 = paymentForm2;
                                    d3bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                am.f3(new Runnable() { // from class: uza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d3b d3bVar2 = d3bVar;
                        switch (b32) {
                            case 0:
                                nza nzaVar = d3bVar2.s3;
                                d3bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = d3bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm.users, false);
                                    d3bVar2.q3 = paymentForm;
                                    am.r(nzaVar);
                                    am.f3(nzaVar);
                                    break;
                                }
                            default:
                                d3bVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = d3bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm2.users, false);
                                    d3bVar2.q3 = paymentForm2;
                                    d3bVar2.b2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
