// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class uqa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bta b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ bvb f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ uqa(bta btaVar, bf bfVar, TLObject tLObject, long j, long j2, long j3, bvb bvbVar) {
        this.b = btaVar;
        this.n = bfVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                bta btaVar = this.b;
                bf bfVar = (bf) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                bvb bvbVar = this.f;
                btaVar.getClass();
                bfVar.b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!dja.b(xfb.b, tLObject)) {
                        if (bvbVar == null) {
                            btaVar.j().t(md6.M0(2131743230, null), null).k(false);
                            break;
                        } else {
                            btaVar.j().t(d41.W(bvbVar.text), null).k(false);
                            break;
                        }
                    } else {
                        btaVar.dismiss();
                        nva.v(btaVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            tza tzaVar = new tza(bundle);
                            nu0.g(btaVar.a).h(j, true);
                            nu0.g(btaVar.a).l(j);
                            tzaVar.whenFullyVisible(new po9(tzaVar, j3, (byte) 6));
                            T.presentFragment(tzaVar);
                            break;
                        } else {
                            x8d c2 = rd7.w1(btaVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            nva.v(btaVar.a, false).L();
                            nva.v(btaVar.a, false).Q(true);
                            if (!(T instanceof oxa)) {
                                oxa oxaVar = new oxa();
                                oxaVar.whenFullyVisible(new po9(oxaVar, j3, (byte) 5));
                                T.presentFragment(oxaVar);
                                break;
                            } else {
                                d41.b0(T).I(R.raw.stars_topup, md6.M0(2131750099, null), md6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                bta btaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                xjf xjfVar = (xjf) this.n;
                bvb bvbVar2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof uqd)) {
                    if (bvbVar2 != null && "BALANCE_TOO_LOW".equals(bvbVar2.text)) {
                        if (!rd7.w1(btaVar2.a).n5()) {
                            btaVar2.e2.setLoading(false);
                            nva.d0(btaVar2.getContext(), btaVar2.K0);
                            break;
                        } else {
                            nva v = nva.v(btaVar2.a, false);
                            j50 j50Var = new j50((Object) btaVar2, j6, j4, (Object) xjfVar, (byte) 16);
                            v.e = false;
                            v.n(j50Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        xjfVar.a(bvbVar2);
                        btaVar2.j().f0(bvbVar2, false);
                        break;
                    }
                } else {
                    uqd uqdVar = (uqd) tLObject2;
                    rd7.w1(btaVar2.a).o4(uqdVar.updates.users, false);
                    rd7.w1(btaVar2.a).h4(uqdVar.updates.chats, false);
                    nva.v(btaVar2.a, false).Q(false);
                    nva.v(btaVar2.a, false).M(j4);
                    nva.v(btaVar2.a, false).M(j5);
                    nva.v(btaVar2.a, false).L();
                    xjfVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            w31 I = d41.b0(T2).I(R.raw.forward, md6.M0(2131749763, null), pm.X2(md6.a0(null, null, 2131749764, btaVar2.s1(), pth.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            ku1 ra = ku1.ra(j4);
                            ra.whenFullyVisible(new wqa(btaVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        }
                    }
                    Utilities.d.b(new bra(btaVar2, uqdVar, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uqa(bta btaVar, TLObject tLObject, long j, long j2, xjf xjfVar, bvb bvbVar, long j3) {
        this.b = btaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = xjfVar;
        this.f = bvbVar;
        this.h = j3;
    }
}
