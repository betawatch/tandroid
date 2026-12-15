// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ s06 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k06(s06 s06Var, Context context, yxb yxbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, yxbVar, context);
        this.U = s06Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        s06 s06Var = this.U;
        if (this == s06Var.H && (i3 = s06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
