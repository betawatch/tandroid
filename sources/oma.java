// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;

    public /* synthetic */ oma(oqa oqaVar, byte b) {
        this.a = b;
        this.b = oqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oqa oqaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = oqaVar.getClosestTab();
                sy5 K = sy5.K(oqaVar.y1, view);
                K.Q = false;
                if (oqaVar.M(closestTab, new cp8(K, (byte) 16))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -ul.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                hta htaVar = oqaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = htaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (oqaVar.M(oqaVar.getClosestTab(), new sg9(oqaVar, (byte) 8))) {
                    htaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                oqaVar.F(true);
                break;
            case 3:
                if (oqaVar.t0.getAlpha() >= 0.1f) {
                    mna mnaVar = oqaVar.b0;
                    if (mnaVar != null && mnaVar.h()) {
                        mnaVar.j();
                    }
                    pna pnaVar = oqaVar.c0;
                    if (pnaVar != null && pnaVar.f) {
                        oqaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = oqaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                kjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
