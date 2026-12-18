// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t9b implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pcb b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ t9b(pcb pcbVar, ee eeVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = pcbVar;
        this.n = eeVar;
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
                pcb pcbVar = this.b;
                ee eeVar = (ee) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                pcbVar.getClass();
                eeVar.b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            pcbVar.j().t(on6.M0(2131743401, null), null).k(false);
                            break;
                        } else {
                            pcbVar.j().t(d51.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        pcbVar.dismiss();
                        afb.v(pcbVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            njb njbVar = new njb(bundle);
                            hv0.g(pcbVar.a).h(j, true);
                            hv0.g(pcbVar.a).l(j);
                            njbVar.whenFullyVisible(new hw9(njbVar, j3, (byte) 7));
                            S.presentFragment(njbVar);
                            break;
                        } else {
                            TLRPC.UserFull Y1 = ep7.s1(pcbVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            afb.v(pcbVar.a, false).L();
                            afb.v(pcbVar.a, false).Q(true);
                            if (!(S instanceof fhb)) {
                                fhb fhbVar = new fhb();
                                fhbVar.whenFullyVisible(new hw9(fhbVar, j3, (byte) 6));
                                S.presentFragment(fhbVar);
                                break;
                            } else {
                                d51.b0(S).I(R.raw.stars_topup, on6.M0(2131750146, null), on6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                pcb pcbVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                yvc yvcVar = (yvc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!ep7.s1(pcbVar2.a).j5()) {
                            pcbVar2.e2.setLoading(false);
                            afb.d0(pcbVar2.getContext(), pcbVar2.K0);
                            break;
                        } else {
                            afb v = afb.v(pcbVar2.a, false);
                            g50 g50Var = new g50(pcbVar2, j6, j4, yvcVar, (byte) 15);
                            v.e = false;
                            v.n(g50Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        yvcVar.a(tL_error2);
                        pcbVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    ep7.s1(pcbVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    ep7.s1(pcbVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    afb.v(pcbVar2.a, false).Q(false);
                    afb.v(pcbVar2.a, false).M(j4);
                    afb.v(pcbVar2.a, false).M(j5);
                    afb.v(pcbVar2.a, false).L();
                    yvcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            w41 I = d51.b0(S2).I(R.raw.forward, on6.M0(2131749810, null), cm.V2(on6.a0(null, null, 2131749811, pcbVar2.p1(), gl3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            zw1 ka = zw1.ka(j4);
                            ka.whenFullyVisible(new y9b(pcbVar2, ka, j4, (byte) 1));
                            S2.presentFragment(ka);
                        }
                    }
                    Utilities.d.b(new dab(pcbVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ t9b(pcb pcbVar, TLObject tLObject, long j, long j2, yvc yvcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = pcbVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = yvcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
