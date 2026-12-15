// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fl2 extends NestedScrollView {
    public boolean W;
    public final /* synthetic */ jl2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(jl2 jl2Var, Activity activity) {
        super(activity);
        this.a0 = jl2Var;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jl2 jl2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (jl2Var.m1 - jl2Var.r0)) - getTranslationY());
        Drawable drawable = jl2Var.h1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), bm.M(19.0f) + jl2Var.j1.getMeasuredHeight() + scrollY + jl2Var.r0);
        drawable.draw(canvas);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            jl2 jl2Var = this.a0;
            if (jl2Var.m1 != 0 && motionEvent.getY() < jl2Var.m1) {
                jl2Var.dismiss();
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
        jl2 jl2Var = this.a0;
        measureChildWithMargins(jl2Var.j1, i, 0, i2, 0);
        int measuredHeight = jl2Var.j1.getMeasuredHeight();
        int i3 = (size / 5) * 3;
        int i4 = size - i3;
        if (!jl2Var.l1 && measuredHeight - i4 >= bm.M(90.0f)) {
            if (measuredHeight >= bm.M(90.0f) + (size / 2)) {
                int M = bm.M(108.0f) + (measuredHeight / 2);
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
