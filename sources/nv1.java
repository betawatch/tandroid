// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nv1 extends dra {
    public boolean N0;
    public final /* synthetic */ ov1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.O0 = ov1Var;
        this.N0 = true;
    }

    @Override // dra
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = gl.M(4.0f) + getTextWidth();
            ov1 ov1Var = this.O0;
            ov1Var.V2 = M;
            NumberTextView numberTextView = ov1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
