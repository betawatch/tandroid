// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class roe extends fpe {
    public boolean c0;
    private final Path d0;
    public final /* synthetic */ soe e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public roe(soe soeVar, Context context) {
        super(context, null);
        this.e0 = soeVar;
        this.d0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.c0) {
            this.d0.rewind();
            float O = an.O(24.0f);
            RectF rectF = an.P;
            rectF.set(0.0f, an.m, getWidth(), getHeight());
            this.d0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.d0);
        }
        super.dispatchDraw(canvas);
        if (this.c0) {
            canvas.restore();
        }
    }

    @Override // fpe
    public final boolean g(MotionEvent motionEvent) {
        Object k0 = ((lw6) this.e0).k0();
        if (k0 instanceof kw6) {
            return ((kw6) k0).d0(motionEvent, false);
        }
        return false;
    }

    @Override // fpe
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // fpe
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // fpe
    public final boolean h(MotionEvent motionEvent) {
        Object k0 = ((lw6) this.e0).k0();
        if (k0 instanceof kw6) {
            return ((kw6) k0).d0(motionEvent, true);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // fpe
    public final void s(View view, View view2, int i, int i2) {
        this.e0.h0();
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

    @Override // fpe
    public final void t() {
        zp3 zp3Var;
        soe soeVar = this.e0;
        lw6 lw6Var = (lw6) soeVar;
        if (lw6Var.M != null) {
            lw6Var.C0(lw6Var.c.getCurrentPosition(), true);
            lw6Var.D0(false, 0.0f);
        }
        lw6Var.l0();
        roe roeVar = lw6Var.c;
        if (roeVar != null) {
            int currentPosition = roeVar.getCurrentPosition();
            lw6Var.q0(true);
            if (currentPosition != 3) {
                lw6Var.j0(3);
            }
            Integer num = lw6Var.P;
            if (num != null && currentPosition == lw6Var.w && (zp3Var = lw6Var.Q) != null) {
                zp3Var.Y4(num.intValue());
                lw6Var.P = null;
            }
        }
        if (lw6Var.y) {
            lw6Var.y = false;
            an.h3(new gw6(lw6Var, (byte) 7));
        }
        soeVar.h0();
    }

    @Override // fpe
    public final void v(boolean z) {
        soe soeVar = this.e0;
        lw6 lw6Var = (lw6) soeVar;
        boolean z2 = !z;
        if (lw6Var.M != null) {
            float positionAnimated = lw6Var.c.getPositionAnimated();
            lw6Var.D0(z2, positionAnimated);
            if (!z) {
                lw6Var.C0(Math.round(positionAnimated), true);
            }
        }
        lw6Var.r0();
        lw6Var.l0();
        lw6Var.b.invalidate();
        soeVar.h0();
        soeVar.checkSystemBarColors();
    }
}
