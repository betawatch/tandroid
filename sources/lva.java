// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lva implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxa b;

    public /* synthetic */ lva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.getClass();
                final byte b2 = 1;
                gl.d3(new Runnable() { // from class: cua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        kxa kxaVar2 = kxaVar;
                        switch (b3) {
                            case 0:
                                vta vtaVar = kxaVar2.s3;
                                kxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z = kxaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm.users, false);
                                    kxaVar2.q3 = paymentForm;
                                    gl.r(vtaVar);
                                    gl.d3(vtaVar);
                                    break;
                                }
                            default:
                                kxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z2 = kxaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm2.users, false);
                                    kxaVar2.q3 = paymentForm2;
                                    kxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: cua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        kxa kxaVar2 = kxaVar;
                        switch (b32) {
                            case 0:
                                vta vtaVar = kxaVar2.s3;
                                kxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z = kxaVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm.users, false);
                                    kxaVar2.q3 = paymentForm;
                                    gl.r(vtaVar);
                                    gl.d3(vtaVar);
                                    break;
                                }
                            default:
                                kxaVar2.p3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w21 Z2 = kxaVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm2.users, false);
                                    kxaVar2.q3 = paymentForm2;
                                    kxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
