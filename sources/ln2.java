// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ln2 extends NestedScrollView {
    public boolean c0;
    public final /* synthetic */ pn2 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln2(pn2 pn2Var, Activity activity) {
        super(activity);
        this.d0 = pn2Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pn2 pn2Var = this.d0;
        int scrollY = (int) ((getScrollY() + (pn2Var.p1 - pn2Var.u0)) - getTranslationY());
        Drawable drawable = pn2Var.k1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), cn.M(19.0f) + pn2Var.m1.getMeasuredHeight() + scrollY + pn2Var.u0);
        drawable.draw(canvas);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            pn2 pn2Var = this.d0;
            if (pn2Var.p1 != 0 && motionEvent.getY() < pn2Var.p1) {
                pn2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.z0();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        pn2 pn2Var = this.d0;
        measureChildWithMargins(pn2Var.m1, i, 0, i2, 0);
        int measuredHeight = pn2Var.m1.getMeasuredHeight();
        int i3 = (size / 5) * 3;
        int i4 = size - i3;
        if (!pn2Var.o1 && measuredHeight - i4 >= cn.M(90.0f)) {
            if (measuredHeight >= cn.M(90.0f) + (size / 2)) {
                int M = cn.M(108.0f) + (measuredHeight / 2);
                if (i4 < M) {
                    i3 = size - M;
                }
                if (getPaddingTop() != i3) {
                    this.c0 = true;
                    setPadding(0, i3, 0, 0);
                    this.c0 = false;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
            }
        }
        i3 = size - measuredHeight;
        if (getPaddingTop() != i3) {
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.d0.z0();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d0.L && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d0.z0();
    }
}
