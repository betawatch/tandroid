// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bv1 extends xpa {
    public boolean N0;
    public final /* synthetic */ cv1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.O0 = cv1Var;
        this.N0 = true;
    }

    @Override // xpa
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = hl.M(4.0f) + getTextWidth();
            cv1 cv1Var = this.O0;
            cv1Var.V2 = M;
            NumberTextView numberTextView = cv1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
