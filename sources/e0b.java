// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e0b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ e0b(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.getClass();
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: wya
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d2b d2bVar2 = d2bVar;
                        switch (b3) {
                            case 0:
                                pya pyaVar = d2bVar2.o3;
                                d2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z = d2bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm.users, false);
                                    d2bVar2.m3 = paymentForm;
                                    pl.r(pyaVar);
                                    pl.e3(pyaVar);
                                    break;
                                }
                            default:
                                d2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z2 = d2bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm2.users, false);
                                    d2bVar2.m3 = paymentForm2;
                                    d2bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: wya
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d2b d2bVar2 = d2bVar;
                        switch (b32) {
                            case 0:
                                pya pyaVar = d2bVar2.o3;
                                d2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z = d2bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm.users, false);
                                    d2bVar2.m3 = paymentForm;
                                    pl.r(pyaVar);
                                    pl.e3(pyaVar);
                                    break;
                                }
                            default:
                                d2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z2 = d2bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm2.users, false);
                                    d2bVar2.m3 = paymentForm2;
                                    d2bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
