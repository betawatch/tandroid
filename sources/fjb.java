// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fjb extends ojb {
    public final /* synthetic */ ljb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fjb(ljb ljbVar, Context context, rxb rxbVar, cjb cjbVar) {
        super(context, rxbVar, cjbVar);
        this.N = ljbVar;
    }

    @Override // ojb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        ljb ljbVar = this.N;
        sb5 sb5Var = ljbVar.E;
        float y = getY();
        FrameLayout frameLayout = ljbVar.e;
        sb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ljb ljbVar = this.N;
        sb5 sb5Var = ljbVar.E;
        float y = getY();
        FrameLayout frameLayout = ljbVar.e;
        sb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
