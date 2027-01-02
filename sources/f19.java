// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f19 extends t09 {
    public final /* synthetic */ h19 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f19(h19 h19Var, Activity activity, int i, mq6 mq6Var) {
        super(activity, i, mq6Var);
        this.Q = h19Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        h19 h19Var = this.Q;
        float min = Math.min(height, h19Var.w - (getTranslationY() + getTop()));
        yy3 yy3Var = h19Var.y;
        if (yy3Var != null) {
            yy3Var.K = min;
        }
        h19Var.O = min;
        if (yy3Var != null) {
            yy3Var.b0 = h19Var.s - yy3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h19 h19Var = this.Q;
        v19 v19Var = h19Var.d;
        if (v19Var == null || (v19Var.p1 <= 0.5f && v19Var.o1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            v19 v19Var2 = h19Var.d;
            v19Var2.p1 = 0.0f;
            v19Var2.invalidate();
        }
        return true;
    }
}
