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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ag1 extends ig1 {
    public final s0d n0;
    public final /* synthetic */ kg1 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag1(kg1 kg1Var, Context context) {
        super(kg1Var, context);
        this.o0 = kg1Var;
        this.n0 = new s0d();
    }

    @Override // wra
    public final void T(Drawable drawable) {
        if (drawable instanceof tk7) {
            ((tk7) drawable).o();
        }
        s0d s0dVar = this.n0;
        b25 c = s0dVar.c(drawable);
        s0dVar.a(c);
        Typeface typeface = gl.a;
        kg1 kg1Var = this.o0;
        kg1Var.a.a = c;
        xz1 xz1Var = kg1Var.X;
        if (xz1Var != null) {
            xz1Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wj4 wj4Var = wj4.f;
        if (wj4Var == null || !wj4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        dc0 dc0Var = (dc0) wj4.t().d;
        if (dc0Var == null) {
            return true;
        }
        dc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null || !z77Var.g4() || z77Var.T == 0) {
            return;
        }
        long B0 = z77.B0(z77Var.k);
        kg1 kg1Var = this.o0;
        if (B0 == (-kg1Var.f.id)) {
            MediaController.z().s0(kg1Var.N0(false), kg1Var.f0, kg1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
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
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            kg1 kg1Var = this.o0;
            if (i12 >= childCount) {
                kg1Var.h1();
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
                int i14 = i13 & or7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) kg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) kg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) kg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == kg1Var.I) {
                            int M = gl.M(24.0f);
                            aVar2 = ((e) kg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) kg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) kg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == kg1Var.X) {
                                i10 = 0;
                            } else if (childAt == kg1Var.w) {
                                i10 = -kg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == kg1Var.I) {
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
                if (childAt == kg1Var.I) {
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
        kg1 kg1Var = this.o0;
        b25 b25Var = kg1Var.a.a;
        if (b25Var instanceof c25) {
            ((c25) b25Var).b(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) kg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) kg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) kg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == kg1Var.w || childAt == kg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(gl.M(10.0f), View.MeasureSpec.getSize(i2)) + (kg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == kg1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
