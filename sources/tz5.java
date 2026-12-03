// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tz5 extends FrameLayout {
    public final /* synthetic */ yz5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5(yz5 yz5Var, Context context) {
        super(context);
        this.a = yz5Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        yz5 yz5Var = this.a;
        Drawable drawable = yz5Var.h1;
        drawable.setBounds(0, yz5Var.q1 - yz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            yz5 yz5Var = this.a;
            if (yz5Var.q1 != 0 && motionEvent.getY() < yz5Var.q1) {
                yz5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.C0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2) - ol.m;
        yz5 yz5Var = this.a;
        TextView textView = yz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        uz5 uz5Var = yz5Var.l1;
        ((FrameLayout.LayoutParams) uz5Var.getLayoutParams()).topMargin = ol.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = dn9.w(55.0f, dn9.y(58.0f, yz5Var.o1.size(), ol.M(80.0f)) + yz5Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (uz5Var.getPaddingTop() != i4) {
            yz5Var.p1 = true;
            uz5Var.setPadding(0, i4, 0, 0);
            yz5Var.p1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a.p1) {
            return;
        }
        super.requestLayout();
    }
}
