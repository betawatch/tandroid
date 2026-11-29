// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sx5 extends FrameLayout {
    public final /* synthetic */ xx5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx5(xx5 xx5Var, Context context) {
        super(context);
        this.a = xx5Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xx5 xx5Var = this.a;
        Drawable drawable = xx5Var.l1;
        drawable.setBounds(0, xx5Var.u1 - xx5Var.t0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            xx5 xx5Var = this.a;
            if (xx5Var.u1 != 0 && motionEvent.getY() < xx5Var.u1) {
                xx5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.I0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2) - hm.m;
        xx5 xx5Var = this.a;
        TextView textView = xx5Var.r1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        tx5 tx5Var = xx5Var.p1;
        ((FrameLayout.LayoutParams) tx5Var.getLayoutParams()).topMargin = hm.L(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = mk9.w(55.0f, mk9.y(58.0f, xx5Var.s1.size(), hm.L(80.0f)) + xx5Var.t0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (tx5Var.getPaddingTop() != i4) {
            xx5Var.t1 = true;
            tx5Var.setPadding(0, i4, 0, 0);
            xx5Var.t1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a.t1) {
            return;
        }
        super.requestLayout();
    }
}
