// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fu1 extends ey1 {
    public final /* synthetic */ rx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(rx1 rx1Var, Context context) {
        super(context);
        this.d = rx1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        rx1 rx1Var = this.d;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            eu1Var.invalidate();
        }
        if (getVisibility() != 8) {
            rx1Var.P7(true);
            FrameLayout frameLayout = rx1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            rx1Var.W7();
            rx1Var.Y7();
            View view = rx1Var.fragmentView;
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
