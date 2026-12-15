// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class l06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ t06 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l06(t06 t06Var, Context context, ayb aybVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, aybVar, context);
        this.U = t06Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        t06 t06Var = this.U;
        if (this == t06Var.H && (i3 = t06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
