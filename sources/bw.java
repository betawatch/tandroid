// default package

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bw extends HorizontalScrollView {
    public final /* synthetic */ ko5 a;
    public final /* synthetic */ dw b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw(dw dwVar, Activity activity, ko5 ko5Var) {
        super(activity);
        this.b = dwVar;
        this.a = ko5Var;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        dw dwVar;
        TL_iv.pageBlockPreformatted pageblockpreformatted;
        super.onScrollChanged(i, i2, i3, i4);
        ko5 ko5Var = this.a;
        if (ko5Var.d != null) {
            ko5Var.d = null;
            ko5Var.f = null;
        }
        dw dwVar2 = this.b;
        TL_iv.pageBlockPreformatted pageblockpreformatted2 = dwVar2.f;
        if (pageblockpreformatted2 == null || !pageblockpreformatted2.diff || dwVar2.n) {
            return;
        }
        ay ayVar = dwVar2.b;
        if (ayVar != null) {
            ayVar.I = i;
        }
        if (dwVar2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) dwVar2.getParent();
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt != dwVar2 && (childAt instanceof dw) && (pageblockpreformatted = (dwVar = (dw) childAt).f) != null && pageblockpreformatted.diff) {
                    dwVar.n = true;
                    dwVar.d.scrollTo(i, 0);
                    dwVar.n = false;
                }
            }
        }
    }
}
