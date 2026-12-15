// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class soa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;

    public /* synthetic */ soa(tsa tsaVar, byte b) {
        this.a = b;
        this.b = tsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = tsaVar.getClosestTab();
                v06 K = v06.K(tsaVar.y1, view);
                K.Q = false;
                if (tsaVar.M(closestTab, new lv8(K, (byte) 15))) {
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
                lva lvaVar = tsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = lvaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (tsaVar.M(tsaVar.getClosestTab(), new u89(tsaVar, (byte) 10))) {
                    lvaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                tsaVar.F(true);
                break;
            case 3:
                if (tsaVar.t0.getAlpha() >= 0.1f) {
                    opa opaVar = tsaVar.b0;
                    if (opaVar != null && opaVar.h()) {
                        opaVar.j();
                    }
                    spa spaVar = tsaVar.c0;
                    if (spaVar != null && spaVar.f) {
                        tsaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = tsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                zlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
