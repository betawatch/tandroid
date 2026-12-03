// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ps1 extends ow1 {
    public final /* synthetic */ cw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(cw1 cw1Var, Context context) {
        super(context);
        this.d = cw1Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cw1 cw1Var = this.d;
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            os1Var.invalidate();
        }
        if (getVisibility() != 8) {
            cw1Var.G7(true);
            FrameLayout frameLayout = cw1Var.R;
            if (frameLayout != null) {
                frameLayout.setTranslationY(f);
            }
            cw1Var.N7();
            cw1Var.P7();
            View view = cw1Var.fragmentView;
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
