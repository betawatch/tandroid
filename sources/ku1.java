// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ku1 extends jy1 {
    public final /* synthetic */ wx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(wx1 wx1Var, Context context) {
        super(context);
        this.d = wx1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        wx1 wx1Var = this.d;
        ju1 ju1Var = wx1Var.e0;
        if (ju1Var != null) {
            ju1Var.invalidate();
        }
        if (getVisibility() != 8) {
            wx1Var.M7(true);
            FrameLayout frameLayout = wx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            wx1Var.T7();
            wx1Var.V7();
            View view = wx1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i != 8 || (frameLayout = this.d.V) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
