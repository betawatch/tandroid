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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e4c extends vra {
    public boolean m0;
    public final Paint n0;
    public final /* synthetic */ w4c o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4c(w4c w4cVar, Context context) {
        super(context, null);
        this.o0 = w4cVar;
        setWillNotDraw(false);
        this.n0 = new Paint();
    }

    @Override // vra
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && vja.f()) {
            w4c w4cVar = this.o0;
            if (w4cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                w4cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(nr7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vra
    public final void J(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            w4c w4cVar = this.o0;
            if (i >= w4cVar.O.getChildCount()) {
                return;
            }
            View childAt = w4cVar.O.getChildAt(i);
            if (childAt.getY() < gl.M(100.0f) && childAt.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(childAt.getX() + w4cVar.O.getX(), childAt.getY() + w4cVar.O.getY() + getY());
                if (arrayList != null && (childAt instanceof sra)) {
                    arrayList.add((sra) childAt);
                }
                childAt.draw(canvas);
                canvas.restoreToCount(save);
            }
            i++;
        }
    }

    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        w4c w4cVar = this.o0;
        h25 h25Var = w4cVar.k1;
        h25 h25Var2 = w4cVar.j1;
        bs3 bs3Var = w4cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && bs3Var != null) {
            w4cVar.x0();
            yk3 yk3Var = w4cVar.N0;
            int measuredWidth = yk3Var != null ? yk3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            yk3 yk3Var2 = w4cVar.N0;
            int measuredHeight = yk3Var2 != null ? yk3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (h25Var2 != null && !h25Var2.r && h25Var2.k(measuredWidth, measuredHeight)) {
                bs3Var.b(h25Var2.i(measuredWidth, measuredHeight), -3);
                h25Var2.j();
            }
            if (h25Var != null && !h25Var.r && h25Var.k(measuredWidth, measuredHeight)) {
                bs3Var.b(h25Var.i(measuredWidth, measuredHeight), -2);
                h25Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (w4cVar.isInPreviewMode()) {
            int themedColor = w4cVar.getThemedColor(ctb.d6);
            Paint paint = this.n0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (w4cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), ctb.j0);
        } else {
            canvas2 = canvas;
        }
        if (w4cVar.N0 == null) {
            gl.P(canvas2, this, w4cVar.getThemedColor(ctb.d6), w4cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        w4c w4cVar = this.o0;
        aVar = ((e) w4cVar).actionBar;
        if (view == aVar && !w4cVar.isInPreviewMode()) {
            aVar2 = ((e) w4cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) w4cVar).actionBar;
            float height = aVar3.getHeight();
            wnc wncVar = w4cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((wncVar == null || wncVar.getVisibility() == 8) ? 0.0f : w4cVar.b1.getMeasuredHeight()) * w4cVar.X) + height)));
            ((ActionBarLayout) w4cVar.getParentLayout()).n(canvas, (int) ((1.0f - w4cVar.X) * 255.0f), measuredHeight);
            float f = w4cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = ctb.j0.getAlpha();
                    ctb.j0.setAlpha((int) (alpha * w4cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, ctb.j0);
                    ctb.j0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, ctb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & nr7.w1;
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
                            w4c w4cVar = this.o0;
                            if (!w4cVar.isInPreviewMode()) {
                                aVar = ((e) w4cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) w4cVar).actionBar;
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
        w4c w4cVar = this.o0;
        aw8 aw8Var = w4cVar.p0;
        if (aw8Var != null) {
            this.m0 = true;
            ViewGroup.LayoutParams layoutParams = aw8Var.getLayoutParams();
            int M = gl.M(51.0f);
            int i4 = w4cVar.h1;
            layoutParams.height = M + i4;
            w4cVar.p0.setPadding(0, 0, 0, i4);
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
