// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tqb extends vv3 {
    public final /* synthetic */ vqb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqb(vqb vqbVar, Context context) {
        super(context);
        this.i2 = vqbVar;
    }

    @Override // kv3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.i2.J;
        if (o54Var == null || o54Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // kv3, android.widget.TextView, android.view.View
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
