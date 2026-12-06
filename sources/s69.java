// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s69 extends f69 {
    public final /* synthetic */ u69 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s69(u69 u69Var, Activity activity, int i, r69 r69Var) {
        super(activity, i, r69Var);
        this.N = u69Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight();
        u69 u69Var = this.N;
        float min = Math.min(height, u69Var.w - (getTranslationY() + getTop()));
        v04 v04Var = u69Var.y;
        if (v04Var != null) {
            v04Var.H = min;
        }
        u69Var.L = min;
        if (v04Var != null) {
            v04Var.V = u69Var.s - v04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u69 u69Var = this.N;
        i79 i79Var = u69Var.d;
        if (i79Var == null || (i79Var.m1 <= 0.5f && i79Var.l1 <= 0.5f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 1) {
            i79 i79Var2 = u69Var.d;
            i79Var2.m1 = 0.0f;
            i79Var2.invalidate();
        }
        return true;
    }
}
