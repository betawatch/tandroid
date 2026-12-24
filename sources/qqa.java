// default package

import android.os.Bundle;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    public /* synthetic */ qqa(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        tra traVar;
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                kuaVar.b2 = (int) kuaVar.D0.c(kua.i2);
                kuaVar.n();
                if (kuaVar.L != null) {
                    kuaVar.J1();
                }
                gta[] gtaVarArr = kuaVar.V;
                if (gtaVarArr != null) {
                    for (gta gtaVar : gtaVarArr) {
                        if (gtaVar != null) {
                            int paddingTop = gtaVar.h.getPaddingTop();
                            tra traVar2 = gtaVar.h;
                            int paddingLeft = traVar2.getPaddingLeft();
                            int U = kuaVar.U(gtaVar.y);
                            int paddingRight = gtaVar.h.getPaddingRight();
                            tra traVar3 = gtaVar.h;
                            int T = kuaVar.T(kuaVar.y0());
                            traVar3.i3 = T;
                            traVar2.setPadding(paddingLeft, U, paddingRight, T);
                            bm.K(gtaVar.h, new tqa(gtaVar, paddingTop - gtaVar.h.getPaddingTop(), objArr == true ? 1 : 0));
                        }
                    }
                    return;
                }
                return;
            case 1:
                kuaVar.setVisibleHeight(kuaVar.A1);
                return;
            case 2:
                dk.P(kuaVar.getContext(), kuaVar.h1, kuaVar.r1, new rqa(kuaVar));
                return;
            case 3:
                Bundle j = j47.j(2, TeXSymbolParser.TYPE_ATTR);
                j.putLong("dialog_id", -kuaVar.T0.id);
                bu6 bu6Var = new bu6(j, null);
                bu6Var.c = kuaVar.T0;
                kuaVar.h1.presentFragment(bu6Var);
                return;
            case 4:
                e eVar = kuaVar.h1;
                xnb D = xnb.D(eVar.getParentActivity(), eVar.getCurrentAccount());
                long j2 = kuaVar.Z0;
                String currentLang = kuaVar.K.getCurrentLang();
                D.w0 = j2;
                D.x0 = currentLang;
                D.R(null);
                D.w0 = j2;
                D.x0 = currentLang;
                return;
            case 5:
                kuaVar.K.f();
                return;
            case 6:
                lra lraVar = kuaVar.K;
                if (lraVar.d()) {
                    lraVar.h();
                    return;
                } else {
                    lraVar.f();
                    return;
                }
            case 7:
                lra lraVar2 = kuaVar.K;
                lraVar2.b(lraVar2.getCurrentLang());
                return;
            case 8:
                e eVar2 = kuaVar.h1;
                eVar2.getMessagesController().e5(false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", eVar2.getUserConfig().e());
                eVar2.presentFragment(new zv1(bundle), true);
                return;
            case 9:
                e eVar3 = kuaVar.h1;
                try {
                    uz6 mediaDataController = eVar3.getMediaDataController();
                    long e = eVar3.getUserConfig().e();
                    Pattern pattern = uz6.U1;
                    mediaDataController.A0(e, 0, null);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 10:
                e eVar4 = kuaVar.h1;
                TLRPC.User f = eVar4.getUserConfig().f();
                dk.r(eVar4, false, null, f, false, true, false, true, new n2a(kuaVar, f, (byte) 7));
                return;
            case 11:
                mra mraVar = kuaVar.L;
                mraVar.getClass();
                mraVar.i(new g49(mraVar, (byte) 1), null);
                return;
            case 12:
                kuaVar.L.setReordering(true);
                return;
            case 13:
                break;
            case 14:
                kuaVar.r1(false);
                dxa dxaVar = kuaVar.f;
                if (dxaVar != null) {
                    dxaVar.w(true);
                } else {
                    kuaVar.e.r(true);
                }
                kuaVar.Q0 = 0;
                return;
            default:
                kuaVar.j0();
                return;
        }
        while (true) {
            gta[] gtaVarArr2 = kuaVar.V;
            if (i >= gtaVarArr2.length) {
                kuaVar.G1();
                return;
            }
            gta gtaVar2 = gtaVarArr2[i];
            if (gtaVar2 != null && (traVar = gtaVar2.h) != null && traVar.g0()) {
                return;
            } else {
                i++;
            }
        }
    }
}
