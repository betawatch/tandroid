// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class mjb extends ujb {
    public final /* synthetic */ sjb Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(sjb sjbVar, Context context, ule uleVar, jjb jjbVar) {
        super(context, uleVar, jjbVar);
        this.Q = sjbVar;
    }

    @Override // ujb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        sjb sjbVar = this.Q;
        kd5 kd5Var = sjbVar.H;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        kd5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        sjb sjbVar = this.Q;
        kd5 kd5Var = sjbVar.H;
        float y = getY();
        FrameLayout frameLayout = sjbVar.e;
        kd5Var.setTranslationY((Math.min(nm.M(150.0f), this.N) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
