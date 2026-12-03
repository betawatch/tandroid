// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uz5 extends FrameLayout {
    public final /* synthetic */ zz5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz5(zz5 zz5Var, Context context) {
        super(context);
        this.a = zz5Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zz5 zz5Var = this.a;
        Drawable drawable = zz5Var.h1;
        drawable.setBounds(0, zz5Var.q1 - zz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zz5 zz5Var = this.a;
            if (zz5Var.q1 != 0 && motionEvent.getY() < zz5Var.q1) {
                zz5Var.dismiss();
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
        int size = View.MeasureSpec.getSize(i2) - pl.m;
        zz5 zz5Var = this.a;
        TextView textView = zz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        vz5 vz5Var = zz5Var.l1;
        ((FrameLayout.LayoutParams) vz5Var.getLayoutParams()).topMargin = pl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = ep9.v(55.0f, ep9.x(58.0f, zz5Var.o1.size(), pl.M(80.0f)) + zz5Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (vz5Var.getPaddingTop() != i4) {
            zz5Var.p1 = true;
            vz5Var.setPadding(0, i4, 0, 0);
            zz5Var.p1 = false;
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
