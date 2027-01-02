// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qr1 extends wu1 {
    public final /* synthetic */ ku1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(ku1 ku1Var, Context context) {
        super(context);
        this.d = ku1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        ku1 ku1Var = this.d;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            pr1Var.invalidate();
        }
        if (getVisibility() != 8) {
            ku1Var.P7(true);
            FrameLayout frameLayout = ku1Var.V;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            ku1Var.W7();
            ku1Var.Y7();
            View view = ku1Var.fragmentView;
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
