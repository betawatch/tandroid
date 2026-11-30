// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nt5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ bu5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt5(bu5 bu5Var, Context context) {
        super(context);
        this.d = bu5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        bu5 bu5Var = this.d;
        int M = (bu5Var.T1 - bu5Var.t0) - gl.M(8.0f);
        int M2 = gl.M(36.0f) + getMeasuredHeight();
        int i2 = bu5Var.t0;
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
            int i7 = bu5Var.t0;
            int i8 = i4 + i7;
            int i9 = gl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        bu5Var.s0.setBounds(0, i4, getMeasuredWidth(), gl.M(10.0f) + i5 + gl.n);
        bu5Var.s0.draw(canvas);
        if (f != 1.0f) {
            pqb.s0.setColor(pqb.w0(null, pqb.h5, false));
            float f2 = bu5Var.u0;
            float f3 = bu5Var.t0 + i4;
            float measuredWidth = getMeasuredWidth() - bu5Var.u0;
            float M3 = gl.M(24.0f) + bu5Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, gl.M(12.0f) * f, gl.M(12.0f) * f, pqb.s0);
        }
        if (i > 0) {
            pqb.s0.setColor(pqb.w0(null, pqb.h5, false));
            canvas.drawRect(bu5Var.u0, gl.m - i, getMeasuredWidth() - bu5Var.u0, gl.m, pqb.s0);
        }
        boolean z = i > gl.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(pqb.v0(pqb.h5, bu5Var.J0)) > 0.721f;
            boolean z3 = gl.B(pqb.v(pqb.v0(pqb.s8, bu5Var.J0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(bu5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            bu5 bu5Var = this.d;
            if (bu5Var.T1 != 0 && motionEvent.getY() < bu5Var.T1) {
                bu5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.J0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        bu5 bu5Var = this.d;
        bu5Var.U1 = true;
        int i3 = bu5Var.u0;
        setPadding(i3, gl.m, i3, 0);
        bu5Var.U1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.b = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d.U1) {
            return;
        }
        super.requestLayout();
    }
}
