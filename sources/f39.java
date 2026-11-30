// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f39 extends r29 {
    public final /* synthetic */ h39 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f39(h39 h39Var, Activity activity, int i, e39 e39Var) {
        super(activity, i, e39Var);
        this.N = h39Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        h39 h39Var = this.N;
        float min = Math.min(height, h39Var.w - (getTranslationY() + getTop()));
        zy3 zy3Var = h39Var.y;
        if (zy3Var != null) {
            zy3Var.H = min;
        }
        h39Var.L = min;
        if (zy3Var != null) {
            zy3Var.V = h39Var.s - zy3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h39 h39Var = this.N;
        v39 v39Var = h39Var.d;
        if (v39Var == null || (v39Var.m1 <= 0.5f && v39Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            v39 v39Var2 = h39Var.d;
            v39Var2.m1 = 0.0f;
            v39Var2.invalidate();
        }
        return true;
    }
}
