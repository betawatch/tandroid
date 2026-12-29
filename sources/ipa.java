// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ipa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;

    public /* synthetic */ ipa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                nsaVar.E(true);
                break;
            case 1:
                if (nsaVar.h0.getAlpha() >= 0.1f) {
                    eqa eqaVar = nsaVar.O;
                    if (eqaVar != null && eqaVar.h()) {
                        eqaVar.j();
                    }
                    gqa gqaVar = nsaVar.P;
                    if (gqaVar != null && gqaVar.f) {
                        nsaVar.x1(true);
                        break;
                    }
                }
                break;
            case 2:
                e eVar = nsaVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                rlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            case 3:
                int closestTab = nsaVar.getClosestTab();
                h16 K = h16.K(nsaVar.k1, view);
                K.Q = false;
                if (nsaVar.M(closestTab, new hj8(K, (byte) 18))) {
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
                nva nvaVar = nsaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nvaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (nsaVar.M(nsaVar.getClosestTab(), new mqa(nsaVar))) {
                    nvaVar.V(null, null);
                    break;
                }
                break;
        }
    }
}
