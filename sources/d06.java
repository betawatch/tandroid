// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class d06 extends FrameLayout {
    public final /* synthetic */ i06 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d06(i06 i06Var, Context context) {
        super(context);
        this.a = i06Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        i06 i06Var = this.a;
        Drawable drawable = i06Var.h1;
        drawable.setBounds(0, i06Var.q1 - i06Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            i06 i06Var = this.a;
            if (i06Var.q1 != 0 && motionEvent.getY() < i06Var.q1) {
                i06Var.dismiss();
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
        i06 i06Var = this.a;
        TextView textView = i06Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        e06 e06Var = i06Var.l1;
        ((FrameLayout.LayoutParams) e06Var.getLayoutParams()).topMargin = pl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = io9.v(55.0f, io9.y(58.0f, i06Var.o1.size(), pl.M(80.0f)) + i06Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (e06Var.getPaddingTop() != i4) {
            i06Var.p1 = true;
            e06Var.setPadding(0, i4, 0, 0);
            i06Var.p1 = false;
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
