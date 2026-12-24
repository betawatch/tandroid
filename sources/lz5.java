// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lz5 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ a06 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz5(a06 a06Var, Context context) {
        super(context);
        this.d = a06Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        a06 a06Var = this.d;
        int M = (a06Var.P1 - a06Var.r0) - bm.M(8.0f);
        int M2 = bm.M(36.0f) + getMeasuredHeight();
        int i2 = a06Var.r0;
        int i3 = bm.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = a06Var.r0;
            int i8 = i4 + i7;
            int i9 = bm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        a06Var.q0.setBounds(0, i4, getMeasuredWidth(), bm.M(10.0f) + i5 + bm.n);
        a06Var.q0.draw(canvas);
        if (f != 1.0f) {
            p0c.q0.setColor(p0c.v0(null, p0c.b5, false));
            float f2 = a06Var.s0;
            float f3 = a06Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - a06Var.s0;
            float M3 = bm.M(24.0f) + a06Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, p0c.q0);
        }
        if (i > 0) {
            p0c.q0.setColor(p0c.v0(null, p0c.b5, false));
            canvas.drawRect(a06Var.s0, bm.m - i, getMeasuredWidth() - a06Var.s0, bm.m, p0c.q0);
        }
        boolean z = i > bm.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = bm.B(p0c.u0(p0c.b5, a06Var.H0)) > 0.721f;
            boolean z3 = bm.B(p0c.s(p0c.u0(p0c.m8, a06Var.H0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.r3(a06Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            a06 a06Var = this.d;
            if (a06Var.P1 != 0 && motionEvent.getY() < a06Var.P1) {
                a06Var.dismiss();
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
        a06 a06Var = this.d;
        a06Var.Q1 = true;
        int i3 = a06Var.s0;
        setPadding(i3, bm.m, i3, 0);
        a06Var.Q1 = false;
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
