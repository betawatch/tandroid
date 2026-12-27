// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bx extends HorizontalScrollView {
    public final /* synthetic */ xu5 a;
    public final /* synthetic */ dx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(dx dxVar, Activity activity, xu5 xu5Var) {
        super(activity);
        this.b = dxVar;
        this.a = xu5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        dx dxVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        xu5 xu5Var = this.a;
        if (xu5Var.d != null) {
            xu5Var.d = null;
            xu5Var.f = null;
        }
        dx dxVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = dxVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || dxVar2.n) {
            return;
        }
        bz bzVar = dxVar2.b;
        if (bzVar != null) {
            bzVar.L = i;
        }
        if (dxVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) dxVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != dxVar2 && (childAt instanceof dx) && (pageblockpreformatted = (dxVar = (dx) childAt).f) != null && pageblockpreformatted.diff) {
                    dxVar.n = true;
                    dxVar.d.scrollTo(i, 0);
                    dxVar.n = false;
                }
            }
        }
    }
}
