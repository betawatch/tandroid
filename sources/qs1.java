// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qs1 extends mw1 {
    public final /* synthetic */ zv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(zv1 zv1Var, Context context) {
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
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            ps1Var.invalidate();
        }
        if (getVisibility() != 8) {
            zv1Var.E7(true);
            FrameLayout frameLayout = zv1Var.S;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            zv1Var.L7();
            zv1Var.N7();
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
        if (i != 8 || (frameLayout = this.d.S) == null) {
            return;
        }
        frameLayout.setTranslationY(0.0f);
    }
}
