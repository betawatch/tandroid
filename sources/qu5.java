// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qu5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ ev5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu5(ev5 ev5Var, Context context) {
        super(context);
        this.d = ev5Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ev5 ev5Var = this.d;
        int M = (ev5Var.T1 - ev5Var.t0) - hl.M(8.0f);
        int M2 = hl.M(36.0f) + getMeasuredHeight();
        int i2 = ev5Var.t0;
        int i3 = hl.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / hl.m);
            } else {
                f = 1.0f;
            }
            int i7 = ev5Var.t0;
            int i8 = i4 + i7;
            int i9 = hl.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        ev5Var.s0.setBounds(0, i4, getMeasuredWidth(), hl.M(10.0f) + i5 + hl.n);
        ev5Var.s0.draw(canvas);
        if (f != 1.0f) {
            xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
            float f2 = ev5Var.u0;
            float f3 = ev5Var.t0 + i4;
            float measuredWidth = getMeasuredWidth() - ev5Var.u0;
            float M3 = hl.M(24.0f) + ev5Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, hl.M(12.0f) * f, hl.M(12.0f) * f, xrb.s0);
        }
        if (i > 0) {
            xrb.s0.setColor(xrb.w0(null, xrb.h5, false));
            canvas.drawRect(ev5Var.u0, hl.m - i, getMeasuredWidth() - ev5Var.u0, hl.m, xrb.s0);
        }
        boolean z = i > hl.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hl.B(xrb.v0(xrb.h5, ev5Var.J0)) > 0.721f;
            boolean z3 = hl.B(xrb.v(xrb.v0(xrb.s8, ev5Var.J0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hl.o3(ev5Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ev5 ev5Var = this.d;
            if (ev5Var.T1 != 0 && motionEvent.getY() < ev5Var.T1) {
                ev5Var.dismiss();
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
        ev5 ev5Var = this.d;
        ev5Var.U1 = true;
        int i3 = ev5Var.u0;
        setPadding(i3, hl.m, i3, 0);
        ev5Var.U1 = false;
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
