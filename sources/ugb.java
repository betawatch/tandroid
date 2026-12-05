// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ugb extends chb {
    public final /* synthetic */ ahb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ugb(ahb ahbVar, Context context, hvb hvbVar, rgb rgbVar) {
        super(context, hvbVar, rgbVar);
        this.N = ahbVar;
    }

    @Override // chb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ahb ahbVar = this.N;
        q95 q95Var = ahbVar.E;
        float y = getY();
        FrameLayout frameLayout = ahbVar.e;
        q95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ahb ahbVar = this.N;
        q95 q95Var = ahbVar.E;
        float y = getY();
        FrameLayout frameLayout = ahbVar.e;
        q95Var.setTranslationY((Math.min(pl.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
