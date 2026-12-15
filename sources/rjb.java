// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class rjb extends akb {
    public final /* synthetic */ xjb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rjb(xjb xjbVar, Context context, cyb cybVar, ojb ojbVar) {
        super(context, cybVar, ojbVar);
        this.N = xjbVar;
    }

    @Override // akb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        xjb xjbVar = this.N;
        yb5 yb5Var = xjbVar.E;
        float y = getY();
        FrameLayout frameLayout = xjbVar.e;
        yb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        xjb xjbVar = this.N;
        yb5 yb5Var = xjbVar.E;
        float y = getY();
        FrameLayout frameLayout = xjbVar.e;
        yb5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
