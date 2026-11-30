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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r1c extends jpa {
    public boolean g0;
    public final Paint h0;
    public final /* synthetic */ k2c i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1c(k2c k2cVar, Context context) {
        super(context, null);
        this.i0 = k2cVar;
        setWillNotDraw(false);
        this.h0 = new Paint();
    }

    @Override // jpa
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        if (Build.VERSION.SDK_INT >= 29 && kha.f()) {
            k2c k2cVar = this.i0;
            if (k2cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                k2cVar.j1.e(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(ep7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jpa
    public final void J(Canvas canvas, ArrayList arrayList) {
        int i = 0;
        while (true) {
            k2c k2cVar = this.i0;
            if (i >= k2cVar.O.getChildCount()) {
                return;
            }
            View childAt = k2cVar.O.getChildAt(i);
            if (childAt.getY() < gl.M(100.0f) && childAt.getVisibility() == 0) {
                int save = canvas.save();
                canvas.translate(childAt.getX() + k2cVar.O.getX(), childAt.getY() + k2cVar.O.getY() + getY());
                if (arrayList != null && (childAt instanceof gpa)) {
                    arrayList.add((gpa) childAt);
                }
                childAt.draw(canvas);
                canvas.restoreToCount(save);
            }
            i++;
        }
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        k2c k2cVar = this.i0;
        o05 o05Var = k2cVar.k1;
        o05 o05Var2 = k2cVar.j1;
        dr3 dr3Var = k2cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && dr3Var != null) {
            k2cVar.x0();
            dk3 dk3Var = k2cVar.N0;
            int measuredWidth = dk3Var != null ? dk3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            dk3 dk3Var2 = k2cVar.N0;
            int measuredHeight = dk3Var2 != null ? dk3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (o05Var2 != null && !o05Var2.r && o05Var2.k(measuredWidth, measuredHeight)) {
                dr3Var.b(o05Var2.i(measuredWidth, measuredHeight), -3);
                o05Var2.j();
            }
            if (o05Var != null && !o05Var.r && o05Var.k(measuredWidth, measuredHeight)) {
                dr3Var.b(o05Var.i(measuredWidth, measuredHeight), -2);
                o05Var.j();
            }
        }
        super.dispatchDraw(canvas);
        if (k2cVar.isInPreviewMode()) {
            int themedColor = k2cVar.getThemedColor(pqb.d6);
            Paint paint = this.h0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (k2cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), gl.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), pqb.j0);
        } else {
            canvas2 = canvas;
        }
        if (k2cVar.N0 == null) {
            gl.P(canvas2, this, k2cVar.getThemedColor(pqb.d6), k2cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        k2c k2cVar = this.i0;
        aVar = ((e) k2cVar).actionBar;
        if (view == aVar && !k2cVar.isInPreviewMode()) {
            aVar2 = ((e) k2cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) k2cVar).actionBar;
            float height = aVar3.getHeight();
            llc llcVar = k2cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((llcVar == null || llcVar.getVisibility() == 8) ? 0.0f : k2cVar.b1.getMeasuredHeight()) * k2cVar.X) + height)));
            ((ActionBarLayout) k2cVar.getParentLayout()).n(canvas, (int) ((1.0f - k2cVar.X) * 255.0f), measuredHeight);
            float f = k2cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = pqb.j0.getAlpha();
                    pqb.j0.setAlpha((int) (alpha * k2cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, pqb.j0);
                    pqb.j0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, pqb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & ep7.w1;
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
                            k2c k2cVar = this.i0;
                            if (!k2cVar.isInPreviewMode()) {
                                aVar = ((e) k2cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) k2cVar).actionBar;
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
        k2c k2cVar = this.i0;
        ot8 ot8Var = k2cVar.p0;
        if (ot8Var != null) {
            this.g0 = true;
            ViewGroup.LayoutParams layoutParams = ot8Var.getLayoutParams();
            int M = gl.M(51.0f);
            int i4 = k2cVar.h1;
            layoutParams.height = M + i4;
            k2cVar.p0.setPadding(0, 0, 0, i4);
            this.g0 = false;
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
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
