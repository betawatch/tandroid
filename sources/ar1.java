// default package

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ar1 implements View.OnClickListener {
    public final /* synthetic */ ec7 a;
    public final /* synthetic */ kf9 b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final /* synthetic */ int[] e;
    public final /* synthetic */ yv1 f;

    public ar1(yv1 yv1Var, ec7 ec7Var, kf9 kf9Var, LinearLayout linearLayout, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.f = yv1Var;
        this.a = ec7Var;
        this.b = kf9Var;
        this.c = linearLayout;
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.e = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ec7 ec7Var = this.a;
        ArrayList arrayList = ec7Var.b;
        ArrayList arrayList2 = ec7Var.c;
        yv1 yv1Var = this.f;
        if (yv1Var.p9 == null || arrayList2.isEmpty()) {
            return;
        }
        if (arrayList2.size() == 1 && (arrayList.size() <= 0 || ((Integer) arrayList.get(0)).intValue() <= 0)) {
            TLObject tLObject = (TLObject) arrayList2.get(0);
            if (tLObject != null) {
                Bundle bundle = new Bundle();
                if (tLObject instanceof qzc) {
                    bundle.putLong("user_id", ((qzc) tLObject).id);
                } else if (tLObject instanceof tub) {
                    bundle.putLong("chat_id", ((tub) tLObject).id);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                yv1Var.T5(true);
                return;
            }
            return;
        }
        if (fna.Y0 > 0 && yv1Var.q1.getKeyboardHeight() < nm.M(20.0f)) {
            n41 t = new u41(h31.a(yv1Var.getParentActivity()), yv1Var.Na).t(nm.X2(ki6.M0(2131748127, null)), null);
            yv1Var.G1 = t;
            t.j = 4000;
            t.j();
            fna.Q(fna.Y0 - 1);
        }
        kf9 kf9Var = this.b;
        kf9Var.requestLayout();
        this.c.requestLayout();
        kf9Var.getAdapter().f();
        this.d.getSwipeBack().e(this.e[0]);
    }
}
