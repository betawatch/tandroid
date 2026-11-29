// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ew extends HorizontalScrollView {
    public final /* synthetic */ rk5 a;
    public final /* synthetic */ gw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew(gw gwVar, Activity activity, rk5 rk5Var) {
        super(activity);
        this.b = gwVar;
        this.a = rk5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        gw gwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        rk5 rk5Var = this.a;
        if (rk5Var.d != null) {
            rk5Var.d = null;
            rk5Var.f = null;
        }
        gw gwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = gwVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || gwVar2.n) {
            return;
        }
        ey eyVar = gwVar2.b;
        if (eyVar != null) {
            eyVar.I = i;
        }
        if (gwVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) gwVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != gwVar2 && (childAt instanceof gw) && (pageblockpreformatted = (gwVar = (gw) childAt).f) != null && pageblockpreformatted.diff) {
                    gwVar.n = true;
                    gwVar.d.scrollTo(i, 0);
                    gwVar.n = false;
                }
            }
        }
    }
}
