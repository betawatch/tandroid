// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uvb extends mx3 {
    public final /* synthetic */ wvb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uvb(wvb wvbVar, Context context) {
        super(context);
        this.i2 = wvbVar;
    }

    @Override // bx3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        f74 f74Var = this.i2.J;
        if (f74Var == null || f74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bx3, android.widget.TextView, android.view.View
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
