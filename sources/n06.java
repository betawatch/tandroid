// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class n06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ v06 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n06(v06 v06Var, Context context, cyb cybVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, cybVar, context);
        this.U = v06Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        v06 v06Var = this.U;
        if (this == v06Var.H && (i3 = v06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
