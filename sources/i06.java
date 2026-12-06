// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i06 extends FrameLayout {
    public final /* synthetic */ n06 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i06(n06 n06Var, Context context) {
        super(context);
        this.a = n06Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        n06 n06Var = this.a;
        Drawable drawable = n06Var.h1;
        drawable.setBounds(0, n06Var.q1 - n06Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            n06 n06Var = this.a;
            if (n06Var.q1 != 0 && motionEvent.getY() < n06Var.q1) {
                n06Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - ul.m;
        n06 n06Var = this.a;
        TextView textView = n06Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        j06 j06Var = n06Var.l1;
        ((FrameLayout.LayoutParams) j06Var.getLayoutParams()).topMargin = ul.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = to9.w(55.0f, to9.y(58.0f, n06Var.o1.size(), ul.M(80.0f)) + n06Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (j06Var.getPaddingTop() != i4) {
            n06Var.p1 = true;
            j06Var.setPadding(0, i4, 0, 0);
            n06Var.p1 = false;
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
