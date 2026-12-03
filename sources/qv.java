// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qv extends HorizontalScrollView {
    public final /* synthetic */ sm5 a;
    public final /* synthetic */ sv b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(sv svVar, Activity activity, sm5 sm5Var) {
        super(activity);
        this.b = svVar;
        this.a = sm5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        sv svVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        sm5 sm5Var = this.a;
        if (sm5Var.d != null) {
            sm5Var.d = null;
            sm5Var.f = null;
        }
        sv svVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = svVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || svVar2.n) {
            return;
        }
        px pxVar = svVar2.b;
        if (pxVar != null) {
            pxVar.I = i;
        }
        if (svVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) svVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != svVar2 && (childAt instanceof sv) && (pageblockpreformatted = (svVar = (sv) childAt).f) != null && pageblockpreformatted.diff) {
                    svVar.n = true;
                    svVar.d.scrollTo(i, 0);
                    svVar.n = false;
                }
            }
        }
    }
}
