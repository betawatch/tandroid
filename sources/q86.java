// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q86 extends FrameLayout {
    public final /* synthetic */ v86 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q86(v86 v86Var, Context context) {
        super(context);
        this.a = v86Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        v86 v86Var = this.a;
        Drawable drawable = v86Var.k1;
        drawable.setBounds(0, v86Var.t1 - v86Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            v86 v86Var = this.a;
            if (v86Var.t1 != 0 && motionEvent.getY() < v86Var.t1) {
                v86Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.D0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2) - an.m;
        v86 v86Var = this.a;
        TextView textView = v86Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        r86 r86Var = v86Var.o1;
        ((FrameLayout.LayoutParams) r86Var.getLayoutParams()).topMargin = an.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = de9.v(55.0f, de9.x(58.0f, v86Var.r1.size(), an.M(80.0f)) + v86Var.u0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (r86Var.getPaddingTop() != i4) {
            v86Var.s1 = true;
            r86Var.setPadding(0, i4, 0, 0);
            v86Var.s1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a.s1) {
            return;
        }
        super.requestLayout();
    }
}
