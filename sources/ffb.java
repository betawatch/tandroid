// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ffb extends ofb {
    public final /* synthetic */ mfb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ffb(mfb mfbVar, Context context, rtb rtbVar, cfb cfbVar) {
        super(context, rtbVar, cfbVar);
        this.N = mfbVar;
    }

    @Override // ofb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        mfb mfbVar = this.N;
        g95 g95Var = mfbVar.E;
        float y = getY();
        FrameLayout frameLayout = mfbVar.e;
        g95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        mfb mfbVar = this.N;
        g95 g95Var = mfbVar.E;
        float y = getY();
        FrameLayout frameLayout = mfbVar.e;
        g95Var.setTranslationY((Math.min(ol.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
