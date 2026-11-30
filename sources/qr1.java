// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qr1 extends ov1 {
    public final /* synthetic */ cv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(cv1 cv1Var, Context context) {
        super(context);
        this.d = cv1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cv1 cv1Var = this.d;
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            pr1Var.invalidate();
        }
        if (getVisibility() != 8) {
            cv1Var.G7(true);
            FrameLayout frameLayout = cv1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            cv1Var.N7();
            cv1Var.P7();
            View view = cv1Var.fragmentView;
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
