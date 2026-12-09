// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ wz5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz5(wz5 wz5Var, Context context, iwb iwbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, iwbVar, context);
        this.U = wz5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        wz5 wz5Var = this.U;
        if (this == wz5Var.H && (i3 = wz5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
