// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b6c extends h14 {
    public final /* synthetic */ d6c l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6c(d6c d6cVar, Context context) {
        super(context);
        this.l2 = d6cVar;
    }

    @Override // x04, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ib4 ib4Var = this.l2.M;
        if (ib4Var == null || ib4Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // x04, android.widget.TextView, android.view.View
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
