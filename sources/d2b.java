// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class d2b implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ d2b(v4b v4bVar, ze zeVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = v4bVar;
        this.n = zeVar;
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
                v4b v4bVar = this.b;
                ze zeVar = (ze) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                v4bVar.getClass();
                zeVar.b(400L);
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!mob.d(psb.b, tLObject)) {
                        if (tL_error == null) {
                            v4bVar.i().t(fj6.M0(2131743294, null), null).k(false);
                            break;
                        } else {
                            v4bVar.i().t(v41.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        v4bVar.dismiss();
                        h7b.v(v4bVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            sbb sbbVar = new sbb(bundle);
                            bv0.g(v4bVar.a).h(j, true);
                            bv0.g(v4bVar.a).l(j);
                            sbbVar.whenFullyVisible(new xy9(sbbVar, j3, (byte) 6));
                            T.presentFragment(sbbVar);
                            break;
                        } else {
                            l2d c2 = mk7.w1(v4bVar.a).c2(j2);
                            if (c2 != null) {
                                int max = Math.max(0, c2.stargifts_count - 1);
                                c2.stargifts_count = max;
                                if (max <= 0) {
                                    c2.flags2 &= -257;
                                }
                            }
                            h7b.v(v4bVar.a, false).L();
                            h7b.v(v4bVar.a, false).Q(true);
                            if (!(T instanceof l9b)) {
                                l9b l9bVar = new l9b();
                                l9bVar.whenFullyVisible(new xy9(l9bVar, j3, (byte) 5));
                                T.presentFragment(l9bVar);
                                break;
                            } else {
                                v41.b0(T).I(R.raw.stars_topup, fj6.M0(2131750099, null), fj6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                v4b v4bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                ubf ubfVar = (ubf) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof aid)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!mk7.w1(v4bVar2.a).n5()) {
                            v4bVar2.e2.setLoading(false);
                            h7b.d0(v4bVar2.getContext(), v4bVar2.K0);
                            break;
                        } else {
                            h7b v = h7b.v(v4bVar2.a, false);
                            p50 p50Var = new p50(v4bVar2, j6, j4, ubfVar, (byte) 16);
                            v.e = false;
                            v.n(p50Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        ubfVar.a(tL_error2);
                        v4bVar2.i().g0(tL_error2, false);
                        break;
                    }
                } else {
                    aid aidVar = (aid) tLObject2;
                    mk7.w1(v4bVar2.a).o4(aidVar.updates.users, false);
                    mk7.w1(v4bVar2.a).h4(aidVar.updates.chats, false);
                    h7b.v(v4bVar2.a, false).Q(false);
                    h7b.v(v4bVar2.a, false).M(j4);
                    h7b.v(v4bVar2.a, false).M(j5);
                    h7b.v(v4bVar2.a, false).L();
                    ubfVar.a(null);
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            o41 I = v41.b0(T2).I(R.raw.forward, fj6.M0(2131749763, null), nm.X2(fj6.a0(null, null, 2131749764, v4bVar2.r1(), gj3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            yv1 ra = yv1.ra(j4);
                            ra.whenFullyVisible(new l2b(v4bVar2, ra, j4, (byte) 1));
                            T2.presentFragment(ra);
                        }
                    }
                    Utilities.d.b(new m2b(v4bVar2, aidVar, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ d2b(v4b v4bVar, TLObject tLObject, long j, long j2, ubf ubfVar, TLRPC.TL_error tL_error, long j3) {
        this.b = v4bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = ubfVar;
        this.f = tL_error;
        this.h = j3;
    }
}
