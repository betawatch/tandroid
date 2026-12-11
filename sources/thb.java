// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class thb extends bib {
    public final /* synthetic */ zhb N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public thb(zhb zhbVar, Context context, ewb ewbVar, qhb qhbVar) {
        super(context, ewbVar, qhbVar);
        this.N = zhbVar;
    }

    @Override // bib
    public final void setContainerHeight(float f) {
        super.setContainerHeight(f);
        zhb zhbVar = this.N;
        ab5 ab5Var = zhbVar.E;
        float y = getY();
        FrameLayout frameLayout = zhbVar.e;
        ab5Var.setTranslationY((Math.min(am.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zhb zhbVar = this.N;
        ab5 ab5Var = zhbVar.E;
        float y = getY();
        FrameLayout frameLayout = zhbVar.e;
        ab5Var.setTranslationY((Math.min(am.M(150.0f), this.K) + (y - (frameLayout == null ? 0 : frameLayout.getPaddingTop()))) - 1.0f);
        if (frameLayout != null) {
            frameLayout.invalidate();
        }
    }
}
