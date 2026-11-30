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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class of1 extends wf1 {
    public final wxc h0;
    public final /* synthetic */ yf1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(yf1 yf1Var, Context context) {
        super(yf1Var, context);
        this.i0 = yf1Var;
        this.h0 = new wxc();
    }

    @Override // jpa
    public final void T(Drawable drawable) {
        if (drawable instanceof pi7) {
            ((pi7) drawable).o();
        }
        wxc wxcVar = this.h0;
        j05 c = wxcVar.c(drawable);
        wxcVar.a(c);
        Typeface typeface = gl.a;
        yf1 yf1Var = this.i0;
        yf1Var.a.a = c;
        mz1 mz1Var = yf1Var.X;
        if (mz1Var != null) {
            mz1Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        si4 si4Var = si4.f;
        if (si4Var == null || !si4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        tb0 tb0Var = (tb0) si4.r().d;
        if (tb0Var == null) {
            return true;
        }
        tb0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null || !y57Var.g4() || y57Var.T == 0) {
            return;
        }
        long B0 = y57.B0(y57Var.k);
        yf1 yf1Var = this.i0;
        if (B0 == (-yf1Var.f.id)) {
            MediaController.z().t0(yf1Var.M0(false), yf1Var.f0, yf1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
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
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            yf1 yf1Var = this.i0;
            if (i12 >= childCount) {
                yf1Var.g1();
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
                int i14 = i13 & ep7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) yf1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) yf1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) yf1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == yf1Var.I) {
                            int M = gl.M(24.0f);
                            aVar2 = ((e) yf1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) yf1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) yf1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == yf1Var.X) {
                                i10 = 0;
                            } else if (childAt == yf1Var.w) {
                                i10 = -yf1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == yf1Var.I) {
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
                if (childAt == yf1Var.I) {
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
        yf1 yf1Var = this.i0;
        j05 j05Var = yf1Var.a.a;
        if (j05Var instanceof k05) {
            ((k05) j05Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yf1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) yf1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yf1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) yf1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == yf1Var.w || childAt == yf1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), View.MeasureSpec.getSize(i2)) + (yf1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == yf1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
