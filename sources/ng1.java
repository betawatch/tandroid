// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ng1 extends vg1 {
    public final m1d r0;
    public final /* synthetic */ xg1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng1(xg1 xg1Var, Context context) {
        super(xg1Var, context);
        this.s0 = xg1Var;
        this.r0 = new m1d();
    }

    @Override // osa
    public final void U(Drawable drawable) {
        m1d m1dVar = this.r0;
        v25 c = m1dVar.c(drawable);
        m1dVar.a(c);
        Typeface typeface = ol.a;
        xg1 xg1Var = this.s0;
        xg1Var.a.a = c;
        k02 k02Var = xg1Var.X;
        if (k02Var != null) {
            k02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pk4 pk4Var = pk4.f;
        if (pk4Var == null || !pk4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        qc0 qc0Var = (qc0) pk4.t().d;
        if (qc0Var == null) {
            return true;
        }
        qc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s87 s87Var = MediaController.y().v0;
        if (s87Var == null || !s87Var.g4() || s87Var.T == 0) {
            return;
        }
        long B0 = s87.B0(s87Var.k);
        xg1 xg1Var = this.s0;
        if (B0 == (-xg1Var.f.id)) {
            MediaController.y().r0(xg1Var.N0(false), xg1Var.f0, xg1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            xg1 xg1Var = this.s0;
            if (i12 >= childCount) {
                xg1Var.h1();
                S();
                return;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ds7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) xg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) xg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) xg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == xg1Var.I) {
                            int M = ol.M(24.0f);
                            aVar2 = ((e) xg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) xg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) xg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == xg1Var.X) {
                                i10 = 0;
                            } else if (childAt == xg1Var.w) {
                                i10 = -xg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == xg1Var.I) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = i3 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt == xg1Var.I) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
            i12++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xg1 xg1Var = this.s0;
        v25 v25Var = xg1Var.a.a;
        if (v25Var instanceof w25) {
            ((w25) v25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) xg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) xg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) xg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) xg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == xg1Var.w || childAt == xg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(ol.M(10.0f), View.MeasureSpec.getSize(i2)) + (xg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == xg1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
