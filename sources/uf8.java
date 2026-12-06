// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uf8 extends kua {
    public int T;
    public boolean U;
    public int V;
    public final /* synthetic */ zf8 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf8(zf8 zf8Var, Context context) {
        super(context, null);
        this.W = zf8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        tw3 tw3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.T;
        int i12 = i3 - i;
        zf8 zf8Var = this.W;
        if (i11 != i12) {
            this.T = i12;
            v30 v30Var = zf8Var.M;
            if (v30Var != null) {
                v30Var.f();
            }
            o8 o8Var = zf8Var.n0;
            if (o8Var != null && o8Var.isShowing()) {
                zf8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (zf8Var.e0 == null || zf8Var.a0.getParent() != this || ul.M(20.0f) < 0 || ul.E || ul.Q1()) ? 0 : zf8Var.e0.getEmojiPadding();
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
                int i15 = i14 & yt7.w1;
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
                            i8 = xg4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        tw3Var = zf8Var.e0;
                        if (tw3Var != null && tw3Var.n(childAt)) {
                            if (ul.Q1()) {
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
                    tw3Var = zf8Var.e0;
                    if (tw3Var != null) {
                        if (ul.Q1()) {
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
                tw3Var = zf8Var.e0;
                if (tw3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tw3 tw3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean Q1 = ul.Q1();
        zf8 zf8Var = this.W;
        if (Q1) {
            zf8Var.h0 = (byte) 4;
        } else {
            Point point = ul.q;
            if (point.x > point.y) {
                zf8Var.h0 = (byte) 4;
            } else {
                zf8Var.h0 = (byte) 3;
            }
        }
        this.U = true;
        int M = ((size2 - ul.M(4.0f)) - ul.M(4.0f)) / zf8Var.h0;
        zf8Var.S = M;
        if (this.V != M) {
            this.V = M;
            ul.e3(new k58(this, (byte) 18));
        }
        boolean z = zf8Var.Z;
        vf8 vf8Var = zf8Var.N;
        if (z) {
            vf8Var.x1(1);
        } else {
            vf8Var.x1(Math.max(1, ((zf8Var.h0 - 1) * ul.M(2.0f)) + (zf8Var.S * zf8Var.h0)));
        }
        this.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (ul.M(20.0f) >= 0 && !ul.E && zf8Var.e0 != null && zf8Var.a0.getParent() == this) {
            size4 -= zf8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (J > ul.M(20.0f) && (tw3Var = zf8Var.e0) != null) {
            this.U = true;
            tw3Var.k();
            this.U = false;
        }
        tw3 tw3Var2 = zf8Var.e0;
        if (tw3Var2 != null && tw3Var2.e) {
            zf8Var.fragmentView.setTranslationY(0.0f);
            zf8Var.L.setTranslationY(0.0f);
            zf8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                tw3 tw3Var3 = zf8Var.e0;
                if (tw3Var3 == null || !tw3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!ul.E && !ul.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (ul.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(ul.Q1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - ul.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - ul.m), TLObject.FLAG_30));
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
