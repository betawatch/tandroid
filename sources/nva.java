// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nva extends c5b {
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
    public final /* synthetic */ bwa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nva(bwa bwaVar, Context context) {
        super(context, null);
        this.k0 = bwaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new mva(this, this);
        an.B(fqd.u0(fqd.b5, bwaVar.K0));
        this.j0 = new go(this, 0L, 350L, c93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        bwa bwaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + bwaVar.n2, getMeasuredWidth(), getMeasuredHeight() + bwaVar.n2 + an.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        eo0 eo0Var = this.k0.O2;
        if (!(view instanceof i94) || eo0Var == null) {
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

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // c5b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        bwa bwaVar = this.k0;
        Drawable drawable = bwaVar.L1;
        FrameLayout frameLayout = bwaVar.v1;
        canvas.translate(0.0f, bwaVar.n2);
        int M = an.M(6.0f) + (bwaVar.j2 - bwaVar.u0) + this.d0;
        int M2 = ((bwaVar.j2 - bwaVar.u0) - an.M(13.0f)) + this.d0;
        bwaVar.R1 = M2;
        int M3 = an.M(60.0f) + getMeasuredHeight();
        int i = bwaVar.u0;
        int i2 = M3 + i;
        if (bwaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = bwaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = an.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = bwaVar.u0 + M2 + bwaVar.n2;
        if (bwaVar.q1 != f2) {
            bwaVar.q1 = f2;
            bwaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > bwaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + bwaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                p51 p51Var = p51.x;
                if (p51Var != null) {
                    t41 t41Var = p51Var.e;
                    if (t41Var != null) {
                        t41Var.setTop(true);
                    }
                    p51Var.b();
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
            fqd.q0.setColor(fqd.u0(fqd.rj, bwaVar.K0));
            fqd.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), fqd.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = an.B(fqd.u0(fqd.b5, bwaVar.K0)) > 0.721f && 0.0f > ((float) bwaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        bwa bwaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && bwaVar.j2 != 0 && motionEvent.getY() < bwaVar.j2 - an.M(30.0f)) {
                bwaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - an.M(30.0f)) {
            bwaVar.dismiss();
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
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        bwa bwaVar = this.k0;
        gva gvaVar = bwaVar.m1;
        int max = (bwaVar.d || J > an.M(20.0f) || an.E) ? 0 : Math.max(bwaVar.A2.d, gvaVar.getEmojiPadding());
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
                int i13 = i12 & q28.w1;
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
                        if (gvaVar != null && gvaVar.n(childAt)) {
                            if (an.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == bwaVar.r1) {
                            i10 += bwaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (gvaVar != null) {
                        if (an.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == bwaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = bwaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (gvaVar != null) {
                }
                if (childAt == bwaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        bwaVar.P0();
        bwaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        nva nvaVar = this;
        bwa bwaVar = nvaVar.k0;
        cva cvaVar = bwaVar.A1;
        FrameLayout frameLayout = bwaVar.W1;
        cva cvaVar2 = bwaVar.z1;
        pn9 pn9Var = bwaVar.y1;
        int size = nvaVar.getLayoutParams().height > 0 ? nvaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        bwaVar.B1.G = nvaVar.getLayoutParams().height <= 0;
        bwaVar.D1.G = nvaVar.getLayoutParams().height <= 0;
        if (!bwaVar.Y) {
            nvaVar.a0 = true;
            int i5 = bwaVar.v0;
            nvaVar.setPadding(i5, bwaVar.A2.b, i5, 0);
            nvaVar.a0 = false;
        }
        int paddingTop = size - nvaVar.getPaddingTop();
        int x = dd9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(bwaVar.G1.b(), bwaVar.E1.b() - 1) / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bwaVar.u0;
        if (pn9Var.getVisibility() != 8) {
            int x2 = dd9.x(103.0f, Math.max(2, (int) Math.ceil((bwaVar.F1.b() - 1) / 4.0f)), an.M(48.0f) + an.M(103.0f)) + bwaVar.u0;
            if (x2 > x) {
                x = an.Y1(pn9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = an.M((frameLayout != null ? 48 : 0) + 100) + bwaVar.A2.d;
        if (cvaVar2.getPaddingTop() != i6 || cvaVar2.getPaddingBottom() != M) {
            nvaVar.a0 = true;
            cvaVar2.setPadding(0, i6, 0, M);
            pn9Var.setPadding(0, i6, 0, M);
            nvaVar.a0 = false;
        }
        if (bwaVar.d && nvaVar.getLayoutParams().height <= 0 && cvaVar.getPaddingTop() != i6) {
            nvaVar.a0 = true;
            cvaVar.setPadding(0, 0, 0, an.M((frameLayout == null ? 0 : 48) + 60) + bwaVar.A2.d);
            nvaVar.a0 = false;
        }
        boolean z = x >= size;
        nvaVar.c0 = z;
        nvaVar.d0 = z ? 0 : size - x;
        nvaVar.a0 = true;
        bwaVar.z0(false);
        nvaVar.a0 = false;
        nvaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = bwaVar.v0;
        FrameLayout frameLayout2 = bwaVar.s1;
        gva gvaVar = bwaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = nvaVar.J();
        bwaVar.H2 = J;
        if (!gvaVar.Q && J <= an.M(20.0f) && !gvaVar.e && !gvaVar.R) {
            nvaVar.a0 = true;
            gvaVar.k();
            nvaVar.a0 = false;
        }
        nvaVar.a0 = true;
        if (bwaVar.H2 <= an.M(20.0f)) {
            if (!an.E) {
                size3 -= bwaVar.d ? 0 : gvaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = gvaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!gvaVar.o()) {
                gvaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        nvaVar.a0 = false;
        int childCount = nvaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = nvaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!gvaVar.n(childAt)) {
                    nvaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!an.E && !an.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (an.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(200.0f), nvaVar.getPaddingTop() + (i11 - bwaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nvaVar.getPaddingTop() + (i11 - bwaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            nvaVar = this;
        }
        bwaVar.P0();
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
