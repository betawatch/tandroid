// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rua implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kxa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rua(kxa kxaVar, hd hdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = kxaVar;
        this.n = hdVar;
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
                kxa kxaVar = this.b;
                hd hdVar = (hd) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                kxaVar.getClass();
                hdVar.b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            kxaVar.j().t(sc6.M0(2131743526, null), null).k(false);
                            break;
                        } else {
                            kxaVar.j().t(e31.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        kxaVar.dismiss();
                        wza.v(kxaVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            k4b k4bVar = new k4b(bundle);
                            kt0.g(kxaVar.a).h(j, true);
                            kt0.g(kxaVar.a).l(j);
                            k4bVar.whenFullyVisible(new bta(k4bVar, j3, (byte) 2));
                            S.presentFragment(k4bVar);
                            break;
                        } else {
                            TLRPC.UserFull Y1 = ce7.s1(kxaVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            wza.v(kxaVar.a, false).L();
                            wza.v(kxaVar.a, false).Q(true);
                            if (!(S instanceof b2b)) {
                                b2b b2bVar = new b2b();
                                b2bVar.whenFullyVisible(new bta(b2bVar, j3, (byte) 1));
                                S.presentFragment(b2bVar);
                                break;
                            } else {
                                e31.b0(S).I(R.raw.stars_topup, sc6.M0(2131750172, null), sc6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                kxa kxaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                gfc gfcVar = (gfc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ce7.s1(kxaVar2.a).i5()) {
                            kxaVar2.f2.setLoading(false);
                            wza.d0(kxaVar2.getContext(), kxaVar2.J0);
                            break;
                        } else {
                            wza v = wza.v(kxaVar2.a, false);
                            n30 n30Var = new n30(kxaVar2, j6, j4, gfcVar, (byte) 15);
                            v.e = false;
                            v.n(n30Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        gfcVar.a(tL_error2);
                        kxaVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ce7.s1(kxaVar2.a).j4(tL_payments_paymentResult.updates.users, false);
                    ce7.s1(kxaVar2.a).c4(tL_payments_paymentResult.updates.chats, false);
                    wza.v(kxaVar2.a, false).Q(false);
                    wza.v(kxaVar2.a, false).M(j4);
                    wza.v(kxaVar2.a, false).M(j5);
                    wza.v(kxaVar2.a, false).L();
                    gfcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            w21 I = e31.b0(S2).I(R.raw.forward, sc6.M0(2131749835, null), gl.T2(sc6.a0(null, null, 2131749836, kxaVar2.t1(), fg3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            cv1 ga = cv1.ga(j4);
                            ga.whenFullyVisible(new xua(kxaVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        }
                    }
                    Utilities.d.c(new cva(kxaVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rua(kxa kxaVar, TLObject tLObject, long j, long j2, gfc gfcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = kxaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = gfcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
