// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ky5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ sy5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky5(sy5 sy5Var, Context context, nvb nvbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, nvbVar, context);
        this.U = sy5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        sy5 sy5Var = this.U;
        if (this == sy5Var.H && (i3 = sy5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
