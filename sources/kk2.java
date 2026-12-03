// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kk2 extends NestedScrollView {
    public boolean W;
    public final /* synthetic */ ok2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk2(ok2 ok2Var, Activity activity) {
        super(activity);
        this.a0 = ok2Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ok2 ok2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (ok2Var.m1 - ok2Var.r0)) - getTranslationY());
        Drawable drawable = ok2Var.h1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), ol.M(19.0f) + ok2Var.j1.getMeasuredHeight() + scrollY + ok2Var.r0);
        drawable.draw(canvas);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ok2 ok2Var = this.a0;
            if (ok2Var.m1 != 0 && motionEvent.getY() < ok2Var.m1) {
                ok2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        ok2 ok2Var = this.a0;
        measureChildWithMargins(ok2Var.j1, i, 0, i2, 0);
        int measuredHeight = ok2Var.j1.getMeasuredHeight();
        int i3 = (size / 5) * 3;
        int i4 = size - i3;
        if (!ok2Var.l1 && measuredHeight - i4 >= ol.M(90.0f)) {
            if (measuredHeight >= ol.M(90.0f) + (size / 2)) {
                int M = ol.M(108.0f) + (measuredHeight / 2);
                if (i4 < M) {
                    i3 = size - M;
                }
                if (getPaddingTop() != i3) {
                    this.W = true;
                    setPadding(0, i3, 0, 0);
                    this.W = false;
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
        this.a0.y0();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.a0.I && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.a0.y0();
    }
}
