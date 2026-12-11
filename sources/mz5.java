// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ uz5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz5(uz5 uz5Var, Context context, ewb ewbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, ewbVar, context);
        this.U = uz5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        uz5 uz5Var = this.U;
        if (this == uz5Var.H && (i3 = uz5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
