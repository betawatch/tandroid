// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j69 extends w59 {
    public final /* synthetic */ l69 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j69(l69 l69Var, Activity activity, int i, i69 i69Var) {
        super(activity, i, i69Var);
        this.N = l69Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        l69 l69Var = this.N;
        float min = Math.min(height, l69Var.w - (getTranslationY() + getTop()));
        r04 r04Var = l69Var.y;
        if (r04Var != null) {
            r04Var.H = min;
        }
        l69Var.L = min;
        if (r04Var != null) {
            r04Var.V = l69Var.s - r04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l69 l69Var = this.N;
        z69 z69Var = l69Var.d;
        if (z69Var == null || (z69Var.m1 <= 0.5f && z69Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            z69 z69Var2 = l69Var.d;
            z69Var2.m1 = 0.0f;
            z69Var2.invalidate();
        }
        return true;
    }
}
