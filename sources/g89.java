// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g89 extends s79 {
    public final /* synthetic */ i89 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g89(i89 i89Var, Activity activity, int i, f89 f89Var) {
        super(activity, i, f89Var);
        this.Q = i89Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        i89 i89Var = this.Q;
        float min = Math.min(height, i89Var.w - (getTranslationY() + getTop()));
        g24 g24Var = i89Var.y;
        if (g24Var != null) {
            g24Var.K = min;
        }
        i89Var.O = min;
        if (g24Var != null) {
            g24Var.b0 = i89Var.s - g24Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i89 i89Var = this.Q;
        w89 w89Var = i89Var.d;
        if (w89Var == null || (w89Var.p1 <= 0.5f && w89Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            w89 w89Var2 = i89Var.d;
            w89Var2.p1 = 0.0f;
            w89Var2.invalidate();
        }
        return true;
    }
}
