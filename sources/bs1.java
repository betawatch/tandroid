// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bs1 extends aw1 {
    public final /* synthetic */ ov1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs1(ov1 ov1Var, Context context) {
        super(context);
        this.d = ov1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ov1 ov1Var = this.d;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            as1Var.invalidate();
        }
        if (getVisibility() != 8) {
            ov1Var.F7(true);
            FrameLayout frameLayout = ov1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            ov1Var.M7();
            ov1Var.O7();
            View view = ov1Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        FrameLayout frameLayout;
        super.setVisibility(i);
        if (i != 8 || (frameLayout = this.d.R) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
