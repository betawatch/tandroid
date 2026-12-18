// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q56 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final /* synthetic */ y56 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q56(y56 y56Var, Context context, f6c f6cVar, int i) {
        super(R.drawable.popup_fixed_alert4, i, f6cVar, context);
        this.a0 = y56Var;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        y56 y56Var = this.a0;
        if (this == y56Var.H && (i3 = y56Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
