// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ev extends HorizontalScrollView {
    public final /* synthetic */ al5 a;
    public final /* synthetic */ gv b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(gv gvVar, Activity activity, al5 al5Var) {
        super(activity);
        this.b = gvVar;
        this.a = al5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        gv gvVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        al5 al5Var = this.a;
        if (al5Var.d != null) {
            al5Var.d = null;
            al5Var.f = null;
        }
        gv gvVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = gvVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || gvVar2.n) {
            return;
        }
        dx dxVar = gvVar2.b;
        if (dxVar != null) {
            dxVar.I = i;
        }
        if (gvVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) gvVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != gvVar2 && (childAt instanceof gv) && (pageblockpreformatted = (gvVar = (gv) childAt).f) != null && pageblockpreformatted.diff) {
                    gvVar.n = true;
                    gvVar.d.scrollTo(i, 0);
                    gvVar.n = false;
                }
            }
        }
    }
}
