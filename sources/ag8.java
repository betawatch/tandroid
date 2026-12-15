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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ag8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ig8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag8(ig8 ig8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = ig8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ig8 ig8Var = this.d;
        Paint paint = ig8Var.q1;
        int i = ig8Var.r1 - ig8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + ig8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = ig8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = bm.m;
        int i4 = i + i3;
        ig8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        ig8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(eyb.u0(eyb.b5, ig8Var.H0));
            float f = ig8Var.s0;
            float f2 = ig8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - ig8Var.s0;
            float M3 = bm.M(24.0f) + ig8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int u0 = eyb.u0(eyb.b5, ig8Var.H0);
        paint.setColor(Color.argb((int) (ig8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(ig8Var.s0, 0.0f, getMeasuredWidth() - ig8Var.s0, bm.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ig8 ig8Var = this.d;
            if (ig8Var.r1 != 0 && motionEvent.getY() < ig8Var.r1 && ig8Var.k1.getAlpha() == 0.0f) {
                ig8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ig8 ig8Var = this.d;
        ig8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        ig8Var.p1 = false;
        ig8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        ig8 ig8Var = this.d;
        bg8 bg8Var = ig8Var.i1;
        int i3 = ig8Var.s0;
        setPadding(i3, bm.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) ig8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        w64 w64Var = ig8Var.h1;
        int i4 = ((ig8) w64Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup l0 = w64Var.l0(this.c, i5);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (bg8Var.getPaddingTop() != i6) {
            bg8Var.getPaddingTop();
            bg8Var.setPadding(0, i6, 0, 0);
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
