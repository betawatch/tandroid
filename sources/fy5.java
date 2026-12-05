// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fy5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ ny5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy5(ny5 ny5Var, Context context, hvb hvbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, hvbVar, context);
        this.U = ny5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ny5 ny5Var = this.U;
        if (this == ny5Var.G && (i3 = ny5Var.o0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
