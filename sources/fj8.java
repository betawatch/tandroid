// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fj8 extends uwa {
    public int a0;
    public boolean b0;
    public int c0;
    public final /* synthetic */ kj8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj8(kj8 kj8Var, Context context) {
        super(context, null);
        this.d0 = kj8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        ay3 ay3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.a0;
        int i12 = i3 - i;
        kj8 kj8Var = this.d0;
        if (i11 != i12) {
            this.a0 = i12;
            n82 n82Var = kj8Var.P;
            if (n82Var != null) {
                n82Var.f();
            }
            m8 m8Var = kj8Var.q0;
            if (m8Var != null && m8Var.isShowing()) {
                kj8Var.q0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (kj8Var.h0 == null || kj8Var.d0.getParent() != this || nm.M(20.0f) < 0 || nm.E || nm.S1()) ? 0 : kj8Var.h0.getEmojiPadding();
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
                int i15 = i14 & ex7.w1;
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
                        ay3Var = kj8Var.h0;
                        if (ay3Var != null && ay3Var.n(childAt)) {
                            if (nm.S1()) {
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
                    ay3Var = kj8Var.h0;
                    if (ay3Var != null) {
                        if (nm.S1()) {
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
                ay3Var = kj8Var.h0;
                if (ay3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ay3 ay3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = nm.S1();
        kj8 kj8Var = this.d0;
        if (S1) {
            kj8Var.k0 = (byte) 4;
        } else {
            Point point = nm.q;
            if (point.x > point.y) {
                kj8Var.k0 = (byte) 4;
            } else {
                kj8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - nm.M(4.0f)) - nm.M(4.0f)) / kj8Var.k0;
        kj8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            nm.h3(new zh8(this, (byte) 4));
        }
        boolean z = kj8Var.c0;
        gj8 gj8Var = kj8Var.Q;
        if (z) {
            gj8Var.x1(1);
        } else {
            gj8Var.x1(Math.max(1, ((kj8Var.k0 - 1) * nm.M(2.0f)) + (kj8Var.V * kj8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (nm.M(20.0f) >= 0 && !nm.E && kj8Var.h0 != null && kj8Var.d0.getParent() == this) {
            size4 -= kj8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > nm.M(20.0f) && (ay3Var = kj8Var.h0) != null) {
            this.b0 = true;
            ay3Var.k();
            this.b0 = false;
        }
        ay3 ay3Var2 = kj8Var.h0;
        if (ay3Var2 != null && ay3Var2.e) {
            kj8Var.fragmentView.setTranslationY(0.0f);
            kj8Var.O.setTranslationY(0.0f);
            kj8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                ay3 ay3Var3 = kj8Var.h0;
                if (ay3Var3 == null || !ay3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!nm.E && !nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(nm.S1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - nm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - nm.m), TLObject.FLAG_30));
                }
            }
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
