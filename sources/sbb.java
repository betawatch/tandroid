// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sbb implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ meb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ sbb(meb mebVar, ef efVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = mebVar;
        this.n = efVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                meb mebVar = this.b;
                ef efVar = (ef) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                mebVar.getClass();
                efVar.b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            mebVar.j().t(xo6.M0(2131743325, null), null).k(false);
                            break;
                        } else {
                            mebVar.j().t(d61.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        mebVar.dismiss();
                        ygb.v(mebVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            llb llbVar = new llb(bundle);
                            gw0.g(mebVar.a).h(j, true);
                            gw0.g(mebVar.a).l(j);
                            llbVar.whenFullyVisible(new yx9(llbVar, j3, (byte) 7));
                            T.presentFragment(llbVar);
                            break;
                        } else {
                            TLRPC.UserFull b2 = pq7.v1(mebVar.a).b2(j2);
                            if (b2 != null) {
                                int max = Math.max(0, b2.stargifts_count - 1);
                                b2.stargifts_count = max;
                                if (max <= 0) {
                                    b2.flags2 &= -257;
                                }
                            }
                            ygb.v(mebVar.a, false).L();
                            ygb.v(mebVar.a, false).Q(true);
                            if (!(T instanceof djb)) {
                                djb djbVar = new djb();
                                djbVar.whenFullyVisible(new yx9(djbVar, j3, (byte) 6));
                                T.presentFragment(djbVar);
                                break;
                            } else {
                                d61.b0(T).I(R.raw.stars_topup, xo6.M0(2131750100, null), xo6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                meb mebVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                kyc kycVar = (kyc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!pq7.v1(mebVar2.a).n5()) {
                            mebVar2.e2.setLoading(false);
                            ygb.d0(mebVar2.getContext(), mebVar2.K0);
                            break;
                        } else {
                            ygb v = ygb.v(mebVar2.a, false);
                            g60 g60Var = new g60(mebVar2, j6, j4, kycVar, (byte) 15);
                            v.e = false;
                            v.n(g60Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        kycVar.a(tL_error2);
                        mebVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    pq7.v1(mebVar2.a).o4(tL_payments_paymentResult.updates.users, false);
                    pq7.v1(mebVar2.a).h4(tL_payments_paymentResult.updates.chats, false);
                    ygb.v(mebVar2.a, false).Q(false);
                    ygb.v(mebVar2.a, false).M(j4);
                    ygb.v(mebVar2.a, false).M(j5);
                    ygb.v(mebVar2.a, false).L();
                    kycVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            w51 I = d61.b0(T2).I(R.raw.forward, xo6.M0(2131749764, null), cn.W2(xo6.a0(null, null, 2131749765, mebVar2.r1(), km3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            yx1 na = yx1.na(j4);
                            na.whenFullyVisible(new acb(mebVar2, na, j4, (byte) 1));
                            T2.presentFragment(na);
                        }
                    }
                    Utilities.d.b(new bcb(mebVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sbb(meb mebVar, TLObject tLObject, long j, long j2, kyc kycVar, TLRPC.TL_error tL_error, long j3) {
        this.b = mebVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = kycVar;
        this.f = tL_error;
        this.h = j3;
    }
}
