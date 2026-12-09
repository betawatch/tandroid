// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ i1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.getClass();
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: zza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        h3b h3bVar2 = h3bVar;
                        switch (b3) {
                            case 0:
                                h3bVar2.m3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = h3bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm.users, false);
                                    h3bVar2.n3 = paymentForm;
                                    h3bVar2.Z1();
                                    break;
                                }
                            default:
                                tza tzaVar = h3bVar2.p3;
                                h3bVar2.m3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = h3bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm2.users, false);
                                    h3bVar2.n3 = paymentForm2;
                                    bm.r(tzaVar);
                                    bm.f3(tzaVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: zza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        h3b h3bVar2 = h3bVar;
                        switch (b32) {
                            case 0:
                                h3bVar2.m3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z = h3bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm.users, false);
                                    h3bVar2.n3 = paymentForm;
                                    h3bVar2.Z1();
                                    break;
                                }
                            default:
                                tza tzaVar = h3bVar2.p3;
                                h3bVar2.m3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    e41 Z2 = h3bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm2.users, false);
                                    h3bVar2.n3 = paymentForm2;
                                    bm.r(tzaVar);
                                    bm.f3(tzaVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
