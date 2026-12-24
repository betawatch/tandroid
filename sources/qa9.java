// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qa9 extends ea9 {
    public final /* synthetic */ sa9 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa9(sa9 sa9Var, Activity activity, int i, pa9 pa9Var) {
        super(activity, i, pa9Var);
        this.N = sa9Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        sa9 sa9Var = this.N;
        float min = Math.min(height, sa9Var.w - (getTranslationY() + getTop()));
        n14 n14Var = sa9Var.y;
        if (n14Var != null) {
            n14Var.H = min;
        }
        sa9Var.L = min;
        if (n14Var != null) {
            n14Var.V = sa9Var.s - n14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sa9 sa9Var = this.N;
        hb9 hb9Var = sa9Var.d;
        if (hb9Var == null || (hb9Var.m1 <= 0.5f && hb9Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            hb9 hb9Var2 = sa9Var.d;
            hb9Var2.m1 = 0.0f;
            hb9Var2.invalidate();
        }
        return true;
    }
}
