// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ toa b;

    public /* synthetic */ uka(toa toaVar, byte b) {
        this.a = b;
        this.b = toaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        toa toaVar = this.b;
        switch (b) {
            case 0:
                toaVar.p2 = (int) toaVar.S0.c(toa.v2);
                toaVar.n();
                if (toaVar.b0 != null) {
                    toaVar.F1();
                }
                nna[] nnaVarArr = toaVar.n0;
                if (nnaVarArr != null) {
                    for (nna nnaVar : nnaVarArr) {
                        if (nnaVar != null) {
                            int paddingTop = nnaVar.h.getPaddingTop();
                            xla xlaVar = nnaVar.h;
                            int paddingLeft = xlaVar.getPaddingLeft();
                            int T = toaVar.T(nnaVar.F);
                            int paddingRight = nnaVar.h.getPaddingRight();
                            xla xlaVar2 = nnaVar.h;
                            int S = toaVar.S(toaVar.s0());
                            xlaVar2.i3 = S;
                            xlaVar.setPadding(paddingLeft, T, paddingRight, S);
                            ol.K(nnaVar.h, new xka(nnaVar, paddingTop - nnaVar.h.getPaddingTop(), (byte) 0));
                        }
                    }
                    break;
                }
                break;
            case 1:
                qj.P(toaVar.getContext(), toaVar.y1, toaVar.I1, new vka(toaVar));
                break;
            case 2:
                Bundle j = my6.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -toaVar.g1.id);
                cq6 cq6Var = new cq6(j, null);
                cq6Var.c = toaVar.g1;
                toaVar.y1.presentFragment(cq6Var);
                break;
            case 3:
                e eVar = toaVar.y1;
                nhb D = nhb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = toaVar.m1;
                String currentLang = toaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                break;
            case 4:
                toaVar.a0.f();
                break;
            case 5:
                pla plaVar = toaVar.a0;
                if (plaVar.d()) {
                    plaVar.h();
                    break;
                } else {
                    plaVar.f();
                    break;
                }
            case 6:
                pla plaVar2 = toaVar.a0;
                plaVar2.b(plaVar2.getCurrentLang());
                break;
            case 7:
                e eVar2 = toaVar.y1;
                eVar2.getMessagesController().a5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new bw1(bundle), true);
                break;
            case 8:
                e eVar3 = toaVar.y1;
                try {
                    gw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = gw6.U1;
                    mediaDataController.z0(e, 0, null);
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 9:
                e eVar4 = toaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                qj.r(eVar4, false, null, f, false, true, false, true, new j2a(toaVar, f, (byte) 5));
                break;
            case 10:
                qla qlaVar = toaVar.b0;
                qlaVar.getClass();
                qlaVar.h(new sy8(qlaVar, (byte) 1), null);
                break;
            case 11:
                toaVar.b0.setReordering(true);
                break;
            case 12:
                if (!toaVar.n0()) {
                    toaVar.C1();
                    break;
                }
                break;
            case 13:
                toaVar.l1(false);
                ara araVar = toaVar.I;
                if (araVar != null) {
                    araVar.w(true);
                } else {
                    toaVar.H.r(true);
                }
                toaVar.d1 = 0;
                break;
            default:
                toaVar.g0();
                break;
        }
    }
}
