// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rla extends bva {
    public boolean T;
    public final RectF U;
    public boolean V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public final fn f0;
    public final /* synthetic */ gma g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(gma gmaVar, Context context) {
        super(context, null);
        this.g0 = gmaVar;
        this.T = false;
        this.U = new RectF();
        this.I = new qla(this, this);
        am.B(jwb.w0(jwb.h5, gmaVar.H0));
        this.f0 = new fn(this, 0L, 350L, r63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        gma gmaVar = this.g0;
        canvas.clipRect(0.0f, paddingTop + gmaVar.k2, getMeasuredWidth(), getMeasuredHeight() + gmaVar.k2 + am.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.g0.L2;
        if (!(view instanceof y44) || rm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        rm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(rm0Var.m());
        rm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jb jbVar = this.I;
        jbVar.b = this;
        jbVar.c();
    }

    @Override // bva, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        gma gmaVar = this.g0;
        Drawable drawable = gmaVar.I1;
        FrameLayout frameLayout = gmaVar.s1;
        canvas.translate(0.0f, gmaVar.k2);
        int M = am.M(6.0f) + (gmaVar.g2 - gmaVar.r0) + this.W;
        int M2 = ((gmaVar.g2 - gmaVar.r0) - am.M(13.0f)) + this.W;
        gmaVar.O1 = M2;
        int M3 = am.M(60.0f) + getMeasuredHeight();
        int i = gmaVar.r0;
        int i2 = M3 + i;
        if (gmaVar.V) {
            f = 0.0f;
        } else {
            int i3 = gmaVar.x2.b;
            M += i3;
            f = this.f0.d(this.V && M2 + i < i3);
            M2 = am.X1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = gmaVar.r0 + M2 + gmaVar.k2;
        if (gmaVar.n1 != f2) {
            gmaVar.n1 = f2;
            gmaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > gmaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + gmaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    i31 i31Var = e41Var.e;
                    if (i31Var != null) {
                        i31Var.setTop(true);
                    }
                    e41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = am.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = am.M(4.0f) + M;
            RectF rectF = this.U;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            jwb.s0.setColor(jwb.w0(jwb.xj, gmaVar.H0));
            jwb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), jwb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = am.B(jwb.w0(jwb.h5, gmaVar.H0)) > 0.721f && 0.0f > ((float) gmaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.a0 = this.W;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.V;
        gma gmaVar = this.g0;
        if (z) {
            if (motionEvent.getAction() == 0 && gmaVar.g2 != 0 && motionEvent.getY() < gmaVar.g2 - am.M(30.0f)) {
                gmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.W - am.M(30.0f)) {
            gmaVar.dismiss();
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
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        gma gmaVar = this.g0;
        kla klaVar = gmaVar.j1;
        int max = (gmaVar.d || J > am.M(20.0f) || am.E) ? 0 : Math.max(gmaVar.x2.d, klaVar.getEmojiPadding());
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
                int i13 = i12 & ru7.w1;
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
                            i8 = ah4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (klaVar != null && klaVar.n(childAt)) {
                            if (am.R1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == gmaVar.o1) {
                            i10 += gmaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.W + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (klaVar != null) {
                        if (am.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == gmaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = gmaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (klaVar != null) {
                }
                if (childAt == gmaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        gmaVar.O0();
        gmaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        rla rlaVar = this;
        gma gmaVar = rlaVar.g0;
        gla glaVar = gmaVar.x1;
        FrameLayout frameLayout = gmaVar.T1;
        gla glaVar2 = gmaVar.w1;
        ye9 ye9Var = gmaVar.v1;
        int size = rlaVar.getLayoutParams().height > 0 ? rlaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        gmaVar.y1.G = rlaVar.getLayoutParams().height <= 0;
        gmaVar.A1.G = rlaVar.getLayoutParams().height <= 0;
        if (!gmaVar.V) {
            rlaVar.T = true;
            int i5 = gmaVar.s0;
            rlaVar.setPadding(i5, gmaVar.x2.b, i5, 0);
            rlaVar.T = false;
        }
        int paddingTop = size - rlaVar.getPaddingTop();
        int y = gp9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(gmaVar.D1.b(), gmaVar.B1.b() - 1) / 4.0f)), am.M(48.0f) + am.M(103.0f)) + gmaVar.r0;
        if (ye9Var.getVisibility() != 8) {
            int y2 = gp9.y(103.0f, Math.max(2, (int) Math.ceil((gmaVar.C1.b() - 1) / 4.0f)), am.M(48.0f) + am.M(103.0f)) + gmaVar.r0;
            if (y2 > y) {
                y = am.X1(ye9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = am.M((frameLayout != null ? 48 : 0) + 100) + gmaVar.x2.d;
        if (glaVar2.getPaddingTop() != i6 || glaVar2.getPaddingBottom() != M) {
            rlaVar.T = true;
            glaVar2.setPadding(0, i6, 0, M);
            ye9Var.setPadding(0, i6, 0, M);
            rlaVar.T = false;
        }
        if (gmaVar.d && rlaVar.getLayoutParams().height <= 0 && glaVar.getPaddingTop() != i6) {
            rlaVar.T = true;
            glaVar.setPadding(0, 0, 0, am.M((frameLayout == null ? 0 : 48) + 60) + gmaVar.x2.d);
            rlaVar.T = false;
        }
        boolean z = y >= size;
        rlaVar.V = z;
        rlaVar.W = z ? 0 : size - y;
        rlaVar.T = true;
        gmaVar.y0(false);
        rlaVar.T = false;
        rlaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = gmaVar.s0;
        FrameLayout frameLayout2 = gmaVar.p1;
        kla klaVar = gmaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = rlaVar.J();
        gmaVar.E2 = J;
        if (!klaVar.N && J <= am.M(20.0f) && !klaVar.e && !klaVar.O) {
            rlaVar.T = true;
            klaVar.k();
            rlaVar.T = false;
        }
        rlaVar.T = true;
        if (gmaVar.E2 <= am.M(20.0f)) {
            if (!am.E) {
                size3 -= gmaVar.d ? 0 : klaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = klaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!klaVar.o()) {
                klaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        rlaVar.T = false;
        int childCount = rlaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = rlaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!klaVar.n(childAt)) {
                    rlaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!am.E && !am.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (am.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(200.0f), rlaVar.getPaddingTop() + (i11 - gmaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rlaVar.getPaddingTop() + (i11 - gmaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            rlaVar = this;
        }
        gmaVar.O0();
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
