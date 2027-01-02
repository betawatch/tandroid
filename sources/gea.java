// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gea implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;

    public /* synthetic */ gea(yga ygaVar, byte b) {
        this.a = b;
        this.b = ygaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yga ygaVar = this.b;
        switch (b) {
            case 0:
                ygaVar.E(true);
                break;
            case 1:
                if (ygaVar.h0.getAlpha() >= 0.1f) {
                    cfa cfaVar = ygaVar.O;
                    if (cfaVar != null && cfaVar.h()) {
                        cfaVar.j();
                    }
                    efa efaVar = ygaVar.P;
                    if (efaVar != null && efaVar.f) {
                        ygaVar.x1(true);
                        break;
                    }
                }
                break;
            case 2:
                e eVar = ygaVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                e9b.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            case 3:
                int closestTab = ygaVar.getClosestTab();
                uv5 K = uv5.K(ygaVar.k1, view);
                K.Q = false;
                if (ygaVar.M(closestTab, new vm7(K, (byte) 25))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -pm.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            default:
                zja zjaVar = ygaVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = zjaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (ygaVar.M(ygaVar.getClosestTab(), new jfa(ygaVar))) {
                    zjaVar.V(null, null);
                    break;
                }
                break;
        }
    }
}
