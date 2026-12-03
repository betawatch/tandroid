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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jc8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ rc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc8(rc8 rc8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = rc8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rc8 rc8Var = this.d;
        Paint paint = rc8Var.q1;
        int i = rc8Var.r1 - rc8Var.r0;
        int M = ol.M(30.0f) + getMeasuredHeight() + rc8Var.r0;
        float M2 = ol.M(12.0f);
        int i2 = rc8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = ol.m;
        int i4 = i + i3;
        rc8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        rc8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(xtb.v0(xtb.h5, rc8Var.H0));
            float f = rc8Var.s0;
            float f2 = rc8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - rc8Var.s0;
            float M3 = ol.M(24.0f) + rc8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = xtb.v0(xtb.h5, rc8Var.H0);
        paint.setColor(Color.argb((int) (rc8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(rc8Var.s0, 0.0f, getMeasuredWidth() - rc8Var.s0, ol.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            rc8 rc8Var = this.d;
            if (rc8Var.r1 != 0 && motionEvent.getY() < rc8Var.r1 && rc8Var.k1.getAlpha() == 0.0f) {
                rc8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rc8 rc8Var = this.d;
        rc8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        rc8Var.p1 = false;
        rc8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        rc8 rc8Var = this.d;
        kc8 kc8Var = rc8Var.i1;
        int i3 = rc8Var.s0;
        setPadding(i3, ol.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) rc8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = ol.M(80.0f);
        gj4 gj4Var = rc8Var.h1;
        int i4 = ((rc8) gj4Var.b).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup O = gj4Var.O(this.c, i5);
            O.measure(i, 0);
            M += O.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (kc8Var.getPaddingTop() != i6) {
            kc8Var.getPaddingTop();
            kc8Var.setPadding(0, i6, 0, 0);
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
