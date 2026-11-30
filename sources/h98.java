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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h98 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ p98 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h98(p98 p98Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = p98Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        p98 p98Var = this.d;
        Paint paint = p98Var.u1;
        int i = p98Var.v1 - p98Var.t0;
        int M = gl.M(30.0f) + getMeasuredHeight() + p98Var.t0;
        float M2 = gl.M(12.0f);
        int i2 = p98Var.t0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = gl.m;
        int i4 = i + i3;
        p98Var.s0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        p98Var.s0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(pqb.v0(pqb.h5, p98Var.J0));
            float f = p98Var.u0;
            float f2 = p98Var.t0 + i4;
            float measuredWidth = getMeasuredWidth() - p98Var.u0;
            float M3 = gl.M(24.0f) + p98Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = pqb.v0(pqb.h5, p98Var.J0);
        paint.setColor(Color.argb((int) (p98Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(p98Var.u0, 0.0f, getMeasuredWidth() - p98Var.u0, gl.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p98 p98Var = this.d;
            if (p98Var.v1 != 0 && motionEvent.getY() < p98Var.v1 && p98Var.o1.getAlpha() == 0.0f) {
                p98Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p98 p98Var = this.d;
        p98Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        p98Var.t1 = false;
        p98Var.F0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        p98 p98Var = this.d;
        i98 i98Var = p98Var.m1;
        int i3 = p98Var.u0;
        setPadding(i3, gl.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) p98Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = gl.M(80.0f);
        ui4 ui4Var = p98Var.l1;
        int i4 = ((p98) ui4Var.b).y1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup y = ui4Var.y(this.c, i5);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (i98Var.getPaddingTop() != i6) {
            i98Var.getPaddingTop();
            i98Var.setPadding(0, i6, 0, 0);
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
