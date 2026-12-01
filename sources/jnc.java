// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jnc extends xnc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ knc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jnc(knc kncVar, Context context) {
        super(context, null);
        this.b0 = kncVar;
        this.a0 = new Path();
    }

    @Override // xnc
    public final boolean d(MotionEvent motionEvent) {
        Object b0 = ((mm6) this.b0).b0();
        if (b0 instanceof lm6) {
            return ((lm6) b0).W(motionEvent, false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            this.a0.rewind();
            float O = gl.O(24.0f);
            RectF rectF = gl.P;
            rectF.set(0.0f, gl.m, getWidth(), getHeight());
            this.a0.addRoundRect(rectF, O, O, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.a0);
        }
        super.dispatchDraw(canvas);
        if (this.W) {
            canvas.restore();
        }
    }

    @Override // xnc
    public final boolean g(MotionEvent motionEvent) {
        Object b0 = ((mm6) this.b0).b0();
        if (b0 instanceof lm6) {
            return ((lm6) b0).W(motionEvent, true);
        }
        return false;
    }

    @Override // xnc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // xnc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // xnc
    public final void r(View view, View view2, int i, int i2) {
        this.b0.Y();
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

    @Override // xnc
    public final void t() {
        yk3 yk3Var;
        knc kncVar = this.b0;
        mm6 mm6Var = (mm6) kncVar;
        if (mm6Var.J != null) {
            mm6Var.t0(mm6Var.c.getCurrentPosition(), true);
            mm6Var.u0(false, 0.0f);
        }
        mm6Var.c0();
        jnc jncVar = mm6Var.c;
        if (jncVar != null) {
            int currentPosition = jncVar.getCurrentPosition();
            mm6Var.h0(true);
            if (currentPosition != 3) {
                mm6Var.a0(3);
            }
            Integer num = mm6Var.M;
            if (num != null && currentPosition == mm6Var.w && (yk3Var = mm6Var.N) != null) {
                yk3Var.P4(num.intValue());
                mm6Var.M = null;
            }
        }
        if (mm6Var.y) {
            mm6Var.y = false;
            gl.d3(new hm6(mm6Var, (byte) 6));
        }
        kncVar.Y();
    }

    @Override // xnc
    public final void v(boolean z) {
        knc kncVar = this.b0;
        mm6 mm6Var = (mm6) kncVar;
        boolean z2 = !z;
        if (mm6Var.J != null) {
            float positionAnimated = mm6Var.c.getPositionAnimated();
            mm6Var.u0(z2, positionAnimated);
            if (!z) {
                mm6Var.t0(Math.round(positionAnimated), true);
            }
        }
        mm6Var.i0();
        mm6Var.c0();
        mm6Var.b.invalidate();
        kncVar.Y();
        kncVar.checkSystemBarColors();
    }
}
