// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uv5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ bw5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv5(bw5 bw5Var, Context context, wqb wqbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, wqbVar, context);
        this.U = bw5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        bw5 bw5Var = this.U;
        if (this == bw5Var.A && (i3 = bw5Var.d0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
