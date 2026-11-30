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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oa8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ wa8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa8(wa8 wa8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = wa8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wa8 wa8Var = this.d;
        Paint paint = wa8Var.u1;
        int i = wa8Var.v1 - wa8Var.t0;
        int M = hl.M(30.0f) + getMeasuredHeight() + wa8Var.t0;
        float M2 = hl.M(12.0f);
        int i2 = wa8Var.t0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = hl.m;
        int i4 = i + i3;
        wa8Var.s0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        wa8Var.s0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(xrb.v0(xrb.h5, wa8Var.J0));
            float f = wa8Var.u0;
            float f2 = wa8Var.t0 + i4;
            float measuredWidth = getMeasuredWidth() - wa8Var.u0;
            float M3 = hl.M(24.0f) + wa8Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = xrb.v0(xrb.h5, wa8Var.J0);
        paint.setColor(Color.argb((int) (wa8Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(wa8Var.u0, 0.0f, getMeasuredWidth() - wa8Var.u0, hl.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            wa8 wa8Var = this.d;
            if (wa8Var.v1 != 0 && motionEvent.getY() < wa8Var.v1 && wa8Var.o1.getAlpha() == 0.0f) {
                wa8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wa8 wa8Var = this.d;
        wa8Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        wa8Var.t1 = false;
        wa8Var.F0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        wa8 wa8Var = this.d;
        pa8 pa8Var = wa8Var.m1;
        int i3 = wa8Var.u0;
        setPadding(i3, hl.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) wa8Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = hl.M(80.0f);
        yj3 yj3Var = wa8Var.l1;
        int i4 = ((wa8) yj3Var.b).y1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup y = yj3Var.y(this.c, i5);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (pa8Var.getPaddingTop() != i6) {
            pa8Var.getPaddingTop();
            pa8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
