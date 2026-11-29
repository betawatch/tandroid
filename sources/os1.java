// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class os1 extends lw1 {
    public final /* synthetic */ zv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(zv1 zv1Var, Context context) {
        super(context);
        this.d = zv1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zv1 zv1Var = this.d;
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            ns1Var.invalidate();
        }
        if (getVisibility() != 8) {
            zv1Var.H7(true);
            FrameLayout frameLayout = zv1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            zv1Var.O7();
            zv1Var.Q7();
            View view = zv1Var.fragmentView;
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
