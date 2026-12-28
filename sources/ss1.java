// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ss1 extends kw1 {
    public final /* synthetic */ yv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(yv1 yv1Var, Context context) {
        super(context);
        this.d = yv1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yv1 yv1Var = this.d;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            rs1Var.invalidate();
        }
        if (getVisibility() != 8) {
            yv1Var.P7(true);
            FrameLayout frameLayout = yv1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            yv1Var.W7();
            yv1Var.Y7();
            View view = yv1Var.fragmentView;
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
