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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class i7c extends bva {
    public boolean T;
    public final Paint U;
    public final /* synthetic */ z7c V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7c(z7c z7cVar, Context context) {
        super(context, null);
        this.V = z7cVar;
        setWillNotDraw(false);
        this.U = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        z7c z7cVar = this.V;
        v45 v45Var = z7cVar.k1;
        v45 v45Var2 = z7cVar.j1;
        ct3 ct3Var = z7cVar.i1;
        if (Build.VERSION.SDK_INT >= 31 && ct3Var != null) {
            z7cVar.z0();
            am3 am3Var = z7cVar.N0;
            int measuredWidth = am3Var != null ? am3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            am3 am3Var2 = z7cVar.N0;
            int measuredHeight = am3Var2 != null ? am3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (v45Var2 != null && !v45Var2.r && v45Var2.j(measuredWidth, measuredHeight)) {
                ct3Var.b(v45Var2.h(measuredWidth, measuredHeight), -3);
                v45Var2.i();
            }
            if (v45Var != null && !v45Var.r && v45Var.j(measuredWidth, measuredHeight)) {
                ct3Var.b(v45Var.h(measuredWidth, measuredHeight), -2);
                v45Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (z7cVar.isInPreviewMode()) {
            int themedColor = z7cVar.getThemedColor(jwb.d6);
            Paint paint = this.U;
            paint.setColor(themedColor);
            paint.setAlpha((int) (z7cVar.X * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), am.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), jwb.j0);
        } else {
            canvas2 = canvas;
        }
        if (z7cVar.N0 == null) {
            am.P(canvas2, this, z7cVar.getThemedColor(jwb.d6), z7cVar.h1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        z7c z7cVar = this.V;
        aVar = ((e) z7cVar).actionBar;
        if (view == aVar && !z7cVar.isInPreviewMode()) {
            aVar2 = ((e) z7cVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) z7cVar).actionBar;
            float height = aVar3.getHeight();
            brc brcVar = z7cVar.b1;
            int measuredHeight = (int) (y + ((int) ((((brcVar == null || brcVar.getVisibility() == 8) ? 0.0f : z7cVar.b1.getMeasuredHeight()) * z7cVar.X) + height)));
            ((ActionBarLayout) z7cVar.getParentLayout()).n(canvas, (int) ((1.0f - z7cVar.X) * 255.0f), measuredHeight);
            float f = z7cVar.X;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = jwb.j0.getAlpha();
                    jwb.j0.setAlpha((int) (alpha * z7cVar.X));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, jwb.j0);
                    jwb.j0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, jwb.j0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & ru7.w1;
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
                            z7c z7cVar = this.V;
                            if (!z7cVar.isInPreviewMode()) {
                                aVar = ((e) z7cVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) z7cVar).actionBar;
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
        z7c z7cVar = this.V;
        dz8 dz8Var = z7cVar.p0;
        if (dz8Var != null) {
            this.T = true;
            ViewGroup.LayoutParams layoutParams = dz8Var.getLayoutParams();
            int M = am.M(51.0f);
            int i4 = z7cVar.h1;
            layoutParams.height = M + i4;
            z7cVar.p0.setPadding(0, 0, 0, i4);
            this.T = false;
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
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}
