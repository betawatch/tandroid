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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bcc extends oya {
    public boolean U;
    public final Paint V;
    public final /* synthetic */ scc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bcc(scc sccVar, Context context) {
        super(context, null);
        this.W = sccVar;
        setWillNotDraw(false);
        this.V = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        scc sccVar = this.W;
        y55 y55Var = sccVar.k1;
        y55 y55Var2 = sccVar.j1;
        wt3 wt3Var = sccVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && wt3Var != null) {
            sccVar.z0();
            om3 om3Var = sccVar.N0;
            int measuredWidth = om3Var != null ? om3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            om3 om3Var2 = sccVar.N0;
            int measuredHeight = om3Var2 != null ? om3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (y55Var2 != null && !y55Var2.r && y55Var2.l(measuredWidth, measuredHeight)) {
                wt3Var.b(y55Var2.j(measuredWidth, measuredHeight), -3);
                y55Var2.k();
            }
            if (y55Var != null && !y55Var.r && y55Var.l(measuredWidth, measuredHeight)) {
                wt3Var.b(y55Var.j(measuredWidth, measuredHeight), -2);
                y55Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (sccVar.isInPreviewMode()) {
            int themedColor = sccVar.getThemedColor(p0c.X5);
            Paint paint = this.V;
            paint.setColor(themedColor);
            paint.setAlpha((int) (sccVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), bm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), p0c.h0);
        } else {
            canvas2 = canvas;
        }
        if (sccVar.N0 == null) {
            bm.P(canvas2, this, sccVar.getThemedColor(p0c.X5), sccVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        scc sccVar = this.W;
        aVar = ((e) sccVar).actionBar;
        if (view == aVar && !sccVar.isInPreviewMode()) {
            aVar2 = ((e) sccVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) sccVar).actionBar;
            float height = aVar3.getHeight();
            nwc nwcVar = sccVar.b1;
            int measuredHeight = (int) (y + ((int) ((((nwcVar == null || nwcVar.getVisibility() == 8) ? 0.0f : sccVar.b1.getMeasuredHeight()) * sccVar.X) + height)));
            ((ActionBarLayout) sccVar.getParentLayout()).n(canvas, (int) ((1.0f - sccVar.X) * 255.0f), measuredHeight);
            float f = sccVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = p0c.h0.getAlpha();
                    p0c.h0.setAlpha((int) (alpha * sccVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, p0c.h0);
                    p0c.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, p0c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & xw7.w1;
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
                            scc sccVar = this.W;
                            if (!sccVar.isInPreviewMode()) {
                                aVar = ((e) sccVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) sccVar).actionBar;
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
        scc sccVar = this.W;
        y19 y19Var = sccVar.p0;
        if (y19Var != null) {
            this.U = true;
            ViewGroup.LayoutParams layoutParams = y19Var.getLayoutParams();
            int M = bm.M(51.0f);
            int i4 = sccVar.h1;
            layoutParams.height = M + i4;
            sccVar.p0.setPadding(0, 0, 0, i4);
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
