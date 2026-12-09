// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m16 extends FrameLayout {
    public final /* synthetic */ r16 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m16(r16 r16Var, Context context) {
        super(context);
        this.a = r16Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        r16 r16Var = this.a;
        Drawable drawable = r16Var.h1;
        drawable.setBounds(0, r16Var.q1 - r16Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            r16 r16Var = this.a;
            if (r16Var.q1 != 0 && motionEvent.getY() < r16Var.q1) {
                r16Var.dismiss();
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
        r16 r16Var = this.a;
        TextView textView = r16Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        n16 n16Var = r16Var.l1;
        ((FrameLayout.LayoutParams) n16Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = op9.w(55.0f, op9.y(58.0f, r16Var.o1.size(), bm.M(80.0f)) + r16Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = w < i3 * 3 ? size - w : i3 << 1;
        if (n16Var.getPaddingTop() != i4) {
            r16Var.p1 = true;
            n16Var.setPadding(0, i4, 0, 0);
            r16Var.p1 = false;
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
