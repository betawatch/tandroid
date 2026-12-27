// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bx extends HorizontalScrollView {
    public final /* synthetic */ zu5 a;
    public final /* synthetic */ dx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx(dx dxVar, Activity activity, zu5 zu5Var) {
        super(activity);
        this.b = dxVar;
        this.a = zu5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        dx dxVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        zu5 zu5Var = this.a;
        if (zu5Var.d != null) {
            zu5Var.d = null;
            zu5Var.f = null;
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
