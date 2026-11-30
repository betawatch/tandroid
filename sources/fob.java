// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fob extends tu3 {
    public final /* synthetic */ hob i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fob(hob hobVar, Context context) {
        super(context);
        this.i2 = hobVar;
    }

    @Override // lu3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        p44 p44Var = this.i2.J;
        if (p44Var == null || p44Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // lu3, android.widget.TextView, android.view.View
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
