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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ic8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ qc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic8(qc8 qc8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = qc8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        qc8 qc8Var = this.d;
        Paint paint = qc8Var.q1;
        int i = qc8Var.r1 - qc8Var.r0;
        int M = ol.M(30.0f) + getMeasuredHeight() + qc8Var.r0;
        float M2 = ol.M(12.0f);
        int i2 = qc8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = ol.m;
        int i4 = i + i3;
        qc8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        qc8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(wtb.v0(wtb.h5, qc8Var.H0));
            float f = qc8Var.s0;
            float f2 = qc8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - qc8Var.s0;
            float M3 = ol.M(24.0f) + qc8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = wtb.v0(wtb.h5, qc8Var.H0);
        paint.setColor(Color.argb((int) (qc8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(qc8Var.s0, 0.0f, getMeasuredWidth() - qc8Var.s0, ol.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            qc8 qc8Var = this.d;
            if (qc8Var.r1 != 0 && motionEvent.getY() < qc8Var.r1 && qc8Var.k1.getAlpha() == 0.0f) {
                qc8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qc8 qc8Var = this.d;
        qc8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        qc8Var.p1 = false;
        qc8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        qc8 qc8Var = this.d;
        jc8 jc8Var = qc8Var.i1;
        int i3 = qc8Var.s0;
        setPadding(i3, ol.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) qc8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = ol.M(80.0f);
        fj4 fj4Var = qc8Var.h1;
        int i4 = ((qc8) fj4Var.b).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup O = fj4Var.O(this.c, i5);
            O.measure(i, 0);
            M += O.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (jc8Var.getPaddingTop() != i6) {
            jc8Var.getPaddingTop();
            jc8Var.setPadding(0, i6, 0, 0);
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
