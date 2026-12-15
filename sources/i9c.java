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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class i9c extends mwa {
    public boolean U;
    public final Paint V;
    public final /* synthetic */ z9c W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9c(z9c z9cVar, Context context) {
        super(context, null);
        this.W = z9cVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        z9c z9cVar = this.W;
        m55 m55Var = z9cVar.k1;
        m55 m55Var2 = z9cVar.j1;
        st3 st3Var = z9cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && st3Var != null) {
            z9cVar.z0();
            om3 om3Var = z9cVar.N0;
            int measuredWidth = om3Var != null ? om3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            om3 om3Var2 = z9cVar.N0;
            int measuredHeight = om3Var2 != null ? om3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (m55Var2 != null && !m55Var2.r && m55Var2.j(measuredWidth, measuredHeight)) {
                st3Var.b(m55Var2.h(measuredWidth, measuredHeight), -3);
                m55Var2.i();
            }
            if (m55Var != null && !m55Var.r && m55Var.j(measuredWidth, measuredHeight)) {
                st3Var.b(m55Var.h(measuredWidth, measuredHeight), -2);
                m55Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (z9cVar.isInPreviewMode()) {
            int themedColor = z9cVar.getThemedColor(cyb.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (z9cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), cyb.h0);
        } else {
            canvas2 = canvas;
        }
        if (z9cVar.N0 == null) {
            bm.P(canvas2, this, z9cVar.getThemedColor(cyb.X5), z9cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        z9c z9cVar = this.W;
        aVar = ((e) z9cVar).actionBar;
        if (view == aVar && !z9cVar.isInPreviewMode()) {
            aVar2 = ((e) z9cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) z9cVar).actionBar;
            float height = aVar3.getHeight();
            ctc ctcVar = z9cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((ctcVar == null || ctcVar.getVisibility() == 8) ? 0.0f : z9cVar.b1.getMeasuredHeight()) * z9cVar.X) + height)));
            ((ActionBarLayout) z9cVar.getParentLayout()).n(canvas, (int) ((1.0f - z9cVar.X) * 255.0f), measuredHeight);
            float f = z9cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = cyb.h0.getAlpha();
                    cyb.h0.setAlpha((int) (alpha * z9cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, cyb.h0);
                    cyb.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, cyb.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & rv7.w1;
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
                            z9c z9cVar = this.W;
                            if (!z9cVar.isInPreviewMode()) {
                                aVar = ((e) z9cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) z9cVar).actionBar;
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
        z9c z9cVar = this.W;
        j09 j09Var = z9cVar.p0;
        if (j09Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = j09Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = z9cVar.h1;
            layoutParams.height = M + i4;
            z9cVar.p0.setPadding(0, 0, 0, i4);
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
