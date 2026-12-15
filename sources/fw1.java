// default package

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fw1 extends sva {
    public boolean O0;
    public final /* synthetic */ gw1 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw1(gw1 gw1Var, Activity activity) {
        super(activity);
        this.P0 = gw1Var;
        this.O0 = true;
    }

    @Override // sva
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            gw1 gw1Var = this.P0;
            gw1Var.V2 = M;
            NumberTextView numberTextView = gw1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}
