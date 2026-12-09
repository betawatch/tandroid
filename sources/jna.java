// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ jna(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.j0();
                break;
            case 1:
                kraVar.u2 = (int) kraVar.S0.c(kra.A2);
                kraVar.p();
                if (kraVar.b0 != null) {
                    kraVar.K1();
                }
                eqa[] eqaVarArr = kraVar.n0;
                if (eqaVarArr != null) {
                    for (eqa eqaVar : eqaVarArr) {
                        if (eqaVar != null) {
                            int paddingTop = eqaVar.h.getPaddingTop();
                            ooa ooaVar = eqaVar.h;
                            int paddingLeft = ooaVar.getPaddingLeft();
                            int V = kraVar.V(eqaVar.F);
                            int paddingRight = eqaVar.h.getPaddingRight();
                            ooa ooaVar2 = eqaVar.h;
                            int U = kraVar.U(kraVar.w0());
                            ooaVar2.j3 = U;
                            ooaVar.setPadding(paddingLeft, V, paddingRight, U);
                            bm.K(eqaVar.h, new nna(eqaVar, paddingTop - eqaVar.h.getPaddingTop(), b2));
                        }
                    }
                    break;
                }
                break;
            case 2:
                kraVar.setVisibleHeight(kraVar.S1);
                break;
            case 3:
                dk.P(kraVar.getContext(), kraVar.y1, kraVar.I1, new lna(kraVar));
                break;
            case 4:
                Bundle j = j07.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -kraVar.g1.id);
                as6 as6Var = new as6(j, null);
                as6Var.c = kraVar.g1;
                kraVar.y1.presentFragment(as6Var);
                break;
            case 5:
                e eVar = kraVar.y1;
                gkb D = gkb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = kraVar.m1;
                String currentLang = kraVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                break;
            case 6:
                kraVar.a0.f();
                break;
            case 7:
                foa foaVar = kraVar.a0;
                if (foaVar.d()) {
                    foaVar.h();
                    break;
                } else {
                    foaVar.f();
                    break;
                }
            case 8:
                foa foaVar2 = kraVar.a0;
                foaVar2.b(foaVar2.getCurrentLang());
                break;
            case 9:
                e eVar2 = kraVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new kw1(bundle), true);
                break;
            case 10:
                e eVar3 = kraVar.y1;
                try {
                    dy6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = dy6.U1;
                    mediaDataController.z0(e, 0, null);
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = kraVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new v7a(kraVar, f, (byte) 5));
                break;
            case 12:
                goa goaVar = kraVar.b0;
                goaVar.getClass();
                goaVar.i(new t19(goaVar, (byte) 1), null);
                break;
            case 13:
                kraVar.b0.setReordering(true);
                break;
            case 14:
                if (!kraVar.q0()) {
                    kraVar.H1();
                    break;
                }
                break;
            default:
                kraVar.p1(false);
                xta xtaVar = kraVar.I;
                if (xtaVar != null) {
                    xtaVar.x(true);
                } else {
                    kraVar.H.r(true);
                }
                kraVar.d1 = 0;
                break;
        }
    }
}
