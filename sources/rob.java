// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rob extends rv3 {
    public final /* synthetic */ tob i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rob(tob tobVar, Context context) {
        super(context);
        this.i2 = tobVar;
    }

    @Override // kv3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l54 l54Var = this.i2.J;
        if (l54Var == null || l54Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // kv3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
