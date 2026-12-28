// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rge extends ay3 {
    public final /* synthetic */ tge l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rge(tge tgeVar, Context context) {
        super(context);
        this.l2 = tgeVar;
    }

    @Override // rx3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        m74 m74Var = this.l2.M;
        if (m74Var == null || m74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // rx3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l2.m();
    }
}
