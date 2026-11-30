// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class eb8 extends jpa {
    public int g0;
    public boolean h0;
    public int i0;
    public final /* synthetic */ jb8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb8(jb8 jb8Var, Context context) {
        super(context, null);
        this.j0 = jb8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8  */
    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        su3 su3Var;
        int measuredHeight;
        int measuredHeight2;
        int i11 = this.g0;
        int i12 = i3 - i;
        jb8 jb8Var = this.j0;
        if (i11 != i12) {
            this.g0 = i12;
            s20 s20Var = jb8Var.M;
            if (s20Var != null) {
                s20Var.f();
            }
            m8 m8Var = jb8Var.n0;
            if (m8Var != null && m8Var.isShowing()) {
                jb8Var.n0.d(true);
            }
        }
        int childCount = getChildCount();
        int emojiPadding = (jb8Var.e0 == null || jb8Var.a0.getParent() != this || gl.M(20.0f) < 0 || gl.E || gl.P1()) ? 0 : jb8Var.e0.getEmojiPadding();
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
                int i15 = i14 & ep7.w1;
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
                            i8 = me4.f(i4, emojiPadding, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        su3Var = jb8Var.e0;
                        if (su3Var != null && su3Var.l(childAt)) {
                            if (gl.P1()) {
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
                    su3Var = jb8Var.e0;
                    if (su3Var != null) {
                        if (gl.P1()) {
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
                su3Var = jb8Var.e0;
                if (su3Var != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        su3 su3Var;
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        boolean P1 = gl.P1();
        jb8 jb8Var = this.j0;
        if (P1) {
            jb8Var.h0 = (byte) 4;
        } else {
            Point point = gl.q;
            if (point.x > point.y) {
                jb8Var.h0 = (byte) 4;
            } else {
                jb8Var.h0 = (byte) 3;
            }
        }
        this.h0 = true;
        int M = ((size2 - gl.M(4.0f)) - gl.M(4.0f)) / jb8Var.h0;
        jb8Var.S = M;
        if (this.i0 != M) {
            this.i0 = M;
            gl.d3(new h58(this, (byte) 9));
        }
        boolean z = jb8Var.Z;
        fb8 fb8Var = jb8Var.N;
        if (z) {
            fb8Var.x1(1);
        } else {
            fb8Var.x1(Math.max(1, ((jb8Var.h0 - 1) * gl.M(2.0f)) + (jb8Var.S * jb8Var.h0)));
        }
        this.h0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        setMeasuredDimension(size3, size4);
        int Q = Q();
        if (gl.M(20.0f) >= 0 && !gl.E && jb8Var.e0 != null && jb8Var.a0.getParent() == this) {
            size4 -= jb8Var.e0.getEmojiPadding();
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30);
        }
        int i3 = size4;
        int i4 = makeMeasureSpec;
        if (Q > gl.M(20.0f) && (su3Var = jb8Var.e0) != null) {
            this.h0 = true;
            su3Var.j();
            this.h0 = false;
        }
        su3 su3Var2 = jb8Var.e0;
        if (su3Var2 != null && su3Var2.e) {
            jb8Var.fragmentView.setTranslationY(0.0f);
            jb8Var.L.setTranslationY(0.0f);
            jb8Var.O.setTranslationY(0.0f);
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt != null && childAt.getVisibility() != 8) {
                su3 su3Var3 = jb8Var.e0;
                if (su3Var3 == null || !su3Var3.l(childAt)) {
                    measureChildWithMargins(childAt, i, 0, i4, 0);
                } else if (!gl.E && !gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(gl.P1() ? 200.0f : 320.0f), getPaddingTop() + (i3 - gl.m)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (i3 - gl.m), TLObject.FLAG_30));
                }
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h0) {
            return;
        }
        super.requestLayout();
    }
}
