// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dv extends HorizontalScrollView {
    public final /* synthetic */ xl5 a;
    public final /* synthetic */ fv b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv(fv fvVar, Activity activity, xl5 xl5Var) {
        super(activity);
        this.b = fvVar;
        this.a = xl5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        fv fvVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        xl5 xl5Var = this.a;
        if (xl5Var.d != null) {
            xl5Var.d = null;
            xl5Var.f = null;
        }
        fv fvVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = fvVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || fvVar2.n) {
            return;
        }
        cx cxVar = fvVar2.b;
        if (cxVar != null) {
            cxVar.I = i;
        }
        if (fvVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) fvVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != fvVar2 && (childAt instanceof fv) && (pageblockpreformatted = (fvVar = (fv) childAt).f) != null && pageblockpreformatted.diff) {
                    fvVar.n = true;
                    fvVar.d.scrollTo(i, 0);
                    fvVar.n = false;
                }
            }
        }
    }
}
