// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gya implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;

    public /* synthetic */ gya(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = a2bVar.getClosestTab();
                g76 K = g76.K(a2bVar.k1, view);
                K.Q = false;
                if (a2bVar.M(closestTab, new dw8(K, (byte) 18))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -cn.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                c5b c5bVar = a2bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c5bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (a2bVar.M(a2bVar.getClosestTab(), new zp8(a2bVar, (byte) 19))) {
                    c5bVar.U(null, null);
                    break;
                }
                break;
            case 2:
                a2bVar.E(true);
                break;
            case 3:
                if (a2bVar.h0.getAlpha() >= 0.1f) {
                    dza dzaVar = a2bVar.O;
                    if (dzaVar != null && dzaVar.h()) {
                        dzaVar.j();
                    }
                    gza gzaVar = a2bVar.P;
                    if (gzaVar != null && gzaVar.f) {
                        a2bVar.w1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = a2bVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                svb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
