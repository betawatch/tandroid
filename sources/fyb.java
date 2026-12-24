// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fyb extends ox3 {
    public final /* synthetic */ hyb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyb(hyb hybVar, Context context) {
        super(context);
        this.i2 = hybVar;
    }

    @Override // ex3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        d74 d74Var = this.i2.J;
        if (d74Var == null || d74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ex3, android.widget.TextView, android.view.View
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
