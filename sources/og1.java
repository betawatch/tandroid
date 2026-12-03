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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class og1 extends wg1 {
    public final n1d r0;
    public final /* synthetic */ yg1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og1(yg1 yg1Var, Context context) {
        super(yg1Var, context);
        this.s0 = yg1Var;
        this.r0 = new n1d();
    }

    @Override // psa
    public final void U(Drawable drawable) {
        n1d n1dVar = this.r0;
        x25 c = n1dVar.c(drawable);
        n1dVar.a(c);
        Typeface typeface = pl.a;
        yg1 yg1Var = this.s0;
        yg1Var.a.a = c;
        l02 l02Var = yg1Var.X;
        if (l02Var != null) {
            l02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        qk4 qk4Var = qk4.f;
        if (qk4Var == null || !qk4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        rc0 rc0Var = (rc0) qk4.t().d;
        if (rc0Var == null) {
            return true;
        }
        rc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null || !u87Var.h4() || u87Var.T == 0) {
            return;
        }
        long B0 = u87.B0(u87Var.k);
        yg1 yg1Var = this.s0;
        if (B0 == (-yg1Var.f.id)) {
            MediaController.z().s0(yg1Var.N0(false), yg1Var.f0, yg1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            yg1 yg1Var = this.s0;
            if (i12 >= childCount) {
                yg1Var.h1();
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
                int i14 = i13 & es7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) yg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) yg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) yg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == yg1Var.I) {
                            int M = pl.M(24.0f);
                            aVar2 = ((e) yg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) yg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) yg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == yg1Var.X) {
                                i10 = 0;
                            } else if (childAt == yg1Var.w) {
                                i10 = -yg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == yg1Var.I) {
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
                if (childAt == yg1Var.I) {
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
        yg1 yg1Var = this.s0;
        x25 x25Var = yg1Var.a.a;
        if (x25Var instanceof y25) {
            ((y25) x25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) yg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) yg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) yg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) yg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == yg1Var.w || childAt == yg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), View.MeasureSpec.getSize(i2)) + (yg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == yg1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
