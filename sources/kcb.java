// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kcb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ kcb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.getClass();
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: fbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        meb mebVar2 = mebVar;
                        switch (b3) {
                            case 0:
                                mebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w51 Z = mebVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm.users, false);
                                    mebVar2.w3 = paymentForm;
                                    mebVar2.e2();
                                    break;
                                }
                            default:
                                tab tabVar = mebVar2.y3;
                                mebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w51 Z2 = mebVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm2.users, false);
                                    mebVar2.w3 = paymentForm2;
                                    cn.r(tabVar);
                                    cn.g3(tabVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: fbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        meb mebVar2 = mebVar;
                        switch (b32) {
                            case 0:
                                mebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w51 Z = mebVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm.users, false);
                                    mebVar2.w3 = paymentForm;
                                    mebVar2.e2();
                                    break;
                                }
                            default:
                                tab tabVar = mebVar2.y3;
                                mebVar2.v3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    w51 Z2 = mebVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm2.users, false);
                                    mebVar2.w3 = paymentForm2;
                                    cn.r(tabVar);
                                    cn.g3(tabVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
