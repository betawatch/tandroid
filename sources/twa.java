// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class twa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;

    public /* synthetic */ twa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.getClass();
                final byte b2 = 1;
                hl.d3(new Runnable() { // from class: kva
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sya syaVar2 = syaVar;
                        switch (b3) {
                            case 0:
                                dva dvaVar = syaVar2.s3;
                                syaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z = syaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm.users, false);
                                    syaVar2.q3 = paymentForm;
                                    hl.r(dvaVar);
                                    hl.d3(dvaVar);
                                    break;
                                }
                            default:
                                syaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z2 = syaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm2.users, false);
                                    syaVar2.q3 = paymentForm2;
                                    syaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                hl.d3(new Runnable() { // from class: kva
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sya syaVar2 = syaVar;
                        switch (b32) {
                            case 0:
                                dva dvaVar = syaVar2.s3;
                                syaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z = syaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm.users, false);
                                    syaVar2.q3 = paymentForm;
                                    hl.r(dvaVar);
                                    hl.d3(dvaVar);
                                    break;
                                }
                            default:
                                syaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z2 = syaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm2.users, false);
                                    syaVar2.q3 = paymentForm2;
                                    syaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
