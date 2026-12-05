// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n6c extends bua {
    public boolean q0;
    public final Paint r0;
    public final /* synthetic */ f7c s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6c(f7c f7cVar, Context context) {
        super(context, null);
        this.s0 = f7cVar;
        setWillNotDraw(false);
        this.r0 = new Paint();
    }

    @Override // bua
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && tla.f()) {
            f7c f7cVar = this.s0;
            if (f7cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                f7cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(rt7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bua
    public final void K(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            f7c f7cVar = this.s0;
            if (i >= f7cVar.O.getChildCount()) {
                return;
            }
            View childAt = f7cVar.O.getChildAt(i);
            if (childAt.getY() < pl.M(100.0f) && childAt.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(childAt.getX() + f7cVar.O.getX(), childAt.getY() + f7cVar.O.getY() + getY());
                if (arrayList != null && (childAt instanceof yta)) {
                    arrayList.add((yta) childAt);
                }
                childAt.draw(canvas);
                canvas.restoreToCount(save);
            }
            i++;
        }
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        f7c f7cVar = this.s0;
        k35 k35Var = f7cVar.k1;
        k35 k35Var2 = f7cVar.j1;
        ws3 ws3Var = f7cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && ws3Var != null) {
            f7cVar.y0();
            rl3 rl3Var = f7cVar.N0;
            int measuredWidth = rl3Var != null ? rl3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            rl3 rl3Var2 = f7cVar.N0;
            int measuredHeight = rl3Var2 != null ? rl3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (k35Var2 != null && !k35Var2.r && k35Var2.k(measuredWidth, measuredHeight)) {
                ws3Var.b(k35Var2.i(measuredWidth, measuredHeight), -3);
                k35Var2.j();
            }
            if (k35Var != null && !k35Var.r && k35Var.k(measuredWidth, measuredHeight)) {
                ws3Var.b(k35Var.i(measuredWidth, measuredHeight), -2);
                k35Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (f7cVar.isInPreviewMode()) {
            int themedColor = f7cVar.getThemedColor(lvb.d6);
            Paint paint = this.r0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (f7cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), pl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), lvb.j0);
        } else {
            canvas2 = canvas;
        }
        if (f7cVar.N0 == null) {
            pl.P(canvas2, this, f7cVar.getThemedColor(lvb.d6), f7cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        f7c f7cVar = this.s0;
        aVar = ((e) f7cVar).actionBar;
        if (view == aVar && !f7cVar.isInPreviewMode()) {
            aVar2 = ((e) f7cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) f7cVar).actionBar;
            float height = aVar3.getHeight();
            lqc lqcVar = f7cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((lqcVar == null || lqcVar.getVisibility() == 8) ? 0.0f : f7cVar.b1.getMeasuredHeight()) * f7cVar.X) + height)));
            ((ActionBarLayout) f7cVar.getParentLayout()).n(canvas, (int) ((1.0f - f7cVar.X) * 255.0f), measuredHeight);
            float f = f7cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = lvb.j0.getAlpha();
                    lvb.j0.setAlpha((int) (alpha * f7cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, lvb.j0);
                    lvb.j0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, lvb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & rt7.w1;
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
                            f7c f7cVar = this.s0;
                            if (!f7cVar.isInPreviewMode()) {
                                aVar = ((e) f7cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) f7cVar).actionBar;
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
        f7c f7cVar = this.s0;
        yx8 yx8Var = f7cVar.p0;
        if (yx8Var != null) {
            this.q0 = true;
            ViewGroup.LayoutParams layoutParams = yx8Var.getLayoutParams();
            int M = pl.M(51.0f);
            int i4 = f7cVar.h1;
            layoutParams.height = M + i4;
            f7cVar.p0.setPadding(0, 0, 0, i4);
            this.q0 = false;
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
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }
}
