// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class kcb extends tcb {
    public final /* synthetic */ rcb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kcb(rcb rcbVar, Context context, wqb wqbVar, hcb hcbVar) {
        super(context, wqbVar, hcbVar);
        this.N = rcbVar;
    }

    @Override // tcb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        rcb rcbVar = this.N;
        h75 h75Var = rcbVar.E;
        float y = getY();
        FrameLayout frameLayout = rcbVar.e;
        h75Var.setTranslationY((Math.min(hm.L(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rcb rcbVar = this.N;
        h75 h75Var = rcbVar.E;
        float y = getY();
        FrameLayout frameLayout = rcbVar.e;
        h75Var.setTranslationY((Math.min(hm.L(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
