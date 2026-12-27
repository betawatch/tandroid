// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class px1 extends j4b {
    public boolean R0;
    public final /* synthetic */ qx1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px1(qx1 qx1Var, Activity activity) {
        super(activity);
        this.S0 = qx1Var;
        this.R0 = true;
    }

    @Override // j4b
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = an.M(4.0f) + getTextWidth();
            qx1 qx1Var = this.S0;
            qx1Var.Z2 = M;
            NumberTextView numberTextView = qx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
