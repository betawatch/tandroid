// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class q89 extends d89 {
    public final /* synthetic */ s89 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q89(s89 s89Var, Activity activity, int i, p89 p89Var) {
        super(activity, i, p89Var);
        this.N = s89Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        s89 s89Var = this.N;
        float min = Math.min(height, s89Var.w - (getTranslationY() + getTop()));
        l14 l14Var = s89Var.y;
        if (l14Var != null) {
            l14Var.H = min;
        }
        s89Var.L = min;
        if (l14Var != null) {
            l14Var.V = s89Var.s - l14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s89 s89Var = this.N;
        g99 g99Var = s89Var.d;
        if (g99Var == null || (g99Var.m1 <= 0.5f && g99Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            g99 g99Var2 = s89Var.d;
            g99Var2.m1 = 0.0f;
            g99Var2.invalidate();
        }
        return true;
    }
}
