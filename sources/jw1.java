// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jw1 extends qua {
    public boolean O0;
    public final /* synthetic */ kw1 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw1(kw1 kw1Var, Activity activity) {
        super(activity);
        this.P0 = kw1Var;
        this.O0 = true;
    }

    @Override // qua
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            kw1 kw1Var = this.P0;
            kw1Var.V2 = M;
            NumberTextView numberTextView = kw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
