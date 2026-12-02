// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nv5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ cw5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv5(cw5 cw5Var, Context context) {
        super(context);
        this.d = cw5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        cw5 cw5Var = this.d;
        int M = (cw5Var.P1 - cw5Var.r0) - gl.M(8.0f);
        int M2 = gl.M(36.0f) + getMeasuredHeight();
        int i2 = cw5Var.r0;
        int i3 = gl.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / gl.m);
            } else {
                f = 1.0f;
            }
            int i7 = cw5Var.r0;
            int i8 = i4 + i7;
            int i9 = gl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        cw5Var.q0.setBounds(0, i4, getMeasuredWidth(), gl.M(10.0f) + i5 + gl.n);
        cw5Var.q0.draw(canvas);
        if (f != 1.0f) {
            etb.s0.setColor(etb.w0(null, etb.h5, false));
            float f2 = cw5Var.s0;
            float f3 = cw5Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - cw5Var.s0;
            float M3 = gl.M(24.0f) + cw5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, etb.s0);
        }
        if (i > 0) {
            etb.s0.setColor(etb.w0(null, etb.h5, false));
            canvas.drawRect(cw5Var.s0, gl.m - i, getMeasuredWidth() - cw5Var.s0, gl.m, etb.s0);
        }
        boolean z = i > gl.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(etb.v0(etb.h5, cw5Var.H0)) > 0.721f;
            boolean z3 = gl.B(etb.v(etb.v0(etb.s8, cw5Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(cw5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            cw5 cw5Var = this.d;
            if (cw5Var.P1 != 0 && motionEvent.getY() < cw5Var.P1) {
                cw5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.D0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        cw5 cw5Var = this.d;
        cw5Var.Q1 = true;
        int i3 = cw5Var.s0;
        setPadding(i3, gl.m, i3, 0);
        cw5Var.Q1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.b = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d.Q1) {
            return;
        }
        super.requestLayout();
    }
}
