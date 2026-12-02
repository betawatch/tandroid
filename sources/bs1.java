// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
            ov1Var.G7(true);
            FrameLayout frameLayout = ov1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            ov1Var.N7();
            ov1Var.P7();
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
