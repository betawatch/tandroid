// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ q06 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i06(q06 q06Var, Context context, rxb rxbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, rxbVar, context);
        this.U = q06Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        q06 q06Var = this.U;
        if (this == q06Var.H && (i3 = q06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
