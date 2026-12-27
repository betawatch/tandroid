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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q1e extends c5b {
    public boolean a0;
    public final Paint b0;
    public final /* synthetic */ h2e c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1e(h2e h2eVar, Context context) {
        super(context, null);
        this.c0 = h2eVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        h2e h2eVar = this.c0;
        eb5 eb5Var = h2eVar.n1;
        eb5 eb5Var2 = h2eVar.m1;
        jx3 jx3Var = h2eVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && jx3Var != null) {
            h2eVar.G0();
            yp3 yp3Var = h2eVar.Q0;
            int measuredWidth = yp3Var != null ? yp3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            yp3 yp3Var2 = h2eVar.Q0;
            int measuredHeight = yp3Var2 != null ? yp3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (eb5Var2 != null && !eb5Var2.r && eb5Var2.l(measuredWidth, measuredHeight)) {
                jx3Var.b(eb5Var2.j(measuredWidth, measuredHeight), -3);
                eb5Var2.k();
            }
            if (eb5Var != null && !eb5Var.r && eb5Var.l(measuredWidth, measuredHeight)) {
                jx3Var.b(eb5Var.j(measuredWidth, measuredHeight), -2);
                eb5Var.k();
            }
        }
        super.dispatchDraw(canvas);
        if (h2eVar.isInPreviewMode()) {
            int themedColor = h2eVar.getThemedColor(fqd.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (h2eVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), an.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), fqd.h0);
        } else {
            canvas2 = canvas;
        }
        if (h2eVar.Q0 == null) {
            an.P(canvas2, this, h2eVar.getThemedColor(fqd.X5), h2eVar.k1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        h2e h2eVar = this.c0;
        aVar = ((e) h2eVar).actionBar;
        if (view == aVar && !h2eVar.isInPreviewMode()) {
            aVar2 = ((e) h2eVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) h2eVar).actionBar;
            float height = aVar3.getHeight();
            pne pneVar = h2eVar.e1;
            int measuredHeight = (int) (y + ((int) ((((pneVar == null || pneVar.getVisibility() == 8) ? 0.0f : h2eVar.e1.getMeasuredHeight()) * h2eVar.a0) + height)));
            ((ActionBarLayout) h2eVar.getParentLayout()).o(canvas, (int) ((1.0f - h2eVar.a0) * 255.0f), measuredHeight);
            float f = h2eVar.a0;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = fqd.h0.getAlpha();
                    fqd.h0.setAlpha((int) (alpha * h2eVar.a0));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, fqd.h0);
                    fqd.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, fqd.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & q28.w1;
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
                            h2e h2eVar = this.c0;
                            if (!h2eVar.isInPreviewMode()) {
                                aVar = ((e) h2eVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) h2eVar).actionBar;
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
        h2e h2eVar = this.c0;
        l69 l69Var = h2eVar.s0;
        if (l69Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = l69Var.getLayoutParams();
            int M = an.M(51.0f);
            int i4 = h2eVar.k1;
            layoutParams.height = M + i4;
            h2eVar.s0.setPadding(0, 0, 0, i4);
            this.a0 = false;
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
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
