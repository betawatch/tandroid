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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g4c extends wra {
    public boolean m0;
    public final Paint n0;
    public final /* synthetic */ y4c o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4c(y4c y4cVar, Context context) {
        super(context, null);
        this.o0 = y4cVar;
        setWillNotDraw(false);
        this.n0 = new Paint();
    }

    @Override // wra
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && wja.f()) {
            y4c y4cVar = this.o0;
            if (y4cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                y4cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(or7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wra
    public final void J(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            y4c y4cVar = this.o0;
            if (i >= y4cVar.O.getChildCount()) {
                return;
            }
            View childAt = y4cVar.O.getChildAt(i);
            if (childAt.getY() < gl.M(100.0f) && childAt.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(childAt.getX() + y4cVar.O.getX(), childAt.getY() + y4cVar.O.getY() + getY());
                if (arrayList != null && (childAt instanceof tra)) {
                    arrayList.add((tra) childAt);
                }
                childAt.draw(canvas);
                canvas.restoreToCount(save);
            }
            i++;
        }
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        y4c y4cVar = this.o0;
        g25 g25Var = y4cVar.k1;
        g25 g25Var2 = y4cVar.j1;
        as3 as3Var = y4cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && as3Var != null) {
            y4cVar.y0();
            yk3 yk3Var = y4cVar.N0;
            int measuredWidth = yk3Var != null ? yk3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            yk3 yk3Var2 = y4cVar.N0;
            int measuredHeight = yk3Var2 != null ? yk3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (g25Var2 != null && !g25Var2.r && g25Var2.k(measuredWidth, measuredHeight)) {
                as3Var.b(g25Var2.i(measuredWidth, measuredHeight), -3);
                g25Var2.j();
            }
            if (g25Var != null && !g25Var.r && g25Var.k(measuredWidth, measuredHeight)) {
                as3Var.b(g25Var.i(measuredWidth, measuredHeight), -2);
                g25Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (y4cVar.isInPreviewMode()) {
            int themedColor = y4cVar.getThemedColor(etb.d6);
            Paint paint = this.n0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (y4cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), etb.j0);
        } else {
            canvas2 = canvas;
        }
        if (y4cVar.N0 == null) {
            gl.P(canvas2, this, y4cVar.getThemedColor(etb.d6), y4cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        y4c y4cVar = this.o0;
        aVar = ((e) y4cVar).actionBar;
        if (view == aVar && !y4cVar.isInPreviewMode()) {
            aVar2 = ((e) y4cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) y4cVar).actionBar;
            float height = aVar3.getHeight();
            aoc aocVar = y4cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((aocVar == null || aocVar.getVisibility() == 8) ? 0.0f : y4cVar.b1.getMeasuredHeight()) * y4cVar.X) + height)));
            ((ActionBarLayout) y4cVar.getParentLayout()).n(canvas, (int) ((1.0f - y4cVar.X) * 255.0f), measuredHeight);
            float f = y4cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = etb.j0.getAlpha();
                    etb.j0.setAlpha((int) (alpha * y4cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, etb.j0);
                    etb.j0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, etb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & or7.w1;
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
                            y4c y4cVar = this.o0;
                            if (!y4cVar.isInPreviewMode()) {
                                aVar = ((e) y4cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) y4cVar).actionBar;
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
        y4c y4cVar = this.o0;
        bw8 bw8Var = y4cVar.p0;
        if (bw8Var != null) {
            this.m0 = true;
            ViewGroup.LayoutParams layoutParams = bw8Var.getLayoutParams();
            int M = gl.M(51.0f);
            int i4 = y4cVar.h1;
            layoutParams.height = M + i4;
            y4cVar.p0.setPadding(0, 0, 0, i4);
            this.m0 = false;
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
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
