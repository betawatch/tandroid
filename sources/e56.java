// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e56 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public Boolean c;
    public final /* synthetic */ s56 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e56(s56 s56Var, Context context) {
        super(context);
        this.d = s56Var;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        s56 s56Var = this.d;
        int M = (s56Var.S1 - s56Var.u0) - an.M(8.0f);
        int M2 = an.M(36.0f) + getMeasuredHeight();
        int i2 = s56Var.u0;
        int i3 = an.m;
        int i4 = M + i3;
        int i5 = (M2 + i2) - i3;
        if (this.b) {
            int i6 = i3 << 1;
            if (i4 + i2 < i6) {
                int min = Math.min(i3, (i6 - i4) - i2);
                i4 -= min;
                i5 += min;
                f = 1.0f - Math.min(1.0f, (min << 1) / an.m);
            } else {
                f = 1.0f;
            }
            int i7 = s56Var.u0;
            int i8 = i4 + i7;
            int i9 = an.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i4) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        s56Var.t0.setBounds(0, i4, getMeasuredWidth(), an.M(10.0f) + i5 + an.n);
        s56Var.t0.draw(canvas);
        if (f != 1.0f) {
            ord.q0.setColor(ord.v0(null, ord.b5, false));
            float f2 = s56Var.v0;
            float f3 = s56Var.u0 + i4;
            float measuredWidth = getMeasuredWidth() - s56Var.v0;
            float M3 = an.M(24.0f) + s56Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(f2, f3, measuredWidth, M3);
            canvas.drawRoundRect(rectF, an.M(12.0f) * f, an.M(12.0f) * f, ord.q0);
        }
        if (i > 0) {
            ord.q0.setColor(ord.v0(null, ord.b5, false));
            canvas.drawRect(s56Var.v0, an.m - i, getMeasuredWidth() - s56Var.v0, an.m, ord.q0);
        }
        boolean z = i > an.m / 2;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = an.B(ord.u0(ord.b5, s56Var.K0)) > 0.721f;
            boolean z3 = an.B(ord.s(ord.u0(ord.m8, s56Var.K0), 855638016)) > 0.721f;
            this.c = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            an.s3(s56Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            s56 s56Var = this.d;
            if (s56Var.S1 != 0 && motionEvent.getY() < s56Var.S1) {
                s56Var.dismiss();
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
        s56 s56Var = this.d;
        s56Var.T1 = true;
        int i3 = s56Var.v0;
        setPadding(i3, an.m, i3, 0);
        s56Var.T1 = false;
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
