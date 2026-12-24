// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dx extends HorizontalScrollView {
    public final /* synthetic */ iv5 a;
    public final /* synthetic */ fx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx(fx fxVar, Activity activity, iv5 iv5Var) {
        super(activity);
        this.b = fxVar;
        this.a = iv5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        fx fxVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        iv5 iv5Var = this.a;
        if (iv5Var.d != null) {
            iv5Var.d = null;
            iv5Var.f = null;
        }
        fx fxVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = fxVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || fxVar2.n) {
            return;
        }
        dz dzVar = fxVar2.b;
        if (dzVar != null) {
            dzVar.L = i;
        }
        if (fxVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) fxVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != fxVar2 && (childAt instanceof fx) && (pageblockpreformatted = (fxVar = (fx) childAt).f) != null && pageblockpreformatted.diff) {
                    fxVar.n = true;
                    fxVar.d.scrollTo(i, 0);
                    fxVar.n = false;
                }
            }
        }
    }
}
