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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class an8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ in8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an8(in8 in8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = in8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        in8 in8Var = this.d;
        Paint paint = in8Var.t1;
        int i = in8Var.u1 - in8Var.u0;
        int M = an.M(30.0f) + getMeasuredHeight() + in8Var.u0;
        float M2 = an.M(12.0f);
        int i2 = in8Var.u0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = an.m;
        int i4 = i + i3;
        in8Var.t0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        in8Var.t0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(fqd.u0(fqd.b5, in8Var.K0));
            float f = in8Var.v0;
            float f2 = in8Var.u0 + i4;
            float measuredWidth = getMeasuredWidth() - in8Var.v0;
            float M3 = an.M(24.0f) + in8Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int u0 = fqd.u0(fqd.b5, in8Var.K0);
        paint.setColor(Color.argb((int) (in8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(in8Var.v0, 0.0f, getMeasuredWidth() - in8Var.v0, an.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            in8 in8Var = this.d;
            if (in8Var.u1 != 0 && motionEvent.getY() < in8Var.u1 && in8Var.n1.getAlpha() == 0.0f) {
                in8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        in8 in8Var = this.d;
        in8Var.s1 = true;
        super.onLayout(z, i, i2, i3, i4);
        in8Var.s1 = false;
        in8Var.A0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        in8 in8Var = this.d;
        bn8 bn8Var = in8Var.l1;
        int i3 = in8Var.v0;
        setPadding(i3, an.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) in8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = an.M(80.0f);
        yo4 yo4Var = in8Var.k1;
        int i4 = ((in8) yo4Var.b).x1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup E = yo4Var.E(this.c, i5);
            E.measure(i, 0);
            M += E.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (bn8Var.getPaddingTop() != i6) {
            bn8Var.getPaddingTop();
            bn8Var.setPadding(0, i6, 0, 0);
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
