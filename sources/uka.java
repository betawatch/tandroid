// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uka implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uoa b;

    public /* synthetic */ uka(uoa uoaVar, byte b) {
        this.a = b;
        this.b = uoaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uoa uoaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = uoaVar.getClosestTab();
                dy5 K = dy5.K(uoaVar.y1, view);
                K.O = false;
                if (uoaVar.M(closestTab, new yt8(K, (byte) 16))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -pl.M(52.0f));
                    } else {
                        K.j0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                ira iraVar = uoaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iraVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (uoaVar.M(uoaVar.getClosestTab(), new yc9(uoaVar, (byte) 8))) {
                    iraVar.U(null, null);
                    break;
                }
                break;
            case 2:
                uoaVar.F(true);
                break;
            case 3:
                if (uoaVar.t0.getAlpha() >= 0.1f) {
                    sla slaVar = uoaVar.b0;
                    if (slaVar != null && slaVar.h()) {
                        slaVar.j();
                    }
                    vla vlaVar = uoaVar.c0;
                    if (vlaVar != null && vlaVar.f) {
                        uoaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = uoaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                ohb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
