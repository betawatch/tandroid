// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fe8 extends psa {
    public int q0;
    public boolean r0;
    public int s0;
    public final /* synthetic */ ke8 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe8(ke8 ke8Var, Context context) {
        super(context, null);
        this.t0 = ke8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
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
        ow3 ow3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.q0;
        int i12 = i3 - i;
        ke8 ke8Var = this.t0;
        if (i11 != i12) {
            this.q0 = i12;
            q30 q30Var = ke8Var.M;
            if (q30Var != null) {
                q30Var.f();
            }
            m8 m8Var = ke8Var.n0;
            if (m8Var != null && m8Var.isShowing()) {
                ke8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (ke8Var.e0 == null || ke8Var.a0.getParent() != this || pl.M(20.0f) < 0 || pl.E || pl.Q1()) ? 0 : ke8Var.e0.getEmojiPadding();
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
                int i15 = i14 & es7.w1;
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
                            i8 = en4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        ow3Var = ke8Var.e0;
                        if (ow3Var != null && ow3Var.n(childAt)) {
                            if (pl.Q1()) {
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
                    ow3Var = ke8Var.e0;
                    if (ow3Var != null) {
                        if (pl.Q1()) {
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
                ow3Var = ke8Var.e0;
                if (ow3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ow3 ow3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean Q1 = pl.Q1();
        ke8 ke8Var = this.t0;
        if (Q1) {
            ke8Var.h0 = (byte) 4;
        } else {
            Point point = pl.q;
            if (point.x > point.y) {
                ke8Var.h0 = (byte) 4;
            } else {
                ke8Var.h0 = (byte) 3;
            }
        }
        this.r0 = true;
        int M = ((size2 - pl.M(4.0f)) - pl.M(4.0f)) / ke8Var.h0;
        ke8Var.S = M;
        if (this.s0 != M) {
            this.s0 = M;
            pl.e3(new v58(this, (byte) 13));
        }
        boolean z = ke8Var.Z;
        ge8 ge8Var = ke8Var.N;
        if (z) {
            ge8Var.x1(1);
        } else {
            ge8Var.x1(Math.max(1, ((ke8Var.h0 - 1) * pl.M(2.0f)) + (ke8Var.S * ke8Var.h0)));
        }
        this.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int R = R();
        if (pl.M(20.0f) >= 0 && !pl.E && ke8Var.e0 != null && ke8Var.a0.getParent() == this) {
            size4 -= ke8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (R > pl.M(20.0f) && (ow3Var = ke8Var.e0) != null) {
            this.r0 = true;
            ow3Var.k();
            this.r0 = false;
        }
        ow3 ow3Var2 = ke8Var.e0;
        if (ow3Var2 != null && ow3Var2.e) {
            ke8Var.fragmentView.setTranslationY(0.0f);
            ke8Var.L.setTranslationY(0.0f);
            ke8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                ow3 ow3Var3 = ke8Var.e0;
                if (ow3Var3 == null || !ow3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!pl.E && !pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(pl.Q1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - pl.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - pl.m), TLObject.FLAG_30));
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
