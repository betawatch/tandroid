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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class df8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ lf8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df8(lf8 lf8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = lf8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lf8 lf8Var = this.d;
        Paint paint = lf8Var.q1;
        int i = lf8Var.r1 - lf8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + lf8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = lf8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = bm.m;
        int i4 = i + i3;
        lf8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        lf8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(nwb.w0(nwb.h5, lf8Var.H0));
            float f = lf8Var.s0;
            float f2 = lf8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - lf8Var.s0;
            float M3 = bm.M(24.0f) + lf8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int w0 = nwb.w0(nwb.h5, lf8Var.H0);
        paint.setColor(Color.argb((int) (lf8Var.k1.getAlpha() * 255.0f), (int) (Color.red(w0) * 0.8f), (int) (Color.green(w0) * 0.8f), (int) (Color.blue(w0) * 0.8f)));
        canvas.drawRect(lf8Var.s0, 0.0f, getMeasuredWidth() - lf8Var.s0, bm.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            lf8 lf8Var = this.d;
            if (lf8Var.r1 != 0 && motionEvent.getY() < lf8Var.r1 && lf8Var.k1.getAlpha() == 0.0f) {
                lf8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lf8 lf8Var = this.d;
        lf8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        lf8Var.p1 = false;
        lf8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        lf8 lf8Var = this.d;
        ef8 ef8Var = lf8Var.i1;
        int i3 = lf8Var.s0;
        setPadding(i3, bm.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) lf8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        cv4 cv4Var = lf8Var.h1;
        int i4 = ((lf8) cv4Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup b0 = cv4Var.b0(this.c, i5);
            b0.measure(i, 0);
            M += b0.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (ef8Var.getPaddingTop() != i6) {
            ef8Var.getPaddingTop();
            ef8Var.setPadding(0, i6, 0, 0);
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
