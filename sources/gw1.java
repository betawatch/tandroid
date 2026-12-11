// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gw1 extends kua {
    public boolean O0;
    public final /* synthetic */ hw1 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw1(hw1 hw1Var, Activity activity) {
        super(activity);
        this.P0 = hw1Var;
        this.O0 = true;
    }

    @Override // kua
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = am.M(4.0f) + getTextWidth();
            hw1 hw1Var = this.P0;
            hw1Var.V2 = M;
            NumberTextView numberTextView = hw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
