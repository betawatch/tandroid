// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jq1 implements View.OnClickListener {
    public final /* synthetic */ g97 a;
    public final /* synthetic */ rb9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ wu1 f;

    public jq1(wu1 wu1Var, g97 g97Var, rb9 rb9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = wu1Var;
        this.a = g97Var;
        this.b = rb9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g97 g97Var = this.a;
        ArrayList arrayList = g97Var.b;
        ArrayList arrayList2 = g97Var.c;
        wu1 wu1Var = this.f;
        if (wu1Var.p9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof s8d) {
                    bundle.putLong("user_id", ((s8d) tLObject).id);
                } else if (tLObject instanceof iqb) {
                    bundle.putLong("chat_id", ((iqb) tLObject).id);
                }
                wu1Var.presentFragment(new ProfileActivity(bundle, null));
                wu1Var.T5(true);
                return;
            }
            return;
        }
        if (oia.Y0 > 0 && wu1Var.q1.getKeyboardHeight() < pm.M(20.0f)) {
            c41 t = new j41(w21.a(wu1Var.getParentActivity()), wu1Var.Na).t(pm.X2(rf6.M0(2131748094, null)), null);
            wu1Var.G1 = t;
            t.j = 4000;
            t.j();
            oia.Q(oia.Y0 - 1);
        }
        rb9 rb9Var = this.b;
        rb9Var.requestLayout();
        this.c.requestLayout();
        rb9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
