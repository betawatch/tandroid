// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class npb extends wu3 {
    public final /* synthetic */ ppb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npb(ppb ppbVar, Context context) {
        super(context);
        this.i2 = ppbVar;
    }

    @Override // pu3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.i2.J;
        if (s44Var == null || s44Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pu3, android.widget.TextView, android.view.View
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
