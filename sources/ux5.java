// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ux5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ by5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux5(by5 by5Var, Context context, rtb rtbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, rtbVar, context);
        this.U = by5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        by5 by5Var = this.U;
        if (this == by5Var.F && (i3 = by5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
