// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ee8 extends osa {
    public int q0;
    public boolean r0;
    public int s0;
    public final /* synthetic */ je8 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee8(je8 je8Var, Context context) {
        super(context, null);
        this.t0 = je8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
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
        nw3 nw3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.q0;
        int i12 = i3 - i;
        je8 je8Var = this.t0;
        if (i11 != i12) {
            this.q0 = i12;
            p30 p30Var = je8Var.M;
            if (p30Var != null) {
                p30Var.f();
            }
            m8 m8Var = je8Var.n0;
            if (m8Var != null && m8Var.isShowing()) {
                je8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (je8Var.e0 == null || je8Var.a0.getParent() != this || ol.M(20.0f) < 0 || ol.E || ol.P1()) ? 0 : je8Var.e0.getEmojiPadding();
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
                int i15 = i14 & ds7.w1;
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
                            i8 = ig4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        nw3Var = je8Var.e0;
                        if (nw3Var != null && nw3Var.n(childAt)) {
                            if (ol.P1()) {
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
                    nw3Var = je8Var.e0;
                    if (nw3Var != null) {
                        if (ol.P1()) {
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
                nw3Var = je8Var.e0;
                if (nw3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        nw3 nw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = ol.P1();
        je8 je8Var = this.t0;
        if (P1) {
            je8Var.h0 = (byte) 4;
        } else {
            Point point = ol.q;
            if (point.x > point.y) {
                je8Var.h0 = (byte) 4;
            } else {
                je8Var.h0 = (byte) 3;
            }
        }
        this.r0 = true;
        int M = ((size2 - ol.M(4.0f)) - ol.M(4.0f)) / je8Var.h0;
        je8Var.S = M;
        if (this.s0 != M) {
            this.s0 = M;
            ol.d3(new u58(this, (byte) 13));
        }
        boolean z = je8Var.Z;
        fe8 fe8Var = je8Var.N;
        if (z) {
            fe8Var.x1(1);
        } else {
            fe8Var.x1(Math.max(1, ((je8Var.h0 - 1) * ol.M(2.0f)) + (je8Var.S * je8Var.h0)));
        }
        this.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int R = R();
        if (ol.M(20.0f) >= 0 && !ol.E && je8Var.e0 != null && je8Var.a0.getParent() == this) {
            size4 -= je8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (R > ol.M(20.0f) && (nw3Var = je8Var.e0) != null) {
            this.r0 = true;
            nw3Var.k();
            this.r0 = false;
        }
        nw3 nw3Var2 = je8Var.e0;
        if (nw3Var2 != null && nw3Var2.e) {
            je8Var.fragmentView.setTranslationY(0.0f);
            je8Var.L.setTranslationY(0.0f);
            je8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                nw3 nw3Var3 = je8Var.e0;
                if (nw3Var3 == null || !nw3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!ol.E && !ol.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (ol.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(ol.P1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - ol.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - ol.m), TLObject.FLAG_30));
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }
}
