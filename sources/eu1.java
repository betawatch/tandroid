// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eu1 extends dy1 {
    public final /* synthetic */ qx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(qx1 qx1Var, Context context) {
        super(context);
        this.d = qx1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        qx1 qx1Var = this.d;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            du1Var.invalidate();
        }
        if (getVisibility() != 8) {
            qx1Var.P7(true);
            FrameLayout frameLayout = qx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            qx1Var.W7();
            qx1Var.Y7();
            View view = qx1Var.fragmentView;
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
