// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class poa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;

    public /* synthetic */ poa(qsa qsaVar, byte b) {
        this.a = b;
        this.b = qsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qsa qsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = qsaVar.getClosestTab();
                s06 K = s06.K(qsaVar.y1, view);
                K.Q = false;
                if (qsaVar.M(closestTab, new iv8(K, (byte) 15))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -bm.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                iva ivaVar = qsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ivaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (qsaVar.M(qsaVar.getClosestTab(), new r89(qsaVar, (byte) 10))) {
                    ivaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                qsaVar.F(true);
                break;
            case 3:
                if (qsaVar.t0.getAlpha() >= 0.1f) {
                    lpa lpaVar = qsaVar.b0;
                    if (lpaVar != null && lpaVar.h()) {
                        lpaVar.j();
                    }
                    ppa ppaVar = qsaVar.c0;
                    if (ppaVar != null && ppaVar.f) {
                        qsaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = qsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ulb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
