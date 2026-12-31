// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ma2 extends FrameLayout implements tue {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public ln0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public wbg a;
    public final wb b;
    public final FrameLayout c;
    public final ke d;
    public boolean e;
    public qo3 f;
    public o11 h;
    public o11 n;
    public cn0 r;
    public cn0 s;
    private final Path w;
    public int x;
    public float y;

    public ma2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = ws7.d4;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, g2i.e(-1, -2, 80));
        ke keVar = new ke((byte) 14, context, (Object) this);
        this.d = keVar;
        addView(keVar, g2i.e(-1, -2, 80));
        this.b = new wb((byte) 9, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + pm.M(9.0f) + this.M;
        if (this.x != round || z) {
            this.x = round;
            int M = pm.M(29.0f);
            float measuredHeight = getMeasuredHeight() - this.H;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight();
            RectF rectF = this.O;
            rectF.set(0.0f, measuredHeight, measuredWidth, measuredHeight2);
            this.w.rewind();
            float f = M;
            this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
            this.w.close();
            invalidate();
        }
    }

    public final void b() {
        int i;
        int measuredHeight;
        ln0 ln0Var = this.P;
        if (ln0Var == null || (i = ln0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            return;
        }
        this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        qbg qbgVar = ((ybg) this.a).r;
        int i = qbgVar != null ? qbgVar.a.f(2).d : 0;
        float c = ((ybg) this.a).c();
        ke keVar = this.d;
        int childCount = keVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = keVar.getChildAt(i2);
            if (childAt instanceof ls5) {
                ls5 ls5Var = (ls5) childAt;
                ls5Var.b(i);
                ls5Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((ybg) this.a).d();
        this.H = ((ybg) this.a).c();
        int i2 = 0;
        this.I = ((ybg) this.a).s != 1;
        ke keVar = this.d;
        boolean z = keVar.getVisibility() == 0;
        boolean z2 = this.I;
        if (z != z2) {
            keVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((ybg) this.a).x;
        if (i3 != i4) {
            layoutParams.height = i4;
            requestLayout();
        }
        a(false);
        c();
        if (this.s != null) {
            if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                i = 0;
            } else {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                i = roundedCorner == null ? 0 : roundedCorner.getRadius();
                if (roundedCorner2 != null) {
                    i2 = roundedCorner2.getRadius();
                }
            }
            this.s.u(pm.M(29.0f), pm.M(29.0f), i2, i, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        Canvas canvas2;
        float e;
        int[] iArr;
        float f5;
        int[] iArr2;
        float f6;
        tw1 tw1Var;
        ux1 ux1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.H), getMeasuredWidth(), zo6.f(58.0f, getMeasuredHeight() - ((int) this.H), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.J);
        int measuredWidth = getMeasuredWidth() - Math.round(this.K);
        int i3 = this.M;
        Rect rect = this.N;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -pm.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.R));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        qo3 qo3Var = this.f;
        if (qo3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.V.m;
            xo3 xo3Var = qo3Var.b;
            wue wueVar = xo3Var.n;
            RectF rectF = xo3Var.y;
            int[] iArr3 = xo3Var.H;
            RectF rectF2 = xo3Var.d0;
            f = 0.45f;
            bp3 bp3Var = xo3Var.x;
            f2 = 0.3f;
            e eVar = xo3Var.f;
            f3 = 1000.0f;
            op3 op3Var = xo3Var.w;
            f4 = 22.0f;
            if (op3Var != null && (op3Var.W || op3Var.c0.c > 0.0f || op3Var.B0 || op3Var.F0.c > 0.0f)) {
                op3Var.invalidate();
            }
            if (xo3Var.c0 != null) {
                boolean z = xo3Var.r == 4;
                pp3 pp3Var = xo3Var.a;
                boolean z2 = pp3Var != null && pp3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < xo3Var.a0;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = xo3Var.b;
                if (j <= 0 || uptimeMillis < j || xo3Var.b0 || z4) {
                    e = xo3Var.c0.e(xo3Var.b0 || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        xo3Var.b = 0L;
                        xo3Var.c0.f(true, 0.0f);
                        e = 0.0f;
                    } else {
                        xo3Var.c0.f(true, 1.0f);
                        e = 1.0f - xo3.M0.getInterpolation(min);
                    }
                }
                if (e <= 0.0f) {
                    xo3Var.d = false;
                    xo3Var.J(0.0f, 0.0f);
                    eVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = xo3Var.V == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    xo3Var.V = uptimeMillis2;
                    float f11 = z4 ? 0.55f : xo3Var.T;
                    float f12 = xo3Var.U;
                    float A = of4.A(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    xo3Var.U = A;
                    if (xo3Var.b0 && !z4) {
                        float f13 = xo3Var.T;
                        if (f13 > 0.3f && f13 > (A * 1.5f) + 0.08f && uptimeMillis2 - xo3Var.W > 1000) {
                            xo3Var.W = uptimeMillis2;
                            xo3Var.X = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - xo3Var.W) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : t43.g.getInterpolation(f14);
                    float f15 = xo3Var.X;
                    bp3Var.C = interpolation;
                    int[] iArr4 = bp3Var.B;
                    bp3Var.D = f15;
                    xo3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        gq3 gq3Var = xo3Var.I;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - xo3Var.Z) / 1000.0f;
                        Matrix matrix = gq3Var.l;
                        if (gq3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(pm.M(46.0f) * uptimeMillis3, pm.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            gq3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = xo3Var.a.g();
                            xo3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (xo3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float f16 = e * xo3Var.e.f(false, !xo3Var.b0 ? 1.0f : (z4 || z2 || xo3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        xo3Var.x.b(Math.min(pm.M(22.0f), rectF2.height() / 2.0f), f16, f6, xo3Var.U, canvas, rectF2);
                        xo3Var.J(f16, xo3Var.c);
                        tw1Var = eVar.a.U0;
                        if (tw1Var == null && tw1Var.getVisibility() == 0 && tw1Var.getAlpha() > 0.01f && xo3Var.p(rectF)) {
                            tw1Var.getLocationInWindow(iArr5);
                            int a = bp3Var.a((tw1Var.getWidth() / 2.0f) + iArr5[0], (tw1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (bp3.c(ave.u0(ave.X5, wueVar))) {
                                f10 = en2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = en2.f(0.5f, a, iArr2[4]);
                                c = cp3.c(11);
                            }
                            eVar.c(f16 * c, f10);
                        } else {
                            eVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = xo3Var.D0;
                        ux1Var = eVar.a.I0;
                        if (ux1Var != null) {
                            if (xo3Var.r == 1) {
                                boolean c2 = bp3.c(ave.u0(ave.X5, wueVar));
                                if (xo3Var.A0 == null || xo3Var.B0 != c2 || xo3Var.C0 != bp3.V) {
                                    xo3Var.B0 = c2;
                                    xo3Var.C0 = bp3.V;
                                    int i4 = ave.Ge;
                                    int u0 = ave.u0(i4, wueVar);
                                    if (c2) {
                                        u0 = bp3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = bp3.e(-7359233);
                                        i2 = bp3.e(-7411982);
                                        f8 = bp3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = en2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f17 = en2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = en2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f17;
                                    }
                                    if (c2) {
                                        xo3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{en2.f(f9, i5, f7), en2.f(f9, i5, i2), en2.f(f9, i5, f8), en2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = ave.u0(i4, wueVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = en2.p(en2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        xo3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = pm.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                xo3Var.A0.setLocalMatrix(matrix2);
                                ux1Var.p1 = xo3Var.A0;
                                ux1Var.invalidate();
                            } else if (ux1Var.p1 != null) {
                                ux1Var.p1 = null;
                                ux1Var.invalidate();
                            }
                        }
                        xo3Var.e0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float f162 = e * xo3Var.e.f(false, !xo3Var.b0 ? 1.0f : (z4 || z2 || xo3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    xo3Var.x.b(Math.min(pm.M(22.0f), rectF2.height() / 2.0f), f162, f6, xo3Var.U, canvas, rectF2);
                    xo3Var.J(f162, xo3Var.c);
                    tw1Var = eVar.a.U0;
                    if (tw1Var == null) {
                    }
                    eVar.c(0.0f, 0);
                    Matrix matrix22 = xo3Var.D0;
                    ux1Var = eVar.a.I0;
                    if (ux1Var != null) {
                    }
                    xo3Var.e0.postInvalidateOnAnimation();
                }
            }
        }
        o11 o11Var = this.h;
        if (o11Var != null && this.e) {
            Rect rect3 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) o11Var.b;
            ma2 ma2Var = (ma2) o11Var.c;
            float f18 = ChatActivityEnterView.s9;
            RectF rectF3 = chatActivityEnterView.Q6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
            if (recordCircle != null && chatActivityEnterView.P6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.l0 > 0.003f && uptimeMillis4 - recordCircle.m0 <= 100) {
                    float f19 = recordCircle.n.t;
                    cxf cxfVar = chatActivityEnterView.P6;
                    float max = Math.max(0.0f, Math.min(1.0f, f19));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - cxfVar.d) / f3));
                    cxfVar.d = uptimeMillis4;
                    float f20 = cxfVar.c;
                    cxfVar.c = of4.A(1.0f, (float) Math.exp((-min3) / (max > f20 ? 0.04f : 0.18f)), max - f20, f20);
                    rectF3.set(rect3);
                    chatActivityEnterView.P6.a(canvas, rectF3, Math.min(pm.M(f4), rectF3.height() / 2.0f), recordCircle.l0, uptimeMillis4, chatActivityEnterView.n5);
                    ma2Var.postInvalidateOnAnimation();
                }
            }
        }
        o11 o11Var2 = this.n;
        if (o11Var2 != null && this.e) {
            Rect rect4 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) o11Var2.b;
            ma2 ma2Var2 = (ma2) o11Var2.c;
            float f21 = ChatActivityEnterView.s9;
            RectF rectF4 = chatActivityEnterView2.O6;
            pp3 pp3Var2 = chatActivityEnterView2.B6;
            if (pp3Var2 != null && pp3Var2.d && chatActivityEnterView2.N6 != null && bp3.c(chatActivityEnterView2.M0(ave.X5))) {
                float g2 = pp3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    bp3 bp3Var2 = chatActivityEnterView2.N6;
                    if (!bp3Var2.h) {
                        bp3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.N6.b(Math.min(pm.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    ma2Var2.postInvalidateOnAnimation();
                    if (this.I) {
                        this.s.draw(canvas2);
                    }
                    super.dispatchDraw(canvas);
                }
            }
        }
        canvas2 = canvas;
        if (this.I) {
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.d;
        if (z) {
            canvas.save();
            canvas.clipPath(this.s.m());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (z) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e() {
        this.c.setTranslationY((-this.y) - pm.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - pm.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.L;
    }

    public float getInputBubbleTop() {
        return getInputBubbleBottom() - getInputBubbleHeight();
    }

    public FrameLayout getInputIslandBubbleContainer() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e();
        c();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a(true);
        b();
        e();
        c();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cn0 cn0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            cn0 cn0Var2 = this.r;
            this.U = (cn0Var2 != null && cn0Var2.c == 255 && cn0Var2.getBounds().contains(x, y)) || ((cn0Var = this.s) != null && cn0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.U = false;
        }
        return this.U;
    }

    public void setBackgroundWithFadeDrawable(ln0 ln0Var) {
        this.P = ln0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            cn0 cn0Var = this.r;
            if (cn0Var != null) {
                cn0Var.setAlpha((int) (this.S * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.L = f;
        this.M = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.R = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(cn0 cn0Var) {
        this.r = cn0Var;
        cn0Var.r(pm.M(7.0f));
        this.r.s(pm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(cn0 cn0Var) {
        this.s = cn0Var;
        cn0Var.X = true;
        cn0Var.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        this.s.v(pm.M(32.0f));
        cn0 cn0Var2 = this.s;
        cn0Var2.V.g = 0.4f;
        cn0Var2.o();
    }

    public void setWindowInsetsProvider(wbg wbgVar) {
        this.a = wbgVar;
    }

    @Override // tue
    public final void updateColors() {
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.s;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        invalidate();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
