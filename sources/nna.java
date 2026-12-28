// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;

    public /* synthetic */ nna(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.E(true);
                break;
            case 1:
                if (uqaVar.h0.getAlpha() >= 0.1f) {
                    loa loaVar = uqaVar.O;
                    if (loaVar != null && loaVar.h()) {
                        loaVar.j();
                    }
                    noa noaVar = uqaVar.P;
                    if (noaVar != null && noaVar.f) {
                        uqaVar.x1(true);
                        break;
                    }
                }
                break;
            case 2:
                e eVar = uqaVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                xjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            case 3:
                int closestTab = uqaVar.getClosestTab();
                g16 K = g16.K(uqaVar.k1, view);
                K.Q = false;
                if (uqaVar.M(closestTab, new ph8(K, (byte) 18))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -nm.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            default:
                tta ttaVar = uqaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ttaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (uqaVar.M(uqaVar.getClosestTab(), new toa(uqaVar))) {
                    ttaVar.U(null, null);
                    break;
                }
                break;
        }
    }
}
