// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hg8 extends jwa {
    public int U;
    public boolean V;
    public final /* synthetic */ jg8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg8(jg8 jg8Var, Context context) {
        super(context, null);
        this.W = jg8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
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
        jg8 jg8Var = this.W;
        if (i11 != i12) {
            this.U = i12;
            o8 o8Var = jg8Var.L;
            if (o8Var != null && o8Var.isShowing()) {
                jg8Var.L.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (bm.M(20.0f) < 0 || bm.E || bm.R1()) ? 0 : jg8Var.P.getEmojiPadding();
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
                        jx3Var = jg8Var.P;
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
                    jx3Var = jg8Var.P;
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
                jx3Var = jg8Var.P;
                if (jx3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hg8 hg8Var;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int M = bm.M(20.0f);
        int i4 = 0;
        jg8 jg8Var = this.W;
        if (M < 0) {
            this.V = true;
            jg8Var.P.k();
            this.V = false;
        } else if (!bm.E) {
            size2 -= jg8Var.P.getEmojiPadding();
            i2 = View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30);
        }
        int i5 = i2;
        int childCount = getChildCount();
        while (i4 < childCount) {
            View childAt = this.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                jx3 jx3Var = jg8Var.P;
                if (jx3Var == null || !jx3Var.n(childAt)) {
                    hg8Var = this;
                    i3 = i;
                    hg8Var.measureChildWithMargins(childAt, i3, 0, i5, 0);
                    i4++;
                    this = hg8Var;
                    i = i3;
                } else if (!bm.E && !bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(bm.R1() ? 200.0f : 320.0f), this.getPaddingTop() + (size2 - bm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.getPaddingTop() + (size2 - bm.m), TLObject.FLAG_30));
                }
            }
            hg8Var = this;
            i3 = i;
            i4++;
            this = hg8Var;
            i = i3;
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
