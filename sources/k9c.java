// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k9c extends nwa {
    public boolean U;
    public final Paint V;
    public final /* synthetic */ bac W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9c(bac bacVar, Context context) {
        super(context, null);
        this.W = bacVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        bac bacVar = this.W;
        n55 n55Var = bacVar.k1;
        n55 n55Var2 = bacVar.j1;
        tt3 tt3Var = bacVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && tt3Var != null) {
            bacVar.z0();
            om3 om3Var = bacVar.N0;
            int measuredWidth = om3Var != null ? om3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            om3 om3Var2 = bacVar.N0;
            int measuredHeight = om3Var2 != null ? om3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (n55Var2 != null && !n55Var2.r && n55Var2.j(measuredWidth, measuredHeight)) {
                tt3Var.b(n55Var2.h(measuredWidth, measuredHeight), -3);
                n55Var2.i();
            }
            if (n55Var != null && !n55Var.r && n55Var.j(measuredWidth, measuredHeight)) {
                tt3Var.b(n55Var.h(measuredWidth, measuredHeight), -2);
                n55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (bacVar.isInPreviewMode()) {
            int themedColor = bacVar.getThemedColor(eyb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (bacVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), eyb.h0);
        } else {
            canvas2 = canvas;
        }
        if (bacVar.N0 == null) {
            bm.P(canvas2, this, bacVar.getThemedColor(eyb.X5), bacVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        bac bacVar = this.W;
        aVar = ((e) bacVar).actionBar;
        if (view == aVar && !bacVar.isInPreviewMode()) {
            aVar2 = ((e) bacVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) bacVar).actionBar;
            float height = aVar3.getHeight();
            etc etcVar = bacVar.b1;
            int measuredHeight = (int) (y + ((int) ((((etcVar == null || etcVar.getVisibility() == 8) ? 0.0f : bacVar.b1.getMeasuredHeight()) * bacVar.X) + height)));
            ((ActionBarLayout) bacVar.getParentLayout()).n(canvas, (int) ((1.0f - bacVar.X) * 255.0f), measuredHeight);
            float f = bacVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = eyb.h0.getAlpha();
                    eyb.h0.setAlpha((int) (alpha * bacVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, eyb.h0);
                    eyb.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, eyb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 0;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i12, getLayoutDirection());
                int i13 = i12 & sv7.w1;
                int i14 = absoluteGravity & 7;
                if (i14 == 1) {
                    i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = layoutParams.leftMargin + paddingLeft;
                    if (i13 != 16) {
                        i8 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    } else if (i13 != 80) {
                        i10 = layoutParams.topMargin + paddingTop;
                        if (!(childAt instanceof a)) {
                            bac bacVar = this.W;
                            if (!bacVar.isInPreviewMode()) {
                                aVar = ((e) bacVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) bacVar).actionBar;
                                i10 += aVar2.getMeasuredHeight() + top;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = paddingBottom - measuredHeight;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = paddingRight - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i13 != 16) {
                }
                i10 = i8 - i9;
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        bac bacVar = this.W;
        k09 k09Var = bacVar.p0;
        if (k09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = k09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = bacVar.h1;
            layoutParams.height = M + i4;
            bacVar.p0.setPadding(0, 0, 0, i4);
            this.U = false;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt instanceof a) {
                childAt.measure(i, 0);
                i5 = childAt.getMeasuredHeight();
            }
        }
        int i7 = 0;
        while (i7 < getChildCount()) {
            View childAt2 = getChildAt(i7);
            if (!(childAt2 instanceof a)) {
                if (childAt2.getFitsSystemWindows()) {
                    measureChildWithMargins(childAt2, i, 0, i2, 0);
                } else {
                    i3 = i5;
                    measureChildWithMargins(childAt2, i, 0, i2, i3);
                    i7++;
                    i5 = i3;
                }
            }
            i3 = i5;
            i7++;
            i5 = i3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
