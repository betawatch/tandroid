// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rya implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ rya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.getClass();
                final byte b2 = 1;
                pl.e3(new Runnable() { // from class: ixa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        q0b q0bVar2 = q0bVar;
                        switch (b3) {
                            case 0:
                                bxa bxaVar = q0bVar2.o3;
                                q0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z = q0bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ah7.s1(q0bVar2.a).k4(paymentForm.users, false);
                                    q0bVar2.m3 = paymentForm;
                                    pl.r(bxaVar);
                                    pl.e3(bxaVar);
                                    break;
                                }
                            default:
                                q0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z2 = q0bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ah7.s1(q0bVar2.a).k4(paymentForm2.users, false);
                                    q0bVar2.m3 = paymentForm2;
                                    q0bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pl.e3(new Runnable() { // from class: ixa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        q0b q0bVar2 = q0bVar;
                        switch (b32) {
                            case 0:
                                bxa bxaVar = q0bVar2.o3;
                                q0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z = q0bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ah7.s1(q0bVar2.a).k4(paymentForm.users, false);
                                    q0bVar2.m3 = paymentForm;
                                    pl.r(bxaVar);
                                    pl.e3(bxaVar);
                                    break;
                                }
                            default:
                                q0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    u31 Z2 = q0bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ah7.s1(q0bVar2.a).k4(paymentForm2.users, false);
                                    q0bVar2.m3 = paymentForm2;
                                    q0bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
