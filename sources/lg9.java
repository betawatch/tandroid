// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lg9 extends xf9 {
    public final /* synthetic */ ng9 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg9(ng9 ng9Var, Activity activity, int i, kg9 kg9Var) {
        super(activity, i, kg9Var);
        this.Q = ng9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        ng9 ng9Var = this.Q;
        float min = Math.min(height, ng9Var.w - (getTranslationY() + getTop()));
        o54 o54Var = ng9Var.y;
        if (o54Var != null) {
            o54Var.K = min;
        }
        ng9Var.O = min;
        if (o54Var != null) {
            o54Var.b0 = ng9Var.s - o54Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ng9 ng9Var = this.Q;
        bh9 bh9Var = ng9Var.d;
        if (bh9Var == null || (bh9Var.p1 <= 0.5f && bh9Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            bh9 bh9Var2 = ng9Var.d;
            bh9Var2.p1 = 0.0f;
            bh9Var2.invalidate();
        }
        return true;
    }
}
