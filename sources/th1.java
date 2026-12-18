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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class th1 extends ai1 {
    public final kgd b0;
    public final /* synthetic */ ci1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(ci1 ci1Var, Context context) {
        super(ci1Var, context);
        this.c0 = ci1Var;
        this.b0 = new kgd();
    }

    @Override // l4b
    public final void M(Drawable drawable) {
        kgd kgdVar = this.b0;
        t95 c = kgdVar.c(drawable);
        kgdVar.a(c);
        Typeface typeface = cm.a;
        ci1 ci1Var = this.c0;
        ci1Var.a.a = c;
        s12 s12Var = ci1Var.a0;
        if (s12Var != null) {
            s12Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        pp4 pp4Var = pp4.f;
        if (pp4Var == null || !pp4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        nd0 nd0Var = (nd0) pp4.p().d;
        if (nd0Var == null) {
            return true;
        }
        nd0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null || !ug7Var.l4() || ug7Var.T == 0) {
            return;
        }
        long B0 = ug7.B0(ug7Var.k);
        ci1 ci1Var = this.c0;
        if (B0 == (-ci1Var.f.id)) {
            MediaController.x().o0(ci1Var.V0(false), ci1Var.i0, ci1Var.h0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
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
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            ci1 ci1Var = this.c0;
            if (i12 >= childCount) {
                ci1Var.p1();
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
                int i14 = i13 & v18.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) ci1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) ci1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) ci1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == ci1Var.L) {
                            int M = cm.M(24.0f);
                            aVar2 = ((e) ci1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) ci1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) ci1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.P || childAt == ci1Var.a0) {
                                i10 = 0;
                            } else if (childAt == ci1Var.w) {
                                i10 = -ci1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == ci1Var.L) {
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
                if (childAt == ci1Var.L) {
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
        ci1 ci1Var = this.c0;
        t95 t95Var = ci1Var.a.a;
        if (t95Var instanceof x95) {
            x95 x95Var = (x95) t95Var;
            x95Var.h = size;
            x95Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) ci1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ci1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) ci1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) ci1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == ci1Var.w || childAt == ci1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(cm.M(10.0f), View.MeasureSpec.getSize(i2)) + (ci1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == ci1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
