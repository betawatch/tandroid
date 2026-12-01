// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class h49 extends u39 {
    public final /* synthetic */ j49 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h49(j49 j49Var, Activity activity, int i, g49 g49Var) {
        super(activity, i, g49Var);
        this.N = j49Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        j49 j49Var = this.N;
        float min = Math.min(height, j49Var.w - (getTranslationY() + getTop()));
        wz3 wz3Var = j49Var.y;
        if (wz3Var != null) {
            wz3Var.H = min;
        }
        j49Var.L = min;
        if (wz3Var != null) {
            wz3Var.V = j49Var.s - wz3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j49 j49Var = this.N;
        x49 x49Var = j49Var.d;
        if (x49Var == null || (x49Var.m1 <= 0.5f && x49Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            x49 x49Var2 = j49Var.d;
            x49Var2.m1 = 0.0f;
            x49Var2.invalidate();
        }
        return true;
    }
}
