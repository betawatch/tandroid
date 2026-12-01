// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ov5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ dw5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov5(dw5 dw5Var, Context context) {
        super(context);
        this.d = dw5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        dw5 dw5Var = this.d;
        int M = (dw5Var.P1 - dw5Var.r0) - gl.M(8.0f);
        int M2 = gl.M(36.0f) + getMeasuredHeight();
        int i2 = dw5Var.r0;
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
            int i7 = dw5Var.r0;
            int i8 = i4 + i7;
            int i9 = gl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        dw5Var.q0.setBounds(0, i4, getMeasuredWidth(), gl.M(10.0f) + i5 + gl.n);
        dw5Var.q0.draw(canvas);
        if (f != 1.0f) {
            ctb.s0.setColor(ctb.w0(null, ctb.h5, false));
            float f2 = dw5Var.s0;
            float f3 = dw5Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - dw5Var.s0;
            float M3 = gl.M(24.0f) + dw5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, ctb.s0);
        }
        if (i > 0) {
            ctb.s0.setColor(ctb.w0(null, ctb.h5, false));
            canvas.drawRect(dw5Var.s0, gl.m - i, getMeasuredWidth() - dw5Var.s0, gl.m, ctb.s0);
        }
        boolean z = i > gl.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(ctb.v0(ctb.h5, dw5Var.H0)) > 0.721f;
            boolean z3 = gl.B(ctb.v(ctb.v0(ctb.s8, dw5Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(dw5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            dw5 dw5Var = this.d;
            if (dw5Var.P1 != 0 && motionEvent.getY() < dw5Var.P1) {
                dw5Var.dismiss();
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
        dw5 dw5Var = this.d;
        dw5Var.Q1 = true;
        int i3 = dw5Var.s0;
        setPadding(i3, gl.m, i3, 0);
        dw5Var.Q1 = false;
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
