// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class mjb extends vjb {
    public final /* synthetic */ sjb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(sjb sjbVar, Context context, yxb yxbVar, jjb jjbVar) {
        super(context, yxbVar, jjbVar);
        this.N = sjbVar;
    }

    @Override // vjb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        sjb sjbVar = this.N;
        ub5 ub5Var = sjbVar.E;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        ub5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        sjb sjbVar = this.N;
        ub5 ub5Var = sjbVar.E;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        ub5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
