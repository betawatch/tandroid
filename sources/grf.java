// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class grf extends urf {
    public boolean c0;
    private final Path d0;
    public final /* synthetic */ hrf e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grf(hrf hrfVar, Context context) {
        super(context, null);
        this.e0 = hrfVar;
        this.d0 = new Path();
    }

    @Override // urf
    public final boolean d(MotionEvent motionEvent) {
        Object j0 = ((hn6) this.e0).j0();
        if (j0 instanceof gn6) {
            return ((gn6) j0).c0(motionEvent, false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = pm.O(24.0f);
            RectF rectF = pm.P;
            rectF.set(0.0f, pm.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override // urf
    public final boolean f(MotionEvent motionEvent) {
        Object j0 = ((hn6) this.e0).j0();
        if (j0 instanceof gn6) {
            return ((gn6) j0).c0(motionEvent, true);
        }
        return false;
    }

    @Override // urf
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // urf
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // urf
    public final void r(View view, View view2, int i, int i2) {
        this.e0.e0();
    }

    @Override // urf
    public final void s() {
        jl3 jl3Var;
        hrf hrfVar = this.e0;
        hn6 hn6Var = (hn6) hrfVar;
        if (hn6Var.M != null) {
            hn6Var.B0(hn6Var.c.getCurrentPosition(), true);
            hn6Var.C0(false, 0.0f);
        }
        hn6Var.k0();
        grf grfVar = hn6Var.c;
        if (grfVar != null) {
            int currentPosition = grfVar.getCurrentPosition();
            hn6Var.p0(true);
            if (currentPosition != 3) {
                hn6Var.i0(3);
            }
            Integer num = hn6Var.P;
            if (num != null && currentPosition == hn6Var.w && (jl3Var = hn6Var.Q) != null) {
                jl3Var.Y4(num.intValue());
                hn6Var.P = null;
            }
        }
        if (hn6Var.y) {
            hn6Var.y = false;
            pm.h3(new cn6(hn6Var, (byte) 7));
        }
        hrfVar.e0();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override // urf
    public final void u(boolean z) {
        hrf hrfVar = this.e0;
        hn6 hn6Var = (hn6) hrfVar;
        boolean z2 = !z;
        if (hn6Var.M != null) {
            float positionAnimated = hn6Var.c.getPositionAnimated();
            hn6Var.C0(z2, positionAnimated);
            if (!z) {
                hn6Var.B0(Math.round(positionAnimated), true);
            }
        }
        hn6Var.q0();
        hn6Var.k0();
        hn6Var.b.invalidate();
        hrfVar.e0();
        hrfVar.checkSystemBarColors();
    }
}
