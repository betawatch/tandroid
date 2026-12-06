// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cla extends kua {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final zm f0;
    public final /* synthetic */ qla g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cla(qla qlaVar, Context context) {
        super(context, null);
        this.g0 = qlaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new bla(this, this);
        ul.B(svb.w0(svb.h5, qlaVar.H0));
        this.f0 = new zm(this, 0L, 350L, n63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        qla qlaVar = this.g0;
        canvas.clipRect(0.0f, paddingTop + qlaVar.k2, getMeasuredWidth(), getMeasuredHeight() + qlaVar.k2 + ul.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lm0 lm0Var = this.g0.L2;
        if (!(view instanceof w44) || lm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        lm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(lm0Var.m());
        lm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jb jbVar = this.I;
        jbVar.b = this;
        jbVar.c();
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        qla qlaVar = this.g0;
        Drawable drawable = qlaVar.I1;
        FrameLayout frameLayout = qlaVar.s1;
        canvas.translate(0.0f, qlaVar.k2);
        int M = ul.M(6.0f) + (qlaVar.g2 - qlaVar.r0) + this.W;
        int M2 = ((qlaVar.g2 - qlaVar.r0) - ul.M(13.0f)) + this.W;
        qlaVar.O1 = M2;
        int M3 = ul.M(60.0f) + getMeasuredHeight();
        int i = qlaVar.r0;
        int i2 = M3 + i;
        if (qlaVar.V) {
            f = 0.0f;
        } else {
            int i3 = qlaVar.x2.b;
            M += i3;
            f = this.f0.d(this.V && M2 + i < i3);
            M2 = ul.W1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = qlaVar.r0 + M2 + qlaVar.k2;
        if (qlaVar.n1 != f2) {
            qlaVar.n1 = f2;
            qlaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > qlaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + qlaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                z31 z31Var = z31.x;
                if (z31Var != null) {
                    d31 d31Var = z31Var.e;
                    if (d31Var != null) {
                        d31Var.setTop(true);
                    }
                    z31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = ul.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = ul.M(4.0f) + M;
            RectF rectF = this.U;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            svb.s0.setColor(svb.w0(svb.xj, qlaVar.H0));
            svb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = ul.B(svb.w0(svb.h5, qlaVar.H0)) > 0.721f && 0.0f > ((float) qlaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.a0 = this.W;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.V;
        qla qlaVar = this.g0;
        if (z) {
            if (motionEvent.getAction() == 0 && qlaVar.g2 != 0 && motionEvent.getY() < qlaVar.g2 - ul.M(30.0f)) {
                qlaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - ul.M(30.0f)) {
            qlaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        qla qlaVar = this.g0;
        vka vkaVar = qlaVar.j1;
        int max = (qlaVar.d || J > ul.M(20.0f) || ul.E) ? 0 : Math.max(qlaVar.x2.d, vkaVar.getEmojiPadding());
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
                int i13 = i12 & yt7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.W + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = xg4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (vkaVar != null && vkaVar.n(childAt)) {
                            if (ul.Q1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == qlaVar.o1) {
                            i10 += qlaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.W + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (vkaVar != null) {
                        if (ul.Q1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == qlaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = qlaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (vkaVar != null) {
                }
                if (childAt == qlaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        qlaVar.O0();
        qlaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        cla claVar = this;
        qla qlaVar = claVar.g0;
        rka rkaVar = qlaVar.x1;
        FrameLayout frameLayout = qlaVar.T1;
        rka rkaVar2 = qlaVar.w1;
        ce9 ce9Var = qlaVar.v1;
        int size = claVar.getLayoutParams().height > 0 ? claVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        qlaVar.y1.G = claVar.getLayoutParams().height <= 0;
        qlaVar.A1.G = claVar.getLayoutParams().height <= 0;
        if (!qlaVar.V) {
            claVar.T = true;
            int i5 = qlaVar.s0;
            claVar.setPadding(i5, qlaVar.x2.b, i5, 0);
            claVar.T = false;
        }
        int paddingTop = size - claVar.getPaddingTop();
        int y = to9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(qlaVar.D1.b(), qlaVar.B1.b() - 1) / 4.0f)), ul.M(48.0f) + ul.M(103.0f)) + qlaVar.r0;
        if (ce9Var.getVisibility() != 8) {
            int y2 = to9.y(103.0f, Math.max(2, (int) Math.ceil((qlaVar.C1.b() - 1) / 4.0f)), ul.M(48.0f) + ul.M(103.0f)) + qlaVar.r0;
            if (y2 > y) {
                y = ul.W1(ce9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = ul.M((frameLayout != null ? 48 : 0) + 100) + qlaVar.x2.d;
        if (rkaVar2.getPaddingTop() != i6 || rkaVar2.getPaddingBottom() != M) {
            claVar.T = true;
            rkaVar2.setPadding(0, i6, 0, M);
            ce9Var.setPadding(0, i6, 0, M);
            claVar.T = false;
        }
        if (qlaVar.d && claVar.getLayoutParams().height <= 0 && rkaVar.getPaddingTop() != i6) {
            claVar.T = true;
            rkaVar.setPadding(0, 0, 0, ul.M((frameLayout == null ? 0 : 48) + 60) + qlaVar.x2.d);
            claVar.T = false;
        }
        boolean z = y >= size;
        claVar.V = z;
        claVar.W = z ? 0 : size - y;
        claVar.T = true;
        qlaVar.y0(false);
        claVar.T = false;
        claVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = qlaVar.s0;
        FrameLayout frameLayout2 = qlaVar.p1;
        vka vkaVar = qlaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = claVar.J();
        qlaVar.E2 = J;
        if (!vkaVar.N && J <= ul.M(20.0f) && !vkaVar.e && !vkaVar.O) {
            claVar.T = true;
            vkaVar.k();
            claVar.T = false;
        }
        claVar.T = true;
        if (qlaVar.E2 <= ul.M(20.0f)) {
            if (!ul.E) {
                size3 -= qlaVar.d ? 0 : vkaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = vkaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!vkaVar.o()) {
                vkaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        claVar.T = false;
        int childCount = claVar.getChildCount();
        while (i4 < childCount) {
            View childAt = claVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!vkaVar.n(childAt)) {
                    claVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!ul.E && !ul.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (ul.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(200.0f), claVar.getPaddingTop() + (i11 - qlaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(claVar.getPaddingTop() + (i11 - qlaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            claVar = this;
        }
        qlaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.g0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }
}
