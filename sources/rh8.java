// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rh8 extends jwa {
    public int U;
    public boolean V;
    public int W;
    public final /* synthetic */ wh8 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh8(wh8 wh8Var, Context context) {
        super(context, null);
        this.a0 = wh8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        jx3 jx3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.U;
        int i12 = i3 - i;
        wh8 wh8Var = this.a0;
        if (i11 != i12) {
            this.U = i12;
            t82 t82Var = wh8Var.M;
            if (t82Var != null) {
                t82Var.f();
            }
            o8 o8Var = wh8Var.n0;
            if (o8Var != null && o8Var.isShowing()) {
                wh8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (wh8Var.e0 == null || wh8Var.a0.getParent() != this || bm.M(20.0f) < 0 || bm.E || bm.R1()) ? 0 : wh8Var.e0.getEmojiPadding();
        setBottomClip(emojiPadding);
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i14 = layoutParams.gravity;
                if (i14 == -1) {
                    i14 = 51;
                }
                int i15 = i14 & ov7.w1;
                int i16 = i14 & 7;
                if (i16 == 1) {
                    i5 = ((i12 - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i16 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i15 == 16) {
                        if (i15 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                        } else if (i15 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - emojiPadding) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        jx3Var = wh8Var.e0;
                        if (jx3Var != null && jx3Var.n(childAt)) {
                            if (bm.R1()) {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - emojiPadding) - i2) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    jx3Var = wh8Var.e0;
                    if (jx3Var != null) {
                        if (bm.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (i12 - measuredWidth) - layoutParams.rightMargin;
                    i6 = getPaddingRight();
                }
                i7 = i5 - i6;
                if (i15 == 16) {
                }
                i10 = i8 - i9;
                jx3Var = wh8Var.e0;
                if (jx3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jx3 jx3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean R1 = bm.R1();
        wh8 wh8Var = this.a0;
        if (R1) {
            wh8Var.h0 = (byte) 4;
        } else {
            Point point = bm.q;
            if (point.x > point.y) {
                wh8Var.h0 = (byte) 4;
            } else {
                wh8Var.h0 = (byte) 3;
            }
        }
        this.V = true;
        int M = ((size2 - bm.M(4.0f)) - bm.M(4.0f)) / wh8Var.h0;
        wh8Var.S = M;
        if (this.W != M) {
            this.W = M;
            bm.f3(new e38(this, (byte) 22));
        }
        boolean z = wh8Var.Z;
        sh8 sh8Var = wh8Var.N;
        if (z) {
            sh8Var.x1(1);
        } else {
            sh8Var.x1(Math.max(1, ((wh8Var.h0 - 1) * bm.M(2.0f)) + (wh8Var.S * wh8Var.h0)));
        }
        this.V = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (bm.M(20.0f) >= 0 && !bm.E && wh8Var.e0 != null && wh8Var.a0.getParent() == this) {
            size4 -= wh8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > bm.M(20.0f) && (jx3Var = wh8Var.e0) != null) {
            this.V = true;
            jx3Var.k();
            this.V = false;
        }
        jx3 jx3Var2 = wh8Var.e0;
        if (jx3Var2 != null && jx3Var2.e) {
            wh8Var.fragmentView.setTranslationY(0.0f);
            wh8Var.L.setTranslationY(0.0f);
            wh8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                jx3 jx3Var3 = wh8Var.e0;
                if (jx3Var3 == null || !jx3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!bm.E && !bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.R1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - bm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - bm.m), TLObject.FLAG_30));
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }
}
