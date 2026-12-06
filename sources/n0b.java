// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n0b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ n0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.getClass();
                final byte b2 = 1;
                ul.e3(new Runnable() { // from class: fza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        m2b m2bVar2 = m2bVar;
                        switch (b3) {
                            case 0:
                                yya yyaVar = m2bVar2.o3;
                                m2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    z31 Z = m2bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm.users, false);
                                    m2bVar2.m3 = paymentForm;
                                    ul.r(yyaVar);
                                    ul.e3(yyaVar);
                                    break;
                                }
                            default:
                                m2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    z31 Z2 = m2bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm2.users, false);
                                    m2bVar2.m3 = paymentForm2;
                                    m2bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                ul.e3(new Runnable() { // from class: fza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        m2b m2bVar2 = m2bVar;
                        switch (b32) {
                            case 0:
                                yya yyaVar = m2bVar2.o3;
                                m2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    z31 Z = m2bVar2.j().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm.users, false);
                                    m2bVar2.m3 = paymentForm;
                                    ul.r(yyaVar);
                                    ul.e3(yyaVar);
                                    break;
                                }
                            default:
                                m2bVar2.l3 = false;
                                if (!(tLObject2 instanceof TLRPC.PaymentForm)) {
                                    z31 Z2 = m2bVar2.j().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm2.users, false);
                                    m2bVar2.m3 = paymentForm2;
                                    m2bVar2.Z1();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
