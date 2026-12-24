// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mu1 extends ly1 {
    public final /* synthetic */ yx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(yx1 yx1Var, Context context) {
        super(context);
        this.d = yx1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        yx1 yx1Var = this.d;
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            lu1Var.invalidate();
        }
        if (getVisibility() != 8) {
            yx1Var.M7(true);
            FrameLayout frameLayout = yx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            yx1Var.T7();
            yx1Var.V7();
            View view = yx1Var.fragmentView;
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
