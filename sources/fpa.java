// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fpa extends oya {
    public boolean U;
    public final RectF V;
    public boolean W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public final gn g0;
    public final /* synthetic */ tpa h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpa(tpa tpaVar, Context context) {
        super(context, null);
        this.h0 = tpaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new epa(this, this);
        bm.B(p0c.u0(p0c.b5, tpaVar.H0));
        this.g0 = new gn(this, 0L, 350L, a73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        tpa tpaVar = this.h0;
        canvas.clipRect(0.0f, paddingTop + tpaVar.k2, getMeasuredWidth(), getMeasuredHeight() + tpaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qm0 qm0Var = this.h0.L2;
        if (!(view instanceof n54) || qm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        qm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(qm0Var.m());
        qm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // oya, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        tpa tpaVar = this.h0;
        Drawable drawable = tpaVar.I1;
        FrameLayout frameLayout = tpaVar.s1;
        canvas.translate(0.0f, tpaVar.k2);
        int M = bm.M(6.0f) + (tpaVar.g2 - tpaVar.r0) + this.a0;
        int M2 = ((tpaVar.g2 - tpaVar.r0) - bm.M(13.0f)) + this.a0;
        tpaVar.O1 = M2;
        int M3 = bm.M(60.0f) + getMeasuredHeight();
        int i = tpaVar.r0;
        int i2 = M3 + i;
        if (tpaVar.V) {
            f = 0.0f;
        } else {
            int i3 = tpaVar.x2.b;
            M += i3;
            f = this.g0.e(this.W && M2 + i < i3);
            M2 = bm.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = tpaVar.r0 + M2 + tpaVar.k2;
        if (tpaVar.n1 != f2) {
            tpaVar.n1 = f2;
            tpaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > tpaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + tpaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                b41 b41Var = b41.x;
                if (b41Var != null) {
                    f31 f31Var = b41Var.e;
                    if (f31Var != null) {
                        f31Var.setTop(true);
                    }
                    b41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = bm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = bm.M(4.0f) + M;
            RectF rectF = this.V;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            p0c.q0.setColor(p0c.u0(p0c.rj, tpaVar.H0));
            p0c.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = bm.B(p0c.u0(p0c.b5, tpaVar.H0)) > 0.721f && 0.0f > ((float) tpaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.b0 = this.a0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.W;
        tpa tpaVar = this.h0;
        if (z) {
            if (motionEvent.getAction() == 0 && tpaVar.g2 != 0 && motionEvent.getY() < tpaVar.g2 - bm.M(30.0f)) {
                tpaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
            tpaVar.dismiss();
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
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        tpa tpaVar = this.h0;
        yoa yoaVar = tpaVar.j1;
        int max = (tpaVar.d || J > bm.M(20.0f) || bm.E) ? 0 : Math.max(tpaVar.x2.d, yoaVar.getEmojiPadding());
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
                int i13 = i12 & xw7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.a0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - max) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (yoaVar != null && yoaVar.n(childAt)) {
                            if (bm.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == tpaVar.o1) {
                            i10 += tpaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.a0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (yoaVar != null) {
                        if (bm.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == tpaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = tpaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (yoaVar != null) {
                }
                if (childAt == tpaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        tpaVar.P0();
        tpaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        fpa fpaVar = this;
        tpa tpaVar = fpaVar.h0;
        uoa uoaVar = tpaVar.x1;
        FrameLayout frameLayout = tpaVar.T1;
        uoa uoaVar2 = tpaVar.w1;
        bi9 bi9Var = tpaVar.v1;
        int size = fpaVar.getLayoutParams().height > 0 ? fpaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        tpaVar.y1.G = fpaVar.getLayoutParams().height <= 0;
        tpaVar.A1.G = fpaVar.getLayoutParams().height <= 0;
        if (!tpaVar.V) {
            fpaVar.U = true;
            int i5 = tpaVar.s0;
            fpaVar.setPadding(i5, tpaVar.x2.b, i5, 0);
            fpaVar.U = false;
        }
        int paddingTop = size - fpaVar.getPaddingTop();
        int y = nu9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(tpaVar.D1.b(), tpaVar.B1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tpaVar.r0;
        if (bi9Var.getVisibility() != 8) {
            int y2 = nu9.y(103.0f, Math.max(2, (int) Math.ceil((tpaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tpaVar.r0;
            if (y2 > y) {
                y = bm.Y1(bi9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = bm.M((frameLayout != null ? 48 : 0) + 100) + tpaVar.x2.d;
        if (uoaVar2.getPaddingTop() != i6 || uoaVar2.getPaddingBottom() != M) {
            fpaVar.U = true;
            uoaVar2.setPadding(0, i6, 0, M);
            bi9Var.setPadding(0, i6, 0, M);
            fpaVar.U = false;
        }
        if (tpaVar.d && fpaVar.getLayoutParams().height <= 0 && uoaVar.getPaddingTop() != i6) {
            fpaVar.U = true;
            uoaVar.setPadding(0, 0, 0, bm.M((frameLayout == null ? 0 : 48) + 60) + tpaVar.x2.d);
            fpaVar.U = false;
        }
        boolean z = y >= size;
        fpaVar.W = z;
        fpaVar.a0 = z ? 0 : size - y;
        fpaVar.U = true;
        tpaVar.z0(false);
        fpaVar.U = false;
        fpaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = tpaVar.s0;
        FrameLayout frameLayout2 = tpaVar.p1;
        yoa yoaVar = tpaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = fpaVar.J();
        tpaVar.E2 = J;
        if (!yoaVar.N && J <= bm.M(20.0f) && !yoaVar.e && !yoaVar.O) {
            fpaVar.U = true;
            yoaVar.k();
            fpaVar.U = false;
        }
        fpaVar.U = true;
        if (tpaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                size3 -= tpaVar.d ? 0 : yoaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = yoaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!yoaVar.o()) {
                yoaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        fpaVar.U = false;
        int childCount = fpaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = fpaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!yoaVar.n(childAt)) {
                    fpaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!bm.E && !bm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), fpaVar.getPaddingTop() + (i11 - tpaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fpaVar.getPaddingTop() + (i11 - tpaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            fpaVar = this;
        }
        tpaVar.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.h0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
