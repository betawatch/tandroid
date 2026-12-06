// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;

    public /* synthetic */ nma(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                oqaVar.j0();
                break;
            case 1:
                oqaVar.u2 = (int) oqaVar.S0.c(oqa.A2);
                oqaVar.p();
                if (oqaVar.b0 != null) {
                    oqaVar.K1();
                }
                jpa[] jpaVarArr = oqaVar.n0;
                if (jpaVarArr != null) {
                    for (jpa jpaVar : jpaVarArr) {
                        if (jpaVar != null) {
                            int paddingTop = jpaVar.h.getPaddingTop();
                            tna tnaVar = jpaVar.h;
                            int paddingLeft = tnaVar.getPaddingLeft();
                            int V = oqaVar.V(jpaVar.F);
                            int paddingRight = jpaVar.h.getPaddingRight();
                            tna tnaVar2 = jpaVar.h;
                            int U = oqaVar.U(oqaVar.w0());
                            tnaVar2.j3 = U;
                            tnaVar.setPadding(paddingLeft, V, paddingRight, U);
                            ul.K(jpaVar.h, new rma(jpaVar, paddingTop - jpaVar.h.getPaddingTop(), b2));
                        }
                    }
                    break;
                }
                break;
            case 2:
                oqaVar.setVisibleHeight(oqaVar.S1);
                break;
            case 3:
                xj.P(oqaVar.getContext(), oqaVar.y1, oqaVar.I1, new pma(oqaVar));
                break;
            case 4:
                Bundle j = ez6.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -oqaVar.g1.id);
                vq6 vq6Var = new vq6(j, null);
                vq6Var.c = oqaVar.g1;
                oqaVar.y1.presentFragment(vq6Var);
                break;
            case 5:
                e eVar = oqaVar.y1;
                kjb D = kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = oqaVar.m1;
                String currentLang = oqaVar.a0.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                break;
            case 6:
                oqaVar.a0.f();
                break;
            case 7:
                lna lnaVar = oqaVar.a0;
                if (lnaVar.d()) {
                    lnaVar.h();
                    break;
                } else {
                    lnaVar.f();
                    break;
                }
            case 8:
                lna lnaVar2 = oqaVar.a0;
                lnaVar2.b(lnaVar2.getCurrentLang());
                break;
            case 9:
                e eVar2 = oqaVar.y1;
                eVar2.getMessagesController().c5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new gw1(bundle), true);
                break;
            case 10:
                e eVar3 = oqaVar.y1;
                try {
                    yw6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = yw6.U1;
                    mediaDataController.z0(e, 0, null);
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 11:
                e eVar4 = oqaVar.y1;
                TLRPC.User f = eVar4.getUserConfig().f();
                xj.r(eVar4, false, null, f, false, true, false, true, new b7a(oqaVar, f, (byte) 5));
                break;
            case 12:
                mna mnaVar = oqaVar.b0;
                mnaVar.getClass();
                mnaVar.i(new k09(mnaVar, (byte) 1), null);
                break;
            case 13:
                oqaVar.b0.setReordering(true);
                break;
            case 14:
                if (!oqaVar.q0()) {
                    oqaVar.H1();
                    break;
                }
                break;
            default:
                oqaVar.p1(false);
                ata ataVar = oqaVar.I;
                if (ataVar != null) {
                    ataVar.x(true);
                } else {
                    oqaVar.H.s(true);
                }
                oqaVar.d1 = 0;
                break;
        }
    }
}
