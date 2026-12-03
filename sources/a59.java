// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a59 extends m49 {
    public final /* synthetic */ c59 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a59(c59 c59Var, Activity activity, int i, z49 z49Var) {
        super(activity, i, z49Var);
        this.N = c59Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        c59 c59Var = this.N;
        float min = Math.min(height, c59Var.w - (getTranslationY() + getTop()));
        r04 r04Var = c59Var.y;
        if (r04Var != null) {
            r04Var.H = min;
        }
        c59Var.L = min;
        if (r04Var != null) {
            r04Var.V = c59Var.s - r04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c59 c59Var = this.N;
        q59 q59Var = c59Var.d;
        if (q59Var == null || (q59Var.m1 <= 0.5f && q59Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            q59 q59Var2 = c59Var.d;
            q59Var2.m1 = 0.0f;
            q59Var2.invalidate();
        }
        return true;
    }
}
