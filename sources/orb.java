// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class orb extends pw3 {
    public final /* synthetic */ qrb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public orb(qrb qrbVar, Context context) {
        super(context);
        this.i2 = qrbVar;
    }

    @Override // ew3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j64 j64Var = this.i2.J;
        if (j64Var == null || j64Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ew3, android.widget.TextView, android.view.View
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
