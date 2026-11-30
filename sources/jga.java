// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jga extends jpa {
    public boolean g0;
    public final RectF h0;
    public boolean i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public final lm p0;
    public final /* synthetic */ xga q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jga(xga xgaVar, Context context) {
        super(context, null);
        this.q0 = xgaVar;
        this.g0 = false;
        this.h0 = new RectF();
        this.I = new iga(this, this);
        gl.B(pqb.v0(pqb.h5, xgaVar.J0));
        this.p0 = new lm(this, 0L, 350L, t43.h);
    }

    @Override // jpa
    public final void J(Canvas canvas, ArrayList arrayList) {
        xga xgaVar = this.q0;
        yfa yfaVar = xgaVar.B1;
        l99 l99Var = xgaVar.z1;
        yfa yfaVar2 = xgaVar.A1;
        if (yfaVar2.getVisibility() == 0 && yfaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yfaVar2.getX(), yfaVar2.getY());
            yfaVar2.draw(canvas);
            canvas.restore();
        }
        if (l99Var.getVisibility() == 0 && l99Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(l99Var.getX(), l99Var.getY());
            l99Var.draw(canvas);
            canvas.restore();
        }
        if (yfaVar.getVisibility() != 0 || yfaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(yfaVar.getX(), yfaVar.getY());
        yfaVar.draw(canvas);
        canvas.restore();
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        xga xgaVar = this.q0;
        canvas.clipRect(0.0f, paddingTop + xgaVar.o2, getMeasuredWidth(), getMeasuredHeight() + xgaVar.o2 + gl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jl0 jl0Var = this.q0.P2;
        if (!(view instanceof x24) || jl0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jl0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(jl0Var.m());
        jl0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // jpa
    public final kqb getResourceProvider() {
        return this.q0.J0;
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gb gbVar = this.I;
        gbVar.b = this;
        gbVar.c();
    }

    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        xga xgaVar = this.q0;
        Drawable drawable = xgaVar.M1;
        FrameLayout frameLayout = xgaVar.w1;
        canvas.translate(0.0f, xgaVar.o2);
        int M = gl.M(6.0f) + (xgaVar.k2 - xgaVar.t0) + this.j0;
        int M2 = ((xgaVar.k2 - xgaVar.t0) - gl.M(13.0f)) + this.j0;
        xgaVar.S1 = M2;
        int M3 = gl.M(60.0f) + getMeasuredHeight();
        int i = xgaVar.t0;
        int i2 = M3 + i;
        if (xgaVar.W) {
            f = 0.0f;
        } else {
            int i3 = xgaVar.B2.b;
            M += i3;
            f = this.p0.d(this.i0 && M2 + i < i3);
            M2 = gl.V1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = xgaVar.t0 + M2 + xgaVar.o2;
        if (xgaVar.r1 != f2) {
            xgaVar.r1 = f2;
            xgaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > xgaVar.B2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + xgaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                w21 w21Var = w21.x;
                if (w21Var != null) {
                    a21 a21Var = w21Var.e;
                    if (a21Var != null) {
                        a21Var.setTop(true);
                    }
                    w21Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = gl.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = gl.M(4.0f) + M;
            RectF rectF = this.h0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            pqb.s0.setColor(pqb.v0(pqb.zj, xgaVar.J0));
            pqb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = gl.B(pqb.v0(pqb.h5, xgaVar.J0)) > 0.721f && 0.0f > ((float) xgaVar.B2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.k0 = this.j0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.i0;
        xga xgaVar = this.q0;
        if (z) {
            if (motionEvent.getAction() == 0 && xgaVar.k2 != 0 && motionEvent.getY() < xgaVar.k2 - gl.M(30.0f)) {
                xgaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.j0 - gl.M(30.0f)) {
            xgaVar.dismiss();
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int Q = Q();
        xga xgaVar = this.q0;
        cga cgaVar = xgaVar.n1;
        int max = (xgaVar.d || Q > gl.M(20.0f) || gl.E) ? 0 : Math.max(xgaVar.B2.d, cgaVar.getEmojiPadding());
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
                int i13 = i12 & ep7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.j0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = me4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (cgaVar != null && cgaVar.l(childAt)) {
                            if (gl.P1()) {
                                measuredHeight = getMeasuredHeight() + Q;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == xgaVar.s1) {
                            i10 += xgaVar.B2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.j0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (cgaVar != null) {
                        if (gl.P1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == xgaVar.s1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = xgaVar.u0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (cgaVar != null) {
                }
                if (childAt == xgaVar.s1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
        xgaVar.U0();
        xgaVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        jga jgaVar = this;
        xga xgaVar = jgaVar.q0;
        yfa yfaVar = xgaVar.B1;
        FrameLayout frameLayout = xgaVar.X1;
        yfa yfaVar2 = xgaVar.A1;
        l99 l99Var = xgaVar.z1;
        int size = jgaVar.getLayoutParams().height > 0 ? jgaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        xgaVar.C1.G = jgaVar.getLayoutParams().height <= 0;
        xgaVar.E1.G = jgaVar.getLayoutParams().height <= 0;
        if (!xgaVar.W) {
            jgaVar.g0 = true;
            int i5 = xgaVar.u0;
            jgaVar.setPadding(i5, xgaVar.B2.b, i5, 0);
            jgaVar.g0 = false;
        }
        int paddingTop = size - jgaVar.getPaddingTop();
        int y = ck9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(xgaVar.H1.b(), xgaVar.F1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + xgaVar.t0;
        if (l99Var.getVisibility() != 8) {
            int y2 = ck9.y(103.0f, Math.max(2, (int) Math.ceil((xgaVar.G1.b() - 1) / 4.0f)), gl.M(48.0f) + gl.M(103.0f)) + xgaVar.t0;
            if (y2 > y) {
                y = gl.V1(l99Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = gl.M((frameLayout != null ? 48 : 0) + 100) + xgaVar.B2.d;
        if (yfaVar2.getPaddingTop() != i6 || yfaVar2.getPaddingBottom() != M) {
            jgaVar.g0 = true;
            yfaVar2.setPadding(0, i6, 0, M);
            l99Var.setPadding(0, i6, 0, M);
            jgaVar.g0 = false;
        }
        if (xgaVar.d && jgaVar.getLayoutParams().height <= 0 && yfaVar.getPaddingTop() != i6) {
            jgaVar.g0 = true;
            yfaVar.setPadding(0, 0, 0, gl.M((frameLayout == null ? 0 : 48) + 60) + xgaVar.B2.d);
            jgaVar.g0 = false;
        }
        boolean z = y >= size;
        jgaVar.i0 = z;
        jgaVar.j0 = z ? 0 : size - y;
        jgaVar.g0 = true;
        xgaVar.E0(false);
        jgaVar.g0 = false;
        jgaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = xgaVar.u0;
        FrameLayout frameLayout2 = xgaVar.t1;
        cga cgaVar = xgaVar.n1;
        int i8 = size2 - (i7 << 1);
        int Q = jgaVar.Q();
        xgaVar.I2 = Q;
        if (!cgaVar.O && Q <= gl.M(20.0f) && !cgaVar.e && !cgaVar.P) {
            jgaVar.g0 = true;
            cgaVar.j();
            jgaVar.g0 = false;
        }
        jgaVar.g0 = true;
        if (xgaVar.I2 <= gl.M(20.0f)) {
            if (!gl.E) {
                size3 -= xgaVar.d ? 0 : cgaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = cgaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!cgaVar.m()) {
                cgaVar.j();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        jgaVar.g0 = false;
        int childCount = jgaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = jgaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!cgaVar.l(childAt)) {
                    jgaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!gl.E && !gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (gl.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), jgaVar.getPaddingTop() + (i11 - xgaVar.B2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jgaVar.getPaddingTop() + (i11 - xgaVar.B2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            jgaVar = this;
        }
        xgaVar.U0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.q0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g0) {
            return;
        }
        super.requestLayout();
    }
}
