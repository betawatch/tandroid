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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class de2 extends FrameLayout implements w6c {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public qo0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public opd a;
    public final wb b;
    public final FrameLayout c;
    public final me d;
    public boolean e;
    public lt3 f;
    public e31 h;
    public e31 n;
    public ho0 r;
    public ho0 s;
    private final Path w;
    public int x;
    public float y;

    public de2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = v28.d4;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, eff.e(-1, -2, 80));
        me meVar = new me((byte) 13, context, (Object) this);
        this.d = meVar;
        addView(meVar, eff.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + cn.M(9.0f) + this.M;
        if (this.x != round || z) {
            this.x = round;
            int M = cn.M(29.0f);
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
        qo0 qo0Var = this.P;
        if (qo0Var == null || (i = qo0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            return;
        }
        this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        ipd ipdVar = ((qpd) this.a).r;
        int i = ipdVar != null ? ipdVar.a.f(2).d : 0;
        float c = ((qpd) this.a).c();
        me meVar = this.d;
        int childCount = meVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = meVar.getChildAt(i2);
            if (childAt instanceof n16) {
                n16 n16Var = (n16) childAt;
                n16Var.a(i);
                n16Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((qpd) this.a).d();
        this.H = ((qpd) this.a).c();
        int i2 = 0;
        this.I = ((qpd) this.a).s != 1;
        me meVar = this.d;
        boolean z = meVar.getVisibility() == 0;
        boolean z2 = this.I;
        if (z != z2) {
            meVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((qpd) this.a).x;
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
            this.s.u(cn.M(29.0f), cn.M(29.0f), i2, i, true);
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
        tz1 tz1Var;
        u02 u02Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.H), getMeasuredWidth(), jz6.d(58.0f, getMeasuredHeight() - ((int) this.H), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.J);
        int measuredWidth = getMeasuredWidth() - Math.round(this.K);
        int i3 = this.M;
        Rect rect = this.N;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -cn.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.R));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        lt3 lt3Var = this.f;
        if (lt3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.V.m;
            st3 st3Var = lt3Var.b;
            z6c z6cVar = st3Var.n;
            RectF rectF = st3Var.y;
            int[] iArr3 = st3Var.H;
            RectF rectF2 = st3Var.d0;
            f = 0.45f;
            wt3 wt3Var = st3Var.x;
            f2 = 0.3f;
            e eVar = st3Var.f;
            f3 = 1000.0f;
            iu3 iu3Var = st3Var.w;
            f4 = 22.0f;
            if (iu3Var != null && (iu3Var.W || iu3Var.c0.c > 0.0f || iu3Var.B0 || iu3Var.F0.c > 0.0f)) {
                iu3Var.invalidate();
            }
            if (st3Var.c0 != null) {
                boolean z = st3Var.r == 4;
                ju3 ju3Var = st3Var.a;
                boolean z2 = ju3Var != null && ju3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < st3Var.a0;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = st3Var.b;
                if (j <= 0 || uptimeMillis < j || st3Var.b0 || z4) {
                    e = st3Var.c0.e(st3Var.b0 || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        st3Var.b = 0L;
                        st3Var.c0.f(true, 0.0f);
                        e = 0.0f;
                    } else {
                        st3Var.c0.f(true, 1.0f);
                        e = 1.0f - st3.M0.getInterpolation(min);
                    }
                }
                if (e <= 0.0f) {
                    st3Var.d = false;
                    st3Var.I(0.0f, 0.0f);
                    eVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = st3Var.V == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    st3Var.V = uptimeMillis2;
                    float f11 = z4 ? 0.55f : st3Var.T;
                    float f12 = st3Var.U;
                    float z5 = pl4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    st3Var.U = z5;
                    if (st3Var.b0 && !z4) {
                        float f13 = st3Var.T;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - st3Var.W > 1000) {
                            st3Var.W = uptimeMillis2;
                            st3Var.X = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - st3Var.W) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : k93.g.getInterpolation(f14);
                    float f15 = st3Var.X;
                    wt3Var.C = interpolation;
                    int[] iArr4 = wt3Var.B;
                    wt3Var.D = f15;
                    st3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        av3 av3Var = st3Var.I;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - st3Var.Z) / 1000.0f;
                        Matrix matrix = av3Var.l;
                        if (av3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(cn.M(46.0f) * uptimeMillis3, cn.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            av3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = st3Var.a.g();
                            st3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (st3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float f16 = e * st3Var.e.f(false, !st3Var.b0 ? 1.0f : (z4 || z2 || st3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        st3Var.x.b(Math.min(cn.M(22.0f), rectF2.height() / 2.0f), f16, f6, st3Var.U, canvas, rectF2);
                        st3Var.I(f16, st3Var.c);
                        tz1Var = eVar.a.U0;
                        if (tz1Var == null && tz1Var.getVisibility() == 0 && tz1Var.getAlpha() > 0.01f && st3Var.p(rectF)) {
                            tz1Var.getLocationInWindow(iArr5);
                            int a = wt3Var.a((tz1Var.getWidth() / 2.0f) + iArr5[0], (tz1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (wt3.c(d7c.u0(d7c.X5, z6cVar))) {
                                f10 = mr2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = mr2.f(0.5f, a, iArr2[4]);
                                c = xt3.c(11);
                            }
                            eVar.c(f16 * c, f10);
                        } else {
                            eVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = st3Var.D0;
                        u02Var = eVar.a.I0;
                        if (u02Var != null) {
                            if (st3Var.r == 1) {
                                boolean c2 = wt3.c(d7c.u0(d7c.X5, z6cVar));
                                if (st3Var.A0 == null || st3Var.B0 != c2 || st3Var.C0 != wt3.V) {
                                    st3Var.B0 = c2;
                                    st3Var.C0 = wt3.V;
                                    int i4 = d7c.Ge;
                                    int u0 = d7c.u0(i4, z6cVar);
                                    if (c2) {
                                        u0 = wt3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = wt3.e(-7359233);
                                        i2 = wt3.e(-7411982);
                                        f8 = wt3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = mr2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f17 = mr2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = mr2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f17;
                                    }
                                    if (c2) {
                                        st3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{mr2.f(f9, i5, f7), mr2.f(f9, i5, i2), mr2.f(f9, i5, f8), mr2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = d7c.u0(i4, z6cVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = mr2.p(mr2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        st3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = cn.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                st3Var.A0.setLocalMatrix(matrix2);
                                u02Var.p1 = st3Var.A0;
                                u02Var.invalidate();
                            } else if (u02Var.p1 != null) {
                                u02Var.p1 = null;
                                u02Var.invalidate();
                            }
                        }
                        st3Var.e0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float f162 = e * st3Var.e.f(false, !st3Var.b0 ? 1.0f : (z4 || z2 || st3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    st3Var.x.b(Math.min(cn.M(22.0f), rectF2.height() / 2.0f), f162, f6, st3Var.U, canvas, rectF2);
                    st3Var.I(f162, st3Var.c);
                    tz1Var = eVar.a.U0;
                    if (tz1Var == null) {
                    }
                    eVar.c(0.0f, 0);
                    Matrix matrix22 = st3Var.D0;
                    u02Var = eVar.a.I0;
                    if (u02Var != null) {
                    }
                    st3Var.e0.postInvalidateOnAnimation();
                }
            }
        }
        e31 e31Var = this.h;
        if (e31Var != null && this.e) {
            Rect rect3 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) e31Var.b;
            de2 de2Var = (de2) e31Var.c;
            float f18 = ChatActivityEnterView.s9;
            RectF rectF3 = chatActivityEnterView.Q6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
            if (recordCircle != null && chatActivityEnterView.P6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.l0 > 0.003f && uptimeMillis4 - recordCircle.m0 <= 100) {
                    float f19 = recordCircle.n.t;
                    bad badVar = chatActivityEnterView.P6;
                    float max = Math.max(0.0f, Math.min(1.0f, f19));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - badVar.d) / f3));
                    badVar.d = uptimeMillis4;
                    float f20 = badVar.c;
                    badVar.c = pl4.z(1.0f, (float) Math.exp((-min3) / (max > f20 ? 0.04f : 0.18f)), max - f20, f20);
                    rectF3.set(rect3);
                    chatActivityEnterView.P6.a(canvas, rectF3, Math.min(cn.M(f4), rectF3.height() / 2.0f), recordCircle.l0, uptimeMillis4, chatActivityEnterView.n5);
                    de2Var.postInvalidateOnAnimation();
                }
            }
        }
        e31 e31Var2 = this.n;
        if (e31Var2 != null && this.e) {
            Rect rect4 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) e31Var2.b;
            de2 de2Var2 = (de2) e31Var2.c;
            float f21 = ChatActivityEnterView.s9;
            RectF rectF4 = chatActivityEnterView2.O6;
            ju3 ju3Var2 = chatActivityEnterView2.B6;
            if (ju3Var2 != null && ju3Var2.d && chatActivityEnterView2.N6 != null && wt3.c(chatActivityEnterView2.M0(d7c.X5))) {
                float g2 = ju3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    wt3 wt3Var2 = chatActivityEnterView2.N6;
                    if (!wt3Var2.h) {
                        wt3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.N6.b(Math.min(cn.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    de2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - cn.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - cn.M(9.0f);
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
        ho0 ho0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            ho0 ho0Var2 = this.r;
            this.U = (ho0Var2 != null && ho0Var2.c == 255 && ho0Var2.getBounds().contains(x, y)) || ((ho0Var = this.s) != null && ho0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.U = false;
        }
        return this.U;
    }

    public void setBackgroundWithFadeDrawable(qo0 qo0Var) {
        this.P = qo0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            ho0 ho0Var = this.r;
            if (ho0Var != null) {
                ho0Var.setAlpha((int) (this.S * f));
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

    public void setInputIslandBubbleDrawable(ho0 ho0Var) {
        this.r = ho0Var;
        ho0Var.r(cn.M(7.0f));
        this.r.s(cn.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(ho0 ho0Var) {
        this.s = ho0Var;
        ho0Var.X = true;
        ho0Var.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        this.s.v(cn.M(32.0f));
        ho0 ho0Var2 = this.s;
        ho0Var2.V.g = 0.4f;
        ho0Var2.o();
    }

    public void setWindowInsetsProvider(opd opdVar) {
        this.a = opdVar;
    }

    @Override // w6c
    public final void updateColors() {
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        ho0 ho0Var2 = this.s;
        if (ho0Var2 != null) {
            ho0Var2.updateColors();
        }
        invalidate();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
