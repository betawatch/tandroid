// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bv1 extends qoa {
    public boolean N0;
    public final /* synthetic */ cv1 O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.O0 = cv1Var;
        this.N0 = true;
    }

    @Override // qoa
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int M = gl.M(4.0f) + getTextWidth();
            cv1 cv1Var = this.O0;
            cv1Var.V2 = M;
            NumberTextView numberTextView = cv1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
