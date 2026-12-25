// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u4c extends f14 {
    public final /* synthetic */ w4c l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4c(w4c w4cVar, Context context) {
        super(context);
        this.l2 = w4cVar;
    }

    @Override // v04, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gb4 gb4Var = this.l2.M;
        if (gb4Var == null || gb4Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // v04, android.widget.TextView, android.view.View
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
