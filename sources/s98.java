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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s98 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ aa8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s98(aa8 aa8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = aa8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        aa8 aa8Var = this.d;
        Paint paint = aa8Var.u1;
        int i = aa8Var.v1 - aa8Var.t0;
        int L = hm.L(30.0f) + getMeasuredHeight() + aa8Var.t0;
        float L2 = hm.L(12.0f);
        int i2 = aa8Var.t0;
        float min = ((float) (i + i2)) < L2 ? 1.0f - Math.min(1.0f, ((L2 - i) - i2) / L2) : 1.0f;
        int i3 = hm.m;
        int i4 = i + i3;
        aa8Var.s0.setBounds(0, i4, getMeasuredWidth(), L - i3);
        aa8Var.s0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(brb.v0(brb.h5, aa8Var.J0));
            float f = aa8Var.u0;
            float f2 = aa8Var.t0 + i4;
            float measuredWidth = getMeasuredWidth() - aa8Var.u0;
            float L3 = hm.L(24.0f) + aa8Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, L3);
            float f3 = L2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = brb.v0(brb.h5, aa8Var.J0);
        paint.setColor(Color.argb((int) (aa8Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(aa8Var.u0, 0.0f, getMeasuredWidth() - aa8Var.u0, hm.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            aa8 aa8Var = this.d;
            if (aa8Var.v1 != 0 && motionEvent.getY() < aa8Var.v1 && aa8Var.o1.getAlpha() == 0.0f) {
                aa8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        aa8 aa8Var = this.d;
        aa8Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        aa8Var.t1 = false;
        aa8Var.F0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        aa8 aa8Var = this.d;
        t98 t98Var = aa8Var.m1;
        int i3 = aa8Var.u0;
        setPadding(i3, hm.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) aa8Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int L = hm.L(80.0f);
        tk3 tk3Var = aa8Var.l1;
        int i4 = ((aa8) tk3Var.b).y1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup y = tk3Var.y(this.c, i5);
            y.measure(i, 0);
            L += y.getMeasuredHeight();
        }
        int i6 = L < paddingTop ? paddingTop - L : paddingTop / 5;
        if (t98Var.getPaddingTop() != i6) {
            t98Var.getPaddingTop();
            t98Var.setPadding(0, i6, 0, 0);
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
