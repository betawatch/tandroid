// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nwa extends b6b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final go j0;
    public final /* synthetic */ bxa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwa(bxa bxaVar, Context context) {
        super(context, null);
        this.k0 = bxaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new mwa(this, this);
        an.B(ord.u0(ord.b5, bxaVar.K0));
        this.j0 = new go(this, 0L, 350L, d93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        bxa bxaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + bxaVar.n2, getMeasuredWidth(), getMeasuredHeight() + bxaVar.n2 + an.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eo0 eo0Var = this.k0.O2;
        if (!(view instanceof j94) || eo0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        eo0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(eo0Var.m());
        eo0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // b6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        bxa bxaVar = this.k0;
        Drawable drawable = bxaVar.L1;
        FrameLayout frameLayout = bxaVar.v1;
        canvas.translate(0.0f, bxaVar.n2);
        int M = an.M(6.0f) + (bxaVar.j2 - bxaVar.u0) + this.d0;
        int M2 = ((bxaVar.j2 - bxaVar.u0) - an.M(13.0f)) + this.d0;
        bxaVar.R1 = M2;
        int M3 = an.M(60.0f) + getMeasuredHeight();
        int i = bxaVar.u0;
        int i2 = M3 + i;
        if (bxaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = bxaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = an.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = bxaVar.u0 + M2 + bxaVar.n2;
        if (bxaVar.q1 != f2) {
            bxaVar.q1 = f2;
            bxaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > bxaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + bxaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                q51 q51Var = q51.x;
                if (q51Var != null) {
                    u41 u41Var = q51Var.e;
                    if (u41Var != null) {
                        u41Var.setTop(true);
                    }
                    q51Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = an.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = an.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            ord.q0.setColor(ord.u0(ord.rj, bxaVar.K0));
            ord.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = an.B(ord.u0(ord.b5, bxaVar.K0)) > 0.721f && 0.0f > ((float) bxaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        bxa bxaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && bxaVar.j2 != 0 && motionEvent.getY() < bxaVar.j2 - an.M(30.0f)) {
                bxaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - an.M(30.0f)) {
            bxaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        bxa bxaVar = this.k0;
        gwa gwaVar = bxaVar.m1;
        int max = (bxaVar.d || J > an.M(20.0f) || an.E) ? 0 : Math.max(bxaVar.A2.d, gwaVar.getEmojiPadding());
        setBottomClip(max);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & e38.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.d0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - max) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (gwaVar != null && gwaVar.n(childAt)) {
                            if (an.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == bxaVar.r1) {
                            i10 += bxaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (gwaVar != null) {
                        if (an.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == bxaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = bxaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (gwaVar != null) {
                }
                if (childAt == bxaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        bxaVar.P0();
        bxaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        nwa nwaVar = this;
        bxa bxaVar = nwaVar.k0;
        cwa cwaVar = bxaVar.A1;
        FrameLayout frameLayout = bxaVar.W1;
        cwa cwaVar2 = bxaVar.z1;
        oo9 oo9Var = bxaVar.y1;
        int size = nwaVar.getLayoutParams().height > 0 ? nwaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        bxaVar.B1.G = nwaVar.getLayoutParams().height <= 0;
        bxaVar.D1.G = nwaVar.getLayoutParams().height <= 0;
        if (!bxaVar.Y) {
            nwaVar.a0 = true;
            int i5 = bxaVar.v0;
            nwaVar.setPadding(i5, bxaVar.A2.b, i5, 0);
            nwaVar.a0 = false;
        }
        int paddingTop = size - nwaVar.getPaddingTop();
        int x = de9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(bxaVar.G1.b(), bxaVar.E1.b() - 1) / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bxaVar.u0;
        if (oo9Var.getVisibility() != 8) {
            int x2 = de9.x(103.0f, Math.max(2, (int) Math.ceil((bxaVar.F1.b() - 1) / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bxaVar.u0;
            if (x2 > x) {
                x = an.Y1(oo9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = an.M((frameLayout != null ? 48 : 0) + 100) + bxaVar.A2.d;
        if (cwaVar2.getPaddingTop() != i6 || cwaVar2.getPaddingBottom() != M) {
            nwaVar.a0 = true;
            cwaVar2.setPadding(0, i6, 0, M);
            oo9Var.setPadding(0, i6, 0, M);
            nwaVar.a0 = false;
        }
        if (bxaVar.d && nwaVar.getLayoutParams().height <= 0 && cwaVar.getPaddingTop() != i6) {
            nwaVar.a0 = true;
            cwaVar.setPadding(0, 0, 0, an.M((frameLayout == null ? 0 : 48) + 60) + bxaVar.A2.d);
            nwaVar.a0 = false;
        }
        boolean z = x >= size;
        nwaVar.c0 = z;
        nwaVar.d0 = z ? 0 : size - x;
        nwaVar.a0 = true;
        bxaVar.z0(false);
        nwaVar.a0 = false;
        nwaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = bxaVar.v0;
        FrameLayout frameLayout2 = bxaVar.s1;
        gwa gwaVar = bxaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = nwaVar.J();
        bxaVar.H2 = J;
        if (!gwaVar.Q && J <= an.M(20.0f) && !gwaVar.e && !gwaVar.R) {
            nwaVar.a0 = true;
            gwaVar.k();
            nwaVar.a0 = false;
        }
        nwaVar.a0 = true;
        if (bxaVar.H2 <= an.M(20.0f)) {
            if (!an.E) {
                size3 -= bxaVar.d ? 0 : gwaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = gwaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!gwaVar.o()) {
                gwaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        nwaVar.a0 = false;
        int childCount = nwaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = nwaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!gwaVar.n(childAt)) {
                    nwaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!an.E && !an.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (an.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(200.0f), nwaVar.getPaddingTop() + (i11 - bxaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nwaVar.getPaddingTop() + (i11 - bxaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            nwaVar = this;
        }
        bxaVar.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.k0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
