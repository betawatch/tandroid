// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class aw1 extends tra {
    public boolean N0;
    public final /* synthetic */ bw1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.O0 = bw1Var;
        this.N0 = true;
    }

    @Override // tra
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = ol.M(4.0f) + getTextWidth();
            bw1 bw1Var = this.O0;
            bw1Var.V2 = M;
            NumberTextView numberTextView = bw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
