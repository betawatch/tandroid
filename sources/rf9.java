// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rf9 extends df9 {
    public final /* synthetic */ tf9 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf9(tf9 tf9Var, Activity activity, int i, qf9 qf9Var) {
        super(activity, i, qf9Var);
        this.Q = tf9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        tf9 tf9Var = this.Q;
        float min = Math.min(height, tf9Var.w - (getTranslationY() + getTop()));
        j44 j44Var = tf9Var.y;
        if (j44Var != null) {
            j44Var.K = min;
        }
        tf9Var.O = min;
        if (j44Var != null) {
            j44Var.b0 = tf9Var.s - j44Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tf9 tf9Var = this.Q;
        hg9 hg9Var = tf9Var.d;
        if (hg9Var == null || (hg9Var.p1 <= 0.5f && hg9Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            hg9 hg9Var2 = tf9Var.d;
            hg9Var2.p1 = 0.0f;
            hg9Var2.invalidate();
        }
        return true;
    }
}
