// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sb8 extends gla {
    public int a0;
    public boolean b0;
    public int c0;
    public final /* synthetic */ wb8 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb8(wb8 wb8Var, Context context) {
        super(context, null);
        this.d0 = wb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        zu3 zu3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.a0;
        int i12 = i3 - i;
        wb8 wb8Var = this.d0;
        if (i11 != i12) {
            this.a0 = i12;
            st stVar = wb8Var.P;
            if (stVar != null) {
                stVar.f();
            }
            o8 o8Var = wb8Var.q0;
            if (o8Var != null && o8Var.isShowing()) {
                wb8Var.q0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (wb8Var.h0 == null || wb8Var.d0.getParent() != this || pm.M(20.0f) < 0 || pm.E || pm.S1()) ? 0 : wb8Var.h0.getEmojiPadding();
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
                int i15 = i14 & jq7.w1;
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
                        zu3Var = wb8Var.h0;
                        if (zu3Var != null && zu3Var.n(childAt)) {
                            if (pm.S1()) {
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
                    zu3Var = wb8Var.h0;
                    if (zu3Var != null) {
                        if (pm.S1()) {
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
                zu3Var = wb8Var.h0;
                if (zu3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zu3 zu3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean S1 = pm.S1();
        wb8 wb8Var = this.d0;
        if (S1) {
            wb8Var.k0 = (byte) 4;
        } else {
            Point point = pm.q;
            if (point.x > point.y) {
                wb8Var.k0 = (byte) 4;
            } else {
                wb8Var.k0 = (byte) 3;
            }
        }
        this.b0 = true;
        int M = ((size2 - pm.M(4.0f)) - pm.M(4.0f)) / wb8Var.k0;
        wb8Var.V = M;
        if (this.c0 != M) {
            this.c0 = M;
            pm.h3(new rb8(this, (byte) 0));
        }
        boolean z = wb8Var.c0;
        tb8 tb8Var = wb8Var.Q;
        if (z) {
            tb8Var.x1(1);
        } else {
            tb8Var.x1(Math.max(1, ((wb8Var.k0 - 1) * pm.M(2.0f)) + (wb8Var.V * wb8Var.k0)));
        }
        this.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int J = J();
        if (pm.M(20.0f) >= 0 && !pm.E && wb8Var.h0 != null && wb8Var.d0.getParent() == this) {
            size4 -= wb8Var.h0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        if (J > pm.M(20.0f) && (zu3Var = wb8Var.h0) != null) {
            this.b0 = true;
            zu3Var.k();
            this.b0 = false;
        }
        zu3 zu3Var2 = wb8Var.h0;
        if (zu3Var2 != null && zu3Var2.e) {
            wb8Var.fragmentView.setTranslationY(0.0f);
            wb8Var.O.setTranslationY(0.0f);
            wb8Var.R.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            int i5 = makeMeasureSpec;
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                zu3 zu3Var3 = wb8Var.h0;
                if (zu3Var3 == null || !zu3Var3.n(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i5, 0);
                } else if (!pm.E && !pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(pm.S1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - pm.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - pm.m), TLObject.FLAG_30));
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
