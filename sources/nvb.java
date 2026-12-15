// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nvb extends kx3 {
    public final /* synthetic */ pvb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nvb(pvb pvbVar, Context context) {
        super(context);
        this.i2 = pvbVar;
    }

    @Override // zw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d74 d74Var = this.i2.J;
        if (d74Var == null || d74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zw3, android.widget.TextView, android.view.View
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
