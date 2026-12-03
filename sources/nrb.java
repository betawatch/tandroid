// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nrb extends ow3 {
    public final /* synthetic */ prb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nrb(prb prbVar, Context context) {
        super(context);
        this.i2 = prbVar;
    }

    @Override // dw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i64 i64Var = this.i2.J;
        if (i64Var == null || i64Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dw3, android.widget.TextView, android.view.View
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
