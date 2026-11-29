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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mg1 extends ug1 {
    public final gyc n0;
    public final /* synthetic */ wg1 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg1(wg1 wg1Var, Context context) {
        super(wg1Var, context);
        this.o0 = wg1Var;
        this.n0 = new gyc();
    }

    @Override // rpa
    public final void T(Drawable drawable) {
        if (drawable instanceof lj7) {
            ((lj7) drawable).o();
        }
        gyc gycVar = this.n0;
        f15 c = gycVar.c(drawable);
        gycVar.a(c);
        Typeface typeface = hm.a;
        wg1 wg1Var = this.o0;
        wg1Var.a.a = c;
        i02 i02Var = wg1Var.X;
        if (i02Var != null) {
            i02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bj4 bj4Var = bj4.f;
        if (bj4Var == null || !bj4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        tc0 tc0Var = (tc0) bj4.t().d;
        if (tc0Var == null) {
            return true;
        }
        tc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null || !s67Var.g4() || s67Var.T == 0) {
            return;
        }
        long B0 = s67.B0(s67Var.k);
        wg1 wg1Var = this.o0;
        if (B0 == (-wg1Var.f.id)) {
            MediaController.z().s0(wg1Var.N0(false), wg1Var.f0, wg1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            wg1 wg1Var = this.o0;
            if (i12 >= childCount) {
                wg1Var.h1();
                R();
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
                int i14 = i13 & op7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) wg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) wg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) wg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == wg1Var.I) {
                            int L = hm.L(24.0f);
                            aVar2 = ((e) wg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) wg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= L - i11;
                        } else {
                            aVar = ((e) wg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == wg1Var.X) {
                                i10 = 0;
                            } else if (childAt == wg1Var.w) {
                                i10 = -wg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == wg1Var.I) {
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
                if (childAt == wg1Var.I) {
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
        wg1 wg1Var = this.o0;
        f15 f15Var = wg1Var.a.a;
        if (f15Var instanceof g15) {
            ((g15) f15Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) wg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) wg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) wg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) wg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == wg1Var.w || childAt == wg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(hm.L(10.0f), View.MeasureSpec.getSize(i2)) + (wg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == wg1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
