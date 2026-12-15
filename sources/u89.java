// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u89 extends h89 {
    public final /* synthetic */ w89 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u89(w89 w89Var, Activity activity, int i, t89 t89Var) {
        super(activity, i, t89Var);
        this.N = w89Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        w89 w89Var = this.N;
        float min = Math.min(height, w89Var.w - (getTranslationY() + getTop()));
        o14 o14Var = w89Var.y;
        if (o14Var != null) {
            o14Var.H = min;
        }
        w89Var.L = min;
        if (o14Var != null) {
            o14Var.V = w89Var.s - o14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w89 w89Var = this.N;
        k99 k99Var = w89Var.d;
        if (k99Var == null || (k99Var.m1 <= 0.5f && k99Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            k99 k99Var2 = w89Var.d;
            k99Var2.m1 = 0.0f;
            k99Var2.invalidate();
        }
        return true;
    }
}
