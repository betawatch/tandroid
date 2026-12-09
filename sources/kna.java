// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ kna(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                int closestTab = kraVar.getClosestTab();
                wz5 K = wz5.K(kraVar.y1, view);
                K.Q = false;
                if (kraVar.M(closestTab, new sm9(K, (byte) 9))) {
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
                eua euaVar = kraVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = euaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (kraVar.M(kraVar.getClosestTab(), new dk9(kraVar, (byte) 7))) {
                    euaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                kraVar.F(true);
                break;
            case 3:
                if (kraVar.t0.getAlpha() >= 0.1f) {
                    goa goaVar = kraVar.b0;
                    if (goaVar != null && goaVar.h()) {
                        goaVar.j();
                    }
                    koa koaVar = kraVar.c0;
                    if (koaVar != null && koaVar.f) {
                        kraVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = kraVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                gkb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
