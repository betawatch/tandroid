// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lab implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lab(hdb hdbVar, df dfVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = hdbVar;
        this.n = dfVar;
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
                hdb hdbVar = this.b;
                df dfVar = (df) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                hdbVar.getClass();
                dfVar.b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            hdbVar.j().t(oo6.M0(2131743328, null), null).k(false);
                            break;
                        } else {
                            hdbVar.j().t(w51.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        hdbVar.dismiss();
                        tfb.v(hdbVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            fkb fkbVar = new fkb(bundle);
                            bw0.g(hdbVar.a).h(j, true);
                            bw0.g(hdbVar.a).l(j);
                            fkbVar.whenFullyVisible(new f6a(fkbVar, j3, (byte) 5));
                            T.presentFragment(fkbVar);
                            break;
                        } else {
                            TLRPC.UserFull c2 = wp7.w1(hdbVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            tfb.v(hdbVar.a, false).L();
                            tfb.v(hdbVar.a, false).Q(true);
                            if (!(T instanceof xhb)) {
                                xhb xhbVar = new xhb();
                                xhbVar.whenFullyVisible(new f6a(xhbVar, j3, (byte) 4));
                                T.presentFragment(xhbVar);
                                break;
                            } else {
                                w51.b0(T).I(R.raw.stars_topup, oo6.M0(2131750099, null), oo6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                hdb hdbVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                ege egeVar = (ege) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof zmc)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!wp7.w1(hdbVar2.a).p5()) {
                            hdbVar2.e2.setLoading(false);
                            tfb.d0(hdbVar2.getContext(), hdbVar2.K0);
                            break;
                        } else {
                            tfb v = tfb.v(hdbVar2.a, false);
                            e60 e60Var = new e60(hdbVar2, j6, j4, egeVar, (byte) 15);
                            v.e = false;
                            v.n(e60Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        egeVar.a(tL_error2);
                        hdbVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    zmc zmcVar = (zmc) tLObject2;
                    wp7.w1(hdbVar2.a).q4(zmcVar.updates.users, false);
                    wp7.w1(hdbVar2.a).j4(zmcVar.updates.chats, false);
                    tfb.v(hdbVar2.a, false).Q(false);
                    tfb.v(hdbVar2.a, false).M(j4);
                    tfb.v(hdbVar2.a, false).M(j5);
                    tfb.v(hdbVar2.a, false).L();
                    egeVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            p51 I = w51.b0(T2).I(R.raw.forward, oo6.M0(2131749763, null), an.X2(oo6.a0(null, null, 2131749764, hdbVar2.r1(), cm3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            qx1 ra = qx1.ra(j4);
                            ra.whenFullyVisible(new tab(hdbVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        }
                    }
                    Utilities.d.b(new vab(hdbVar2, zmcVar, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lab(hdb hdbVar, TLObject tLObject, long j, long j2, ege egeVar, TLRPC.TL_error tL_error, long j3) {
        this.b = hdbVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = egeVar;
        this.f = tL_error;
        this.h = j3;
    }
}
