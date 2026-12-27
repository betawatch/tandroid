// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qx1 extends i5b {
    public boolean R0;
    public final /* synthetic */ rx1 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx1(rx1 rx1Var, Activity activity) {
        super(activity);
        this.S0 = rx1Var;
        this.R0 = true;
    }

    @Override // i5b
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = an.M(4.0f) + getTextWidth();
            rx1 rx1Var = this.S0;
            rx1Var.Z2 = M;
            NumberTextView numberTextView = rx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
