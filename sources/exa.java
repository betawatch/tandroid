// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class exa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xza b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ exa(xza xzaVar, hd hdVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = xzaVar;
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
                xza xzaVar = this.b;
                hd hdVar = (hd) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                xzaVar.getClass();
                hdVar.b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            xzaVar.j().t(ue6.M0(2131743521, null), null).k(false);
                            break;
                        } else {
                            xzaVar.j().t(p31.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        xzaVar.dismiss();
                        j2b.v(xzaVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            w6b w6bVar = new w6b(bundle);
                            wt0.g(xzaVar.a).h(j, true);
                            wt0.g(xzaVar.a).l(j);
                            w6bVar.whenFullyVisible(new ova(w6bVar, j3, (byte) 2));
                            S.presentFragment(w6bVar);
                            break;
                        } else {
                            TLRPC.UserFull Y1 = fg7.s1(xzaVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            j2b.v(xzaVar.a, false).L();
                            j2b.v(xzaVar.a, false).Q(true);
                            if (!(S instanceof m4b)) {
                                m4b m4bVar = new m4b();
                                m4bVar.whenFullyVisible(new ova(m4bVar, j3, (byte) 1));
                                S.presentFragment(m4bVar);
                                break;
                            } else {
                                p31.b0(S).I(R.raw.stars_topup, ue6.M0(2131750172, null), ue6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                xza xzaVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                vhc vhcVar = (vhc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!fg7.s1(xzaVar2.a).i5()) {
                            xzaVar2.b2.setLoading(false);
                            j2b.d0(xzaVar2.getContext(), xzaVar2.H0);
                            break;
                        } else {
                            j2b v = j2b.v(xzaVar2.a, false);
                            x30 x30Var = new x30(xzaVar2, j6, j4, vhcVar, (byte) 15);
                            v.e = false;
                            v.n(x30Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        vhcVar.a(tL_error2);
                        xzaVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    fg7.s1(xzaVar2.a).j4(tL_payments_paymentResult.updates.users, false);
                    fg7.s1(xzaVar2.a).c4(tL_payments_paymentResult.updates.chats, false);
                    j2b.v(xzaVar2.a, false).Q(false);
                    j2b.v(xzaVar2.a, false).M(j4);
                    j2b.v(xzaVar2.a, false).M(j5);
                    j2b.v(xzaVar2.a, false).L();
                    vhcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            h31 I = p31.b0(S2).I(R.raw.forward, ue6.M0(2131749835, null), gl.T2(ue6.a0(null, null, 2131749836, xzaVar2.n1(), bh3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            ov1 ga = ov1.ga(j4);
                            ga.whenFullyVisible(new kxa(xzaVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        }
                    }
                    Utilities.d.c(new pxa(xzaVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ exa(xza xzaVar, TLObject tLObject, long j, long j2, vhc vhcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = xzaVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = vhcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
