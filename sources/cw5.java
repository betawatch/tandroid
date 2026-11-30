// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cw5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ jw5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw5(jw5 jw5Var, Context context, trb trbVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, trbVar, context);
        this.U = jw5Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        jw5 jw5Var = this.U;
        if (this == jw5Var.F && (i3 = jw5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
