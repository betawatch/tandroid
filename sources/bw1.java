// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class bw1 extends ura {
    public boolean N0;
    public final /* synthetic */ cw1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw1(cw1 cw1Var, Activity activity) {
        super(activity);
        this.O0 = cw1Var;
        this.N0 = true;
    }

    @Override // ura
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = pl.M(4.0f) + getTextWidth();
            cw1 cw1Var = this.O0;
            cw1Var.V2 = M;
            NumberTextView numberTextView = cw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
