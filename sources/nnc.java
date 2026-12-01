// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nnc extends boc {
    public boolean W;
    private final Path a0;
    public final /* synthetic */ onc b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnc(onc oncVar, Context context) {
        super(context, null);
        this.b0 = oncVar;
        this.a0 = new Path();
    }

    @Override // boc
    public final boolean d(MotionEvent motionEvent) {
        Object c0 = ((lm6) this.b0).c0();
        if (c0 instanceof km6) {
            return ((km6) c0).X(motionEvent, false);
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

    @Override // boc
    public final boolean g(MotionEvent motionEvent) {
        Object c0 = ((lm6) this.b0).c0();
        if (c0 instanceof km6) {
            return ((km6) c0).X(motionEvent, true);
        }
        return false;
    }

    @Override // boc
    public float getAvailableTranslationX() {
        return getMeasuredWidth();
    }

    @Override // boc
    public long getManualScrollDuration() {
        return 320L;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // boc
    public final void r(View view, View view2, int i, int i2) {
        this.b0.Z();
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

    @Override // boc
    public final void t() {
        yk3 yk3Var;
        onc oncVar = this.b0;
        lm6 lm6Var = (lm6) oncVar;
        if (lm6Var.J != null) {
            lm6Var.u0(lm6Var.c.getCurrentPosition(), true);
            lm6Var.v0(false, 0.0f);
        }
        lm6Var.d0();
        nnc nncVar = lm6Var.c;
        if (nncVar != null) {
            int currentPosition = nncVar.getCurrentPosition();
            lm6Var.i0(true);
            if (currentPosition != 3) {
                lm6Var.b0(3);
            }
            Integer num = lm6Var.M;
            if (num != null && currentPosition == lm6Var.w && (yk3Var = lm6Var.N) != null) {
                yk3Var.Q4(num.intValue());
                lm6Var.M = null;
            }
        }
        if (lm6Var.y) {
            lm6Var.y = false;
            gl.d3(new gm6(lm6Var, (byte) 6));
        }
        oncVar.Z();
    }

    @Override // boc
    public final void v(boolean z) {
        onc oncVar = this.b0;
        lm6 lm6Var = (lm6) oncVar;
        boolean z2 = !z;
        if (lm6Var.J != null) {
            float positionAnimated = lm6Var.c.getPositionAnimated();
            lm6Var.v0(z2, positionAnimated);
            if (!z) {
                lm6Var.u0(Math.round(positionAnimated), true);
            }
        }
        lm6Var.j0();
        lm6Var.d0();
        lm6Var.b.invalidate();
        oncVar.Z();
        oncVar.checkSystemBarColors();
    }
}
