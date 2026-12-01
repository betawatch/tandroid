// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ax5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ hx5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(hx5 hx5Var, Context context, atb atbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, atbVar, context);
        this.U = hx5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        hx5 hx5Var = this.U;
        if (this == hx5Var.F && (i3 = hx5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
