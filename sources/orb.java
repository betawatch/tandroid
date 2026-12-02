// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class orb extends ow3 {
    public final /* synthetic */ qrb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public orb(qrb qrbVar, Context context) {
        super(context);
        this.i2 = qrbVar;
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
