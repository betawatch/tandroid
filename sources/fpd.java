// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fpd extends c14 {
    public final /* synthetic */ hpd l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpd(hpd hpdVar, Context context) {
        super(context);
        this.l2 = hpdVar;
    }

    @Override // s04, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        cb4 cb4Var = this.l2.M;
        if (cb4Var == null || cb4Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // s04, android.widget.TextView, android.view.View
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
