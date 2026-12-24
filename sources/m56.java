// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m56 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ a66 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m56(a66 a66Var, Context context) {
        super(context);
        this.d = a66Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        a66 a66Var = this.d;
        int M = (a66Var.S1 - a66Var.u0) - cn.M(8.0f);
        int M2 = cn.M(36.0f) + getMeasuredHeight();
        int i2 = a66Var.u0;
        int i3 = cn.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / cn.m);
            } else {
                f = 1.0f;
            }
            int i7 = a66Var.u0;
            int i8 = i4 + i7;
            int i9 = cn.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        a66Var.t0.setBounds(0, i4, getMeasuredWidth(), cn.M(10.0f) + i5 + cn.n);
        a66Var.t0.draw(canvas);
        if (f != 1.0f) {
            l8c.q0.setColor(l8c.v0(null, l8c.b5, false));
            float f2 = a66Var.v0;
            float f3 = a66Var.u0 + i4;
            float measuredWidth = getMeasuredWidth() - a66Var.v0;
            float M3 = cn.M(24.0f) + a66Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, cn.M(12.0f) * f, cn.M(12.0f) * f, l8c.q0);
        }
        if (i > 0) {
            l8c.q0.setColor(l8c.v0(null, l8c.b5, false));
            canvas.drawRect(a66Var.v0, cn.m - i, getMeasuredWidth() - a66Var.v0, cn.m, l8c.q0);
        }
        boolean z = i > cn.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cn.B(l8c.u0(l8c.b5, a66Var.K0)) > 0.721f;
            boolean z3 = cn.B(l8c.s(l8c.u0(l8c.m8, a66Var.K0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(a66Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a66 a66Var = this.d;
            if (a66Var.S1 != 0 && motionEvent.getY() < a66Var.S1) {
                a66Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d.E0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        a66 a66Var = this.d;
        a66Var.T1 = true;
        int i3 = a66Var.v0;
        setPadding(i3, cn.m, i3, 0);
        a66Var.T1 = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
        this.b = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d.T1) {
            return;
        }
        super.requestLayout();
    }
}
