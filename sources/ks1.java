// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ks1 implements View.OnClickListener {
    public final /* synthetic */ ri7 a;
    public final /* synthetic */ pn9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ qx1 f;

    public ks1(qx1 qx1Var, ri7 ri7Var, pn9 pn9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = qx1Var;
        this.a = ri7Var;
        this.b = pn9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ri7 ri7Var = this.a;
        ArrayList arrayList = ri7Var.b;
        ArrayList arrayList2 = ri7Var.c;
        qx1 qx1Var = this.f;
        if (qx1Var.p9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                } else if (tLObject instanceof TLRPC.Chat) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                }
                qx1Var.presentFragment(new ProfileActivity(bundle, null));
                qx1Var.T5(true);
                return;
            }
            return;
        }
        if (pwa.Y0 > 0 && qx1Var.q1.getKeyboardHeight() < an.M(20.0f)) {
            p51 t = new w51(i41.a(qx1Var.getParentActivity()), qx1Var.Na).t(an.X2(oo6.M0(2131748127, null)), null);
            qx1Var.G1 = t;
            t.j = 4000;
            t.j();
            pwa.Q(pwa.Y0 - 1);
        }
        pn9 pn9Var = this.b;
        pn9Var.requestLayout();
        this.c.requestLayout();
        pn9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
