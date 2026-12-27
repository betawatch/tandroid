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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ao8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ io8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao8(io8 io8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = io8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        io8 io8Var = this.d;
        Paint paint = io8Var.t1;
        int i = io8Var.u1 - io8Var.u0;
        int M = an.M(30.0f) + getMeasuredHeight() + io8Var.u0;
        float M2 = an.M(12.0f);
        int i2 = io8Var.u0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = an.m;
        int i4 = i + i3;
        io8Var.t0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        io8Var.t0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(ord.u0(ord.b5, io8Var.K0));
            float f = io8Var.v0;
            float f2 = io8Var.u0 + i4;
            float measuredWidth = getMeasuredWidth() - io8Var.v0;
            float M3 = an.M(24.0f) + io8Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int u0 = ord.u0(ord.b5, io8Var.K0);
        paint.setColor(Color.argb((int) (io8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(io8Var.v0, 0.0f, getMeasuredWidth() - io8Var.v0, an.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            io8 io8Var = this.d;
            if (io8Var.u1 != 0 && motionEvent.getY() < io8Var.u1 && io8Var.n1.getAlpha() == 0.0f) {
                io8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        io8 io8Var = this.d;
        io8Var.s1 = true;
        super.onLayout(z, i, i2, i3, i4);
        io8Var.s1 = false;
        io8Var.A0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        io8 io8Var = this.d;
        bo8 bo8Var = io8Var.l1;
        int i3 = io8Var.v0;
        setPadding(i3, an.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) io8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = an.M(80.0f);
        zo4 zo4Var = io8Var.k1;
        int i4 = ((io8) zo4Var.b).x1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup E = zo4Var.E(this.c, i5);
            E.measure(i, 0);
            M += E.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (bo8Var.getPaddingTop() != i6) {
            bo8Var.getPaddingTop();
            bo8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
