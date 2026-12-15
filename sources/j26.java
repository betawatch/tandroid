// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class j26 extends FrameLayout {
    public final /* synthetic */ o26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(o26 o26Var, Context context) {
        super(context);
        this.a = o26Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        o26 o26Var = this.a;
        Drawable drawable = o26Var.h1;
        drawable.setBounds(0, o26Var.q1 - o26Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            o26 o26Var = this.a;
            if (o26Var.q1 != 0 && motionEvent.getY() < o26Var.q1) {
                o26Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - bm.m;
        o26 o26Var = this.a;
        TextView textView = o26Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        k26 k26Var = o26Var.l1;
        ((FrameLayout.LayoutParams) k26Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = qs9.v(55.0f, qs9.x(58.0f, o26Var.o1.size(), bm.M(80.0f)) + o26Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (k26Var.getPaddingTop() != i4) {
            o26Var.p1 = true;
            k26Var.setPadding(0, i4, 0, 0);
            o26Var.p1 = false;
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
