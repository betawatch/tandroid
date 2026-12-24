// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pqa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kua b;

    public /* synthetic */ pqa(kua kuaVar, byte b) {
        this.a = b;
        this.b = kuaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kua kuaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = kuaVar.getClosestTab();
                g16 K = g16.K(kuaVar.h1, view);
                K.Q = false;
                if (kuaVar.M(closestTab, new hm8(K, (byte) 18))) {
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
                kxa kxaVar = kuaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = kxaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (kuaVar.M(kuaVar.getClosestTab(), new k59(kuaVar, (byte) 11))) {
                    kxaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                kuaVar.E(true);
                break;
            case 3:
                if (kuaVar.e0.getAlpha() >= 0.1f) {
                    mra mraVar = kuaVar.L;
                    if (mraVar != null && mraVar.h()) {
                        mraVar.j();
                    }
                    pra praVar = kuaVar.M;
                    if (praVar != null && praVar.f) {
                        kuaVar.w1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = kuaVar.h1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xnb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
