// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class psc extends dtc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ qsc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psc(qsc qscVar, Context context) {
        super(context, null);
        this.b0 = qscVar;
        this.a0 = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = bm.O(24.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, bm.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override // dtc
    public final boolean f(MotionEvent motionEvent) {
        Object d0 = ((yp6) this.b0).d0();
        if (d0 instanceof xp6) {
            return ((xp6) d0).X(motionEvent, false);
        }
        return false;
    }

    @Override // dtc
    public final boolean g(MotionEvent motionEvent) {
        Object d0 = ((yp6) this.b0).d0();
        if (d0 instanceof xp6) {
            return ((xp6) d0).X(motionEvent, true);
        }
        return false;
    }

    @Override // dtc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // dtc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // dtc
    public final void s(View view, View view2, int i, int i2) {
        this.b0.a0();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setTabletLayout(boolean z) {
        if (this.W == z) {
            return;
        }
        this.W = z;
        invalidate();
    }

    @Override // dtc
    public final void t() {
        om3 om3Var;
        qsc qscVar = this.b0;
        yp6 yp6Var = (yp6) qscVar;
        if (yp6Var.J != null) {
            yp6Var.v0(yp6Var.c.getCurrentPosition(), true);
            yp6Var.w0(false, 0.0f);
        }
        yp6Var.e0();
        psc pscVar = yp6Var.c;
        if (pscVar != null) {
            int currentPosition = pscVar.getCurrentPosition();
            yp6Var.j0(true);
            if (currentPosition != 3) {
                yp6Var.c0(3);
            }
            Integer num = yp6Var.M;
            if (num != null && currentPosition == yp6Var.w && (om3Var = yp6Var.N) != null) {
                om3Var.R4(num.intValue());
                yp6Var.M = null;
            }
        }
        if (yp6Var.y) {
            yp6Var.y = false;
            bm.f3(new tp6(yp6Var, (byte) 7));
        }
        qscVar.a0();
    }

    @Override // dtc
    public final void w(boolean z) {
        qsc qscVar = this.b0;
        yp6 yp6Var = (yp6) qscVar;
        boolean z2 = !z;
        if (yp6Var.J != null) {
            float positionAnimated = yp6Var.c.getPositionAnimated();
            yp6Var.w0(z2, positionAnimated);
            if (!z) {
                yp6Var.v0(Math.round(positionAnimated), true);
            }
        }
        yp6Var.k0();
        yp6Var.e0();
        yp6Var.b.invalidate();
        qscVar.a0();
        qscVar.checkSystemBarColors();
    }
}
