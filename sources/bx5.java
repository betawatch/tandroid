// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ ix5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bx5(ix5 ix5Var, Context context, ysb ysbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, ysbVar, context);
        this.U = ix5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ix5 ix5Var = this.U;
        if (this == ix5Var.F && (i3 = ix5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
