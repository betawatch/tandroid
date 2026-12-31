// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pse extends kw3 {
    public final /* synthetic */ rse l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pse(rse rseVar, Context context) {
        super(context);
        this.l2 = rseVar;
    }

    @Override // bw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.l2.M;
        if (o54Var == null || o54Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bw3, android.widget.TextView, android.view.View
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
