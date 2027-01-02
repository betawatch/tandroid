// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cq1 implements View.OnClickListener {
    public final /* synthetic */ s67 a;
    public final /* synthetic */ a89 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ ku1 f;

    public cq1(ku1 ku1Var, s67 s67Var, a89 a89Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = ku1Var;
        this.a = s67Var;
        this.b = a89Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s67 s67Var = this.a;
        ArrayList arrayList = s67Var.b;
        ArrayList arrayList2 = s67Var.c;
        ku1 ku1Var = this.f;
        if (ku1Var.p9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof w8d) {
                    bundle.putLong("user_id", ((w8d) tLObject).id);
                } else if (tLObject instanceof jlb) {
                    bundle.putLong("chat_id", ((jlb) tLObject).id);
                }
                ku1Var.presentFragment(new ProfileActivity(bundle, null));
                ku1Var.T5(true);
                return;
            }
            return;
        }
        if (yda.Y0 > 0 && ku1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
            w31 t = new d41(r21.a(ku1Var.getParentActivity()), ku1Var.Na).t(pm.X2(md6.M0(2131748094, null)), null);
            ku1Var.G1 = t;
            t.j = 4000;
            t.j();
            yda.Q(yda.Y0 - 1);
        }
        a89 a89Var = this.b;
        a89Var.requestLayout();
        this.c.requestLayout();
        a89Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
