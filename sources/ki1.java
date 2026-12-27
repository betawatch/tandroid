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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ki1 extends ri1 {
    public final r0f b0;
    public final /* synthetic */ ti1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki1(ti1 ti1Var, Context context) {
        super(ti1Var, context);
        this.c0 = ti1Var;
        this.b0 = new r0f();
    }

    @Override // c5b
    public final void M(Drawable drawable) {
        r0f r0fVar = this.b0;
        va5 c = r0fVar.c(drawable);
        r0fVar.a(c);
        Typeface typeface = an.a;
        ti1 ti1Var = this.c0;
        ti1Var.a.a = c;
        h22 h22Var = ti1Var.a0;
        if (h22Var != null) {
            h22Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lq4 lq4Var = lq4.f;
        if (lq4Var == null || !lq4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        le0 le0Var = (le0) lq4.p().d;
        if (le0Var == null) {
            return true;
        }
        le0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null || !hh7Var.s4() || hh7Var.T == 0) {
            return;
        }
        long E0 = hh7.E0(hh7Var.k);
        ti1 ti1Var = this.c0;
        if (E0 == (-ti1Var.f.id)) {
            MediaController.x().o0(ti1Var.V0(false), ti1Var.i0, ti1Var.h0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            ti1 ti1Var = this.c0;
            if (i12 >= childCount) {
                ti1Var.p1();
                K();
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
                int i14 = i13 & q28.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) ti1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) ti1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) ti1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == ti1Var.L) {
                            int M = an.M(24.0f);
                            aVar2 = ((e) ti1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) ti1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) ti1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.P || childAt == ti1Var.a0) {
                                i10 = 0;
                            } else if (childAt == ti1Var.w) {
                                i10 = -ti1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == ti1Var.L) {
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
                if (childAt == ti1Var.L) {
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
        ti1 ti1Var = this.c0;
        va5 va5Var = ti1Var.a.a;
        if (va5Var instanceof za5) {
            za5 za5Var = (za5) va5Var;
            za5Var.h = size;
            za5Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) ti1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ti1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) ti1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) ti1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == ti1Var.w || childAt == ti1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(an.M(10.0f), View.MeasureSpec.getSize(i2)) + (ti1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == ti1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
