// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l26 extends FrameLayout {
    public final /* synthetic */ q26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l26(q26 q26Var, Context context) {
        super(context);
        this.a = q26Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        q26 q26Var = this.a;
        Drawable drawable = q26Var.h1;
        drawable.setBounds(0, q26Var.q1 - q26Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            q26 q26Var = this.a;
            if (q26Var.q1 != 0 && motionEvent.getY() < q26Var.q1) {
                q26Var.dismiss();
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
        q26 q26Var = this.a;
        TextView textView = q26Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        m26 m26Var = q26Var.l1;
        ((FrameLayout.LayoutParams) m26Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = ss9.v(55.0f, ss9.x(58.0f, q26Var.o1.size(), bm.M(80.0f)) + q26Var.r0, measuredHeight);
        int i3 = size / 5;
        int i4 = v < i3 * 3 ? size - v : i3 << 1;
        if (m26Var.getPaddingTop() != i4) {
            q26Var.p1 = true;
            m26Var.setPadding(0, i4, 0, 0);
            q26Var.p1 = false;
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
