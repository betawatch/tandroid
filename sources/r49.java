// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r49 extends d49 {
    public final /* synthetic */ t49 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r49(t49 t49Var, Activity activity, int i, q49 q49Var) {
        super(activity, i, q49Var);
        this.Q = t49Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        t49 t49Var = this.Q;
        float min = Math.min(height, t49Var.w - (getTranslationY() + getTop()));
        n04 n04Var = t49Var.y;
        if (n04Var != null) {
            n04Var.K = min;
        }
        t49Var.O = min;
        if (n04Var != null) {
            n04Var.b0 = t49Var.s - n04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t49 t49Var = this.Q;
        h59 h59Var = t49Var.d;
        if (h59Var == null || (h59Var.p1 <= 0.5f && h59Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            h59 h59Var2 = t49Var.d;
            h59Var2.p1 = 0.0f;
            h59Var2.invalidate();
        }
        return true;
    }
}
