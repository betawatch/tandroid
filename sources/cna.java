// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;

    public /* synthetic */ cna(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        era eraVar = this.b;
        switch (b) {
            case 0:
                eraVar.j0();
                break;
            case 1:
                eraVar.u2 = (int) eraVar.S0.c(era.A2);
                eraVar.p();
                if (eraVar.b0 != null) {
                    eraVar.K1();
                }
                ypa[] ypaVarArr = eraVar.n0;
                if (ypaVarArr != null) {
                    for (ypa ypaVar : ypaVarArr) {
                        if (ypaVar != null) {
                            int paddingTop = ypaVar.h.getPaddingTop();
                            hoa hoaVar = ypaVar.h;
                            int paddingLeft = hoaVar.getPaddingLeft();
                            int V = eraVar.V(ypaVar.F);
                            int paddingRight = ypaVar.h.getPaddingRight();
                            hoa hoaVar2 = ypaVar.h;
                            int U = eraVar.U(eraVar.w0());
                            hoaVar2.j3 = U;
                            hoaVar.setPadding(paddingLeft, V, paddingRight, U);
                            am.K(ypaVar.h, new gna(ypaVar, paddingTop - ypaVar.h.getPaddingTop(), b2));
                        }
                    }
                    break;
                }
                break;
            case 2:
                eraVar.setVisibleHeight(eraVar.S1);
                break;
            case 3:
                ck.P(eraVar.getContext(), eraVar.y1, eraVar.I1, new ena(eraVar));
                break;
            case 4:
                Bundle j = xz6.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -eraVar.g1.id);
                zr6 zr6Var = new zr6(j, null);
                zr6Var.c = eraVar.g1;
                eraVar.y1.presentFragment(zr6Var);
                break;
            case 5:
                e eVar = eraVar.y1;
                bkb D = bkb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = eraVar.m1;
                String currentLang = eraVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                break;
            case 6:
                eraVar.a0.f();
                break;
            case 7:
                zna znaVar = eraVar.a0;
                if (znaVar.d()) {
                    znaVar.h();
                    break;
                } else {
                    znaVar.f();
                    break;
                }
            case 8:
                zna znaVar2 = eraVar.a0;
                znaVar2.b(znaVar2.getCurrentLang());
                break;
            case 9:
                e eVar2 = eraVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new hw1(bundle), true);
                break;
            case 10:
                e eVar3 = eraVar.y1;
                try {
                    rx6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = rx6.U1;
                    mediaDataController.z0(e, 0, null);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = eraVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                ck.r(eVar4, false, null, f, false, true, false, true, new n4a(eraVar, f, (byte) 6));
                break;
            case 12:
                aoa aoaVar = eraVar.b0;
                aoaVar.getClass();
                aoaVar.i(new i19(aoaVar, (byte) 1), null);
                break;
            case 13:
                eraVar.b0.setReordering(true);
                break;
            case 14:
                if (!eraVar.q0()) {
                    eraVar.H1();
                    break;
                }
                break;
            default:
                eraVar.p1(false);
                qta qtaVar = eraVar.I;
                if (qtaVar != null) {
                    qtaVar.x(true);
                } else {
                    eraVar.H.s(true);
                }
                eraVar.d1 = 0;
                break;
        }
    }
}
