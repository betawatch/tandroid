// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qoa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;

    public /* synthetic */ qoa(rsa rsaVar, byte b) {
        this.a = b;
        this.b = rsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                int closestTab = rsaVar.getClosestTab();
                t06 K = t06.K(rsaVar.y1, view);
                K.Q = false;
                if (rsaVar.M(closestTab, new jv8(K, (byte) 15))) {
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
                jva jvaVar = rsaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jvaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (rsaVar.M(rsaVar.getClosestTab(), new s89(rsaVar, (byte) 10))) {
                    jvaVar.U(null, null);
                    break;
                }
                break;
            case 2:
                rsaVar.F(true);
                break;
            case 3:
                if (rsaVar.t0.getAlpha() >= 0.1f) {
                    mpa mpaVar = rsaVar.b0;
                    if (mpaVar != null && mpaVar.h()) {
                        mpaVar.j();
                    }
                    qpa qpaVar = rsaVar.c0;
                    if (qpaVar != null && qpaVar.f) {
                        rsaVar.v1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = rsaVar.y1;
                eVar.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                xlb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
