// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;

    public /* synthetic */ o4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.getClass();
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: i3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        o6b o6bVar2 = o6bVar;
                        switch (b3) {
                            case 0:
                                o6bVar2.s3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    b41 Z = o6bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm.users, false);
                                    o6bVar2.t3 = paymentForm;
                                    o6bVar2.e2();
                                    break;
                                }
                            default:
                                y2b y2bVar = o6bVar2.v3;
                                o6bVar2.s3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    b41 Z2 = o6bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm2.users, false);
                                    o6bVar2.t3 = paymentForm2;
                                    bm.r(y2bVar);
                                    bm.g3(y2bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: i3b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        o6b o6bVar2 = o6bVar;
                        switch (b32) {
                            case 0:
                                o6bVar2.s3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    b41 Z = o6bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm.users, false);
                                    o6bVar2.t3 = paymentForm;
                                    o6bVar2.e2();
                                    break;
                                }
                            default:
                                y2b y2bVar = o6bVar2.v3;
                                o6bVar2.s3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    b41 Z2 = o6bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm2.users, false);
                                    o6bVar2.t3 = paymentForm2;
                                    bm.r(y2bVar);
                                    bm.g3(y2bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
