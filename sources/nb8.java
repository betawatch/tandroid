// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nb8 extends rpa {
    public int m0;
    public boolean n0;
    public int o0;
    public final /* synthetic */ sb8 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb8(sb8 sb8Var, Context context) {
        super(context, null);
        this.p0 = sb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        qv3 qv3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.m0;
        int i12 = i3 - i;
        sb8 sb8Var = this.p0;
        if (i11 != i12) {
            this.m0 = i12;
            s30 s30Var = sb8Var.M;
            if (s30Var != null) {
                s30Var.f();
            }
            m8 m8Var = sb8Var.n0;
            if (m8Var != null && m8Var.isShowing()) {
                sb8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (sb8Var.e0 == null || sb8Var.a0.getParent() != this || hm.L(20.0f) < 0 || hm.E || hm.O1()) ? 0 : sb8Var.e0.getEmojiPadding();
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
                int i15 = i14 & op7.w1;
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
                            i8 = te4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        qv3Var = sb8Var.e0;
                        if (qv3Var != null && qv3Var.l(childAt)) {
                            if (hm.O1()) {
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
                    qv3Var = sb8Var.e0;
                    if (qv3Var != null) {
                        if (hm.O1()) {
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
                qv3Var = sb8Var.e0;
                if (qv3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qv3 qv3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean O1 = hm.O1();
        sb8 sb8Var = this.p0;
        if (O1) {
            sb8Var.h0 = (byte) 4;
        } else {
            Point point = hm.q;
            if (point.x > point.y) {
                sb8Var.h0 = (byte) 4;
            } else {
                sb8Var.h0 = (byte) 3;
            }
        }
        this.n0 = true;
        int L = ((size2 - hm.L(4.0f)) - hm.L(4.0f)) / sb8Var.h0;
        sb8Var.S = L;
        if (this.o0 != L) {
            this.o0 = L;
            hm.c3(new z48(this, (byte) 11));
        }
        boolean z = sb8Var.Z;
        ob8 ob8Var = sb8Var.N;
        if (z) {
            ob8Var.x1(1);
        } else {
            ob8Var.x1(Math.max(1, ((sb8Var.h0 - 1) * hm.L(2.0f)) + (sb8Var.S * sb8Var.h0)));
        }
        this.n0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (hm.L(20.0f) >= 0 && !hm.E && sb8Var.e0 != null && sb8Var.a0.getParent() == this) {
            size4 -= sb8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > hm.L(20.0f) && (qv3Var = sb8Var.e0) != null) {
            this.n0 = true;
            qv3Var.j();
            this.n0 = false;
        }
        qv3 qv3Var2 = sb8Var.e0;
        if (qv3Var2 != null && qv3Var2.e) {
            sb8Var.fragmentView.setTranslationY(0.0f);
            sb8Var.L.setTranslationY(0.0f);
            sb8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                qv3 qv3Var3 = sb8Var.e0;
                if (qv3Var3 == null || !qv3Var3.l(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!hm.E && !hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(hm.O1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - hm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - hm.m), TLObject.FLAG_30));
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n0) {
            return;
        }
        super.requestLayout();
    }
}
