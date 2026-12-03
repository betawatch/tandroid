// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hw5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ ww5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw5(ww5 ww5Var, Context context) {
        super(context);
        this.d = ww5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ww5 ww5Var = this.d;
        int M = (ww5Var.P1 - ww5Var.r0) - ol.M(8.0f);
        int M2 = ol.M(36.0f) + getMeasuredHeight();
        int i2 = ww5Var.r0;
        int i3 = ol.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / ol.m);
            } else {
                f = 1.0f;
            }
            int i7 = ww5Var.r0;
            int i8 = i4 + i7;
            int i9 = ol.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        ww5Var.q0.setBounds(0, i4, getMeasuredWidth(), ol.M(10.0f) + i5 + ol.n);
        ww5Var.q0.draw(canvas);
        if (f != 1.0f) {
            wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
            float f2 = ww5Var.s0;
            float f3 = ww5Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - ww5Var.s0;
            float M3 = ol.M(24.0f) + ww5Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, ol.M(12.0f) * f, ol.M(12.0f) * f, wtb.s0);
        }
        if (i > 0) {
            wtb.s0.setColor(wtb.w0(null, wtb.h5, false));
            canvas.drawRect(ww5Var.s0, ol.m - i, getMeasuredWidth() - ww5Var.s0, ol.m, wtb.s0);
        }
        boolean z = i > ol.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ol.B(wtb.v0(wtb.h5, ww5Var.H0)) > 0.721f;
            boolean z3 = ol.B(wtb.v(wtb.v0(wtb.s8, ww5Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(ww5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ww5 ww5Var = this.d;
            if (ww5Var.P1 != 0 && motionEvent.getY() < ww5Var.P1) {
                ww5Var.dismiss();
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
        ww5 ww5Var = this.d;
        ww5Var.Q1 = true;
        int i3 = ww5Var.s0;
        setPadding(i3, ol.m, i3, 0);
        ww5Var.Q1 = false;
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
