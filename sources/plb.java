// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class plb extends ylb {
    public final /* synthetic */ vlb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public plb(vlb vlbVar, Context context, k0c k0cVar, mlb mlbVar) {
        super(context, k0cVar, mlbVar);
        this.N = vlbVar;
    }

    @Override // ylb
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        vlb vlbVar = this.N;
        ec5 ec5Var = vlbVar.E;
        float y = getY();
        FrameLayout frameLayout = vlbVar.e;
        ec5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        vlb vlbVar = this.N;
        ec5 ec5Var = vlbVar.E;
        float y = getY();
        FrameLayout frameLayout = vlbVar.e;
        ec5Var.setTranslationY((Math.min(bm.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
