// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class nv1 extends era {
    public boolean N0;
    public final /* synthetic */ ov1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.O0 = ov1Var;
        this.N0 = true;
    }

    @Override // era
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
