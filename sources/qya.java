// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qya implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;

    public /* synthetic */ qya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.getClass();
                final byte b2 = 1;
                ol.d3(new Runnable() { // from class: hxa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p0b p0bVar2 = p0bVar;
                        switch (b3) {
                            case 0:
                                axa axaVar = p0bVar2.o3;
                                p0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    t31 Z = p0bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm.users, false);
                                    p0bVar2.m3 = paymentForm;
                                    ol.r(axaVar);
                                    ol.d3(axaVar);
                                    break;
                                }
                            default:
                                p0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    t31 Z2 = p0bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm2.users, false);
                                    p0bVar2.m3 = paymentForm2;
                                    p0bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ol.d3(new Runnable() { // from class: hxa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p0b p0bVar2 = p0bVar;
                        switch (b32) {
                            case 0:
                                axa axaVar = p0bVar2.o3;
                                p0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    t31 Z = p0bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm.users, false);
                                    p0bVar2.m3 = paymentForm;
                                    ol.r(axaVar);
                                    ol.d3(axaVar);
                                    break;
                                }
                            default:
                                p0bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    t31 Z2 = p0bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm2.users, false);
                                    p0bVar2.m3 = paymentForm2;
                                    p0bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
