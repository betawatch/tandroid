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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uhc extends l4b {
    public boolean a0;
    public final Paint b0;
    public final /* synthetic */ lic c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uhc(lic licVar, Context context) {
        super(context, null);
        this.c0 = licVar;
        setWillNotDraw(false);
        this.b0 = new Paint();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        lic licVar = this.c0;
        ca5 ca5Var = licVar.n1;
        ca5 ca5Var2 = licVar.m1;
        jw3 jw3Var = licVar.l1;
        if (Build.VERSION.SDK_INT >= 31 && jw3Var != null) {
            licVar.G0();
            bp3 bp3Var = licVar.Q0;
            int measuredWidth = bp3Var != null ? bp3Var.fragmentView.getMeasuredWidth() : getMeasuredWidth();
            bp3 bp3Var2 = licVar.Q0;
            int measuredHeight = bp3Var2 != null ? bp3Var2.fragmentView.getMeasuredHeight() : getMeasuredHeight();
            if (ca5Var2 != null && !ca5Var2.r && ca5Var2.j(measuredWidth, measuredHeight)) {
                jw3Var.b(ca5Var2.h(measuredWidth, measuredHeight), -3);
                ca5Var2.i();
            }
            if (ca5Var != null && !ca5Var.r && ca5Var.j(measuredWidth, measuredHeight)) {
                jw3Var.b(ca5Var.h(measuredWidth, measuredHeight), -2);
                ca5Var.i();
            }
        }
        super.dispatchDraw(canvas);
        if (licVar.isInPreviewMode()) {
            int themedColor = licVar.getThemedColor(j6c.X5);
            Paint paint = this.b0;
            paint.setColor(themedColor);
            paint.setAlpha((int) (licVar.a0 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), cm.m, paint);
            canvas2.drawLine(0.0f, 0.0f, 0.0f, getHeight(), j6c.h0);
        } else {
            canvas2 = canvas;
        }
        if (licVar.Q0 == null) {
            cm.P(canvas2, this, licVar.getThemedColor(j6c.X5), licVar.k1, 1.0f);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a aVar;
        a aVar2;
        a aVar3;
        lic licVar = this.c0;
        aVar = ((e) licVar).actionBar;
        if (view == aVar && !licVar.isInPreviewMode()) {
            aVar2 = ((e) licVar).actionBar;
            float y = aVar2.getY();
            aVar3 = ((e) licVar).actionBar;
            float height = aVar3.getHeight();
            o3d o3dVar = licVar.e1;
            int measuredHeight = (int) (y + ((int) ((((o3dVar == null || o3dVar.getVisibility() == 8) ? 0.0f : licVar.e1.getMeasuredHeight()) * licVar.a0) + height)));
            ((ActionBarLayout) licVar.getParentLayout()).n(canvas, (int) ((1.0f - licVar.a0) * 255.0f), measuredHeight);
            float f = licVar.a0;
            if (f > 0.0f) {
                if (f < 1.0f) {
                    int alpha = j6c.h0.getAlpha();
                    j6c.h0.setAlpha((int) (alpha * licVar.a0));
                    float f2 = measuredHeight;
                    canvas.drawLine(0.0f, f2, getMeasuredWidth(), f2, j6c.h0);
                    j6c.h0.setAlpha(alpha);
                } else {
                    float f3 = measuredHeight;
                    canvas.drawLine(0.0f, f3, getMeasuredWidth(), f3, j6c.h0);
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i13 = i12 & v18.w1;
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
                            lic licVar = this.c0;
                            if (!licVar.isInPreviewMode()) {
                                aVar = ((e) licVar).actionBar;
                                int top = aVar.getTop();
                                aVar2 = ((e) licVar).actionBar;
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
        lic licVar = this.c0;
        d79 d79Var = licVar.s0;
        if (d79Var != null) {
            this.a0 = true;
            ViewGroup.LayoutParams layoutParams = d79Var.getLayoutParams();
            int M = cm.M(51.0f);
            int i4 = licVar.k1;
            layoutParams.height = M + i4;
            licVar.s0.setPadding(0, 0, 0, i4);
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
