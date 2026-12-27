// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gg9 extends sf9 {
    public final /* synthetic */ ig9 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg9(ig9 ig9Var, Activity activity, int i, fg9 fg9Var) {
        super(activity, i, fg9Var);
        this.Q = ig9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        ig9 ig9Var = this.Q;
        float min = Math.min(height, ig9Var.w - (getTranslationY() + getTop()));
        j54 j54Var = ig9Var.y;
        if (j54Var != null) {
            j54Var.K = min;
        }
        ig9Var.O = min;
        if (j54Var != null) {
            j54Var.b0 = ig9Var.s - j54Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ig9 ig9Var = this.Q;
        wg9 wg9Var = ig9Var.d;
        if (wg9Var == null || (wg9Var.p1 <= 0.5f && wg9Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            wg9 wg9Var2 = ig9Var.d;
            wg9Var2.p1 = 0.0f;
            wg9Var2.invalidate();
        }
        return true;
    }
}
