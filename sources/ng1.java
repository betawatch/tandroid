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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ng1 extends vg1 {
    public final d3d r0;
    public final /* synthetic */ xg1 s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng1(xg1 xg1Var, Context context) {
        super(xg1Var, context);
        this.s0 = xg1Var;
        this.r0 = new d3d();
    }

    @Override // bua
    public final void U(Drawable drawable) {
        d3d d3dVar = this.r0;
        f35 c = d3dVar.c(drawable);
        d3dVar.a(c);
        Typeface typeface = pl.a;
        xg1 xg1Var = this.s0;
        xg1Var.a.a = c;
        k02 k02Var = xg1Var.X;
        if (k02Var != null) {
            k02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bl4 bl4Var = bl4.f;
        if (bl4Var == null || !bl4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        rc0 rc0Var = (rc0) bl4.t().d;
        if (rc0Var == null) {
            return true;
        }
        rc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null || !e97Var.h4() || e97Var.T == 0) {
            return;
        }
        long B0 = e97.B0(e97Var.k);
        xg1 xg1Var = this.s0;
        if (B0 == (-xg1Var.f.id)) {
            MediaController.z().s0(xg1Var.N0(false), xg1Var.f0, xg1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
                int i14 = i13 & rt7.w1;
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
                            int M = pl.M(24.0f);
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
        f35 f35Var = xg1Var.a.a;
        if (f35Var instanceof g35) {
            ((g35) f35Var).b(size, size2);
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
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pl.M(10.0f), View.MeasureSpec.getSize(i2)) + (xg1Var.e << 1), TLObject.FLAG_30));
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
