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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class due extends zua {
    public boolean a0;
    public final Paint b0;
    public final /* synthetic */ uue c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public due(uue uueVar, Context context) {
        super(context, null);
        this.c0 = uueVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        uue uueVar = this.c0;
        d75 d75Var = uueVar.n1;
        d75 d75Var2 = uueVar.m1;
        iu3 iu3Var = uueVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && iu3Var != null) {
            uueVar.G0();
            zm3 zm3Var = uueVar.Q0;
            int measuredWidth = zm3Var != null ? zm3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            zm3 zm3Var2 = uueVar.Q0;
            int measuredHeight = zm3Var2 != null ? zm3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (d75Var2 != null && !d75Var2.r && d75Var2.k(measuredWidth, measuredHeight)) {
                iu3Var.b(d75Var2.i(measuredWidth, measuredHeight), -3);
                d75Var2.j();
            }
            if (d75Var != null && !d75Var.r && d75Var.k(measuredWidth, measuredHeight)) {
                iu3Var.b(d75Var.i(measuredWidth, measuredHeight), -2);
                d75Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (uueVar.isInPreviewMode()) {
            int themedColor = uueVar.getThemedColor(aje.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (uueVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), nm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), aje.h0);
        } else {
            canvas2 = canvas;
        }
        if (uueVar.Q0 == null) {
            nm.P(canvas2, this, uueVar.getThemedColor(aje.X5), uueVar.k1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        uue uueVar = this.c0;
        aVar = ((e) uueVar).actionBar;
        if (view == aVar && !uueVar.isInPreviewMode()) {
            aVar2 = ((e) uueVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) uueVar).actionBar;
            float height = aVar3.getHeight();
            sff sffVar = uueVar.e1;
            int measuredHeight = (int) (y + ((int) ((((sffVar == null || sffVar.getVisibility() == 8) ? 0.0f : uueVar.e1.getMeasuredHeight()) * uueVar.a0) + height)));
            ((ActionBarLayout) uueVar.getParentLayout()).o(canvas, (int) ((1.0f - uueVar.a0) * 255.0f), measuredHeight);
            float f = uueVar.a0;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = aje.h0.getAlpha();
                    aje.h0.setAlpha((int) (alpha * uueVar.a0));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, aje.h0);
                    aje.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, aje.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & yv7.w1;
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
                            uue uueVar = this.c0;
                            if (!uueVar.isInPreviewMode()) {
                                aVar = ((e) uueVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) uueVar).actionBar;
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
        uue uueVar = this.c0;
        am8 am8Var = uueVar.s0;
        if (am8Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = am8Var.getLayoutParams();
            int M = nm.M(51.0f);
            int i4 = uueVar.k1;
            layoutParams.height = M + i4;
            uueVar.s0.setPadding(0, 0, 0, i4);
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
