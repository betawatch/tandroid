// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bq8 extends i6b {
    public int a0;
    public boolean b0;
    public int c0;
    public final /* synthetic */ gq8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq8(gq8 gq8Var, Context context) {
        super(context, null);
        this.d0 = gq8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        g14 g14Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.a0;
        int i12 = i3 - i;
        gq8 gq8Var = this.d0;
        if (i11 != i12) {
            this.a0 = i12;
            ta2 ta2Var = gq8Var.P;
            if (ta2Var != null) {
                ta2Var.f();
            }
            o8 o8Var = gq8Var.q0;
            if (o8Var != null && o8Var.isShowing()) {
                gq8Var.q0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (gq8Var.h0 == null || gq8Var.d0.getParent() != this || cn.M(20.0f) < 0 || cn.E || cn.S1()) ? 0 : gq8Var.h0.getEmojiPadding();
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
                int i15 = i14 & j38.w1;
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
                        g14Var = gq8Var.h0;
                        if (g14Var != null && g14Var.n(childAt)) {
                            if (cn.S1()) {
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
                    g14Var = gq8Var.h0;
                    if (g14Var != null) {
                        if (cn.S1()) {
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
                g14Var = gq8Var.h0;
                if (g14Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        g14 g14Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = cn.S1();
        gq8 gq8Var = this.d0;
        if (S1) {
            gq8Var.k0 = (byte) 4;
        } else {
            Point point = cn.q;
            if (point.x > point.y) {
                gq8Var.k0 = (byte) 4;
            } else {
                gq8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - cn.M(4.0f)) - cn.M(4.0f)) / gq8Var.k0;
        gq8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            cn.g3(new aq8(this, (byte) 0));
        }
        boolean z = gq8Var.c0;
        cq8 cq8Var = gq8Var.Q;
        if (z) {
            cq8Var.x1(1);
        } else {
            cq8Var.x1(Math.max(1, ((gq8Var.k0 - 1) * cn.M(2.0f)) + (gq8Var.V * gq8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (cn.M(20.0f) >= 0 && !cn.E && gq8Var.h0 != null && gq8Var.d0.getParent() == this) {
            size4 -= gq8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        if (J > cn.M(20.0f) && (g14Var = gq8Var.h0) != null) {
            this.b0 = true;
            g14Var.k();
            this.b0 = false;
        }
        g14 g14Var2 = gq8Var.h0;
        if (g14Var2 != null && g14Var2.e) {
            gq8Var.fragmentView.setTranslationY(0.0f);
            gq8Var.O.setTranslationY(0.0f);
            gq8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            int i5 = makeMeasureSpec;
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                g14 g14Var3 = gq8Var.h0;
                if (g14Var3 == null || !g14Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i5, 0);
                } else if (!cn.E && !cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (cn.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(cn.S1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - cn.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - cn.m), TLObject.FLAG_30));
                }
            }
            i4++;
            makeMeasureSpec = i5;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }
}
