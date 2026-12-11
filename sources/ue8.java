// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ue8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cf8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue8(cf8 cf8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = cf8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cf8 cf8Var = this.d;
        Paint paint = cf8Var.q1;
        int i = cf8Var.r1 - cf8Var.r0;
        int M = am.M(30.0f) + getMeasuredHeight() + cf8Var.r0;
        float M2 = am.M(12.0f);
        int i2 = cf8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = am.m;
        int i4 = i + i3;
        cf8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        cf8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(jwb.w0(jwb.h5, cf8Var.H0));
            float f = cf8Var.s0;
            float f2 = cf8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - cf8Var.s0;
            float M3 = am.M(24.0f) + cf8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int w0 = jwb.w0(jwb.h5, cf8Var.H0);
        paint.setColor(Color.argb((int) (cf8Var.k1.getAlpha() * 255.0f), (int) (Color.red(w0) * 0.8f), (int) (Color.green(w0) * 0.8f), (int) (Color.blue(w0) * 0.8f)));
        canvas.drawRect(cf8Var.s0, 0.0f, getMeasuredWidth() - cf8Var.s0, am.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            cf8 cf8Var = this.d;
            if (cf8Var.r1 != 0 && motionEvent.getY() < cf8Var.r1 && cf8Var.k1.getAlpha() == 0.0f) {
                cf8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cf8 cf8Var = this.d;
        cf8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        cf8Var.p1 = false;
        cf8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        cf8 cf8Var = this.d;
        ve8 ve8Var = cf8Var.i1;
        int i3 = cf8Var.s0;
        setPadding(i3, am.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) cf8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = am.M(80.0f);
        av4 av4Var = cf8Var.h1;
        int i4 = ((cf8) av4Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup T = av4Var.T(this.c, i5);
            T.measure(i, 0);
            M += T.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (ve8Var.getPaddingTop() != i6) {
            ve8Var.getPaddingTop();
            ve8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
