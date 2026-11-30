// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ay5 extends FrameLayout {
    public final /* synthetic */ fy5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay5(fy5 fy5Var, Context context) {
        super(context);
        this.a = fy5Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fy5 fy5Var = this.a;
        Drawable drawable = fy5Var.l1;
        drawable.setBounds(0, fy5Var.u1 - fy5Var.t0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            fy5 fy5Var = this.a;
            if (fy5Var.u1 != 0 && motionEvent.getY() < fy5Var.u1) {
                fy5Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - hl.m;
        fy5 fy5Var = this.a;
        TextView textView = fy5Var.r1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        by5 by5Var = fy5Var.p1;
        ((FrameLayout.LayoutParams) by5Var.getLayoutParams()).topMargin = hl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = jl9.v(55.0f, jl9.y(58.0f, fy5Var.s1.size(), hl.M(80.0f)) + fy5Var.t0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (by5Var.getPaddingTop() != i4) {
            fy5Var.t1 = true;
            by5Var.setPadding(0, i4, 0, 0);
            fy5Var.t1 = false;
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
