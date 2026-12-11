// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;

    public /* synthetic */ dna(era eraVar, byte b) {
        this.a = b;
        this.b = eraVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        era eraVar = this.b;
        switch (b) {
            case 0:
                int closestTab = eraVar.getClosestTab();
                uz5 K = uz5.K(eraVar.y1, view);
                K.Q = false;
                if (eraVar.M(closestTab, new q79(K, (byte) 13))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -am.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                xta xtaVar = eraVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xtaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (eraVar.M(eraVar.getClosestTab(), new uj9(eraVar, (byte) 7))) {
                    xtaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                eraVar.F(true);
                break;
            case 3:
                if (eraVar.t0.getAlpha() >= 0.1f) {
                    aoa aoaVar = eraVar.b0;
                    if (aoaVar != null && aoaVar.h()) {
                        aoaVar.j();
                    }
                    doa doaVar = eraVar.c0;
                    if (doaVar != null && doaVar.f) {
                        eraVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = eraVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                bkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
