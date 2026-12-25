// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class msb extends vsb {
    public final /* synthetic */ ssb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msb(ssb ssbVar, Context context, z6c z6cVar, jsb jsbVar) {
        super(context, z6cVar, jsbVar);
        this.Q = ssbVar;
    }

    @Override // vsb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ssb ssbVar = this.Q;
        rh5 rh5Var = ssbVar.H;
        float y = getY();
        FrameLayout frameLayout = ssbVar.e;
        rh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ssb ssbVar = this.Q;
        rh5 rh5Var = ssbVar.H;
        float y = getY();
        FrameLayout frameLayout = ssbVar.e;
        rh5Var.setTranslationY((Math.min(cn.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
