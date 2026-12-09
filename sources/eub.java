// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class eub extends yw3 {
    public final /* synthetic */ gub i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eub(gub gubVar, Context context) {
        super(context);
        this.i2 = gubVar;
    }

    @Override // ow3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        q64 q64Var = this.i2.J;
        if (q64Var == null || q64Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ow3, android.widget.TextView, android.view.View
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
