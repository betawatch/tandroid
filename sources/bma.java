// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bma implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqa b;

    public /* synthetic */ bma(bqa bqaVar, byte b) {
        this.a = b;
        this.b = bqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = bqaVar.getClosestTab();
                ny5 K = ny5.K(bqaVar.y1, view);
                K.P = false;
                if (bqaVar.M(closestTab, new vp8(K, (byte) 17))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -pl.M(52.0f));
                    } else {
                        K.p0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                usa usaVar = bqaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = usaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (bqaVar.M(bqaVar.getClosestTab(), new mc9(bqaVar, (byte) 9))) {
                    usaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                bqaVar.F(true);
                break;
            case 3:
                if (bqaVar.t0.getAlpha() >= 0.1f) {
                    ana anaVar = bqaVar.b0;
                    if (anaVar != null && anaVar.h()) {
                        anaVar.j();
                    }
                    dna dnaVar = bqaVar.c0;
                    if (dnaVar != null && dnaVar.f) {
                        bqaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = bqaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                bjb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
