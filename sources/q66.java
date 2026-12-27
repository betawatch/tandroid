// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ y66 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q66(y66 y66Var, Context context, krd krdVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, krdVar, context);
        this.a0 = y66Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        y66 y66Var = this.a0;
        if (this == y66Var.H && (i3 = y66Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
