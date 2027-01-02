// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class use extends av3 {
    public final /* synthetic */ wse l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public use(wse wseVar, Context context) {
        super(context);
        this.l2 = wseVar;
    }

    @Override // su3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x34 x34Var = this.l2.M;
        if (x34Var == null || x34Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // su3, android.widget.TextView, android.view.View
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
