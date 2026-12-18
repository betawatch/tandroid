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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dd2 extends FrameLayout implements c6c {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public float L;
    public int M;
    public final Rect N;
    public final RectF O;
    public rn0 P;
    public float Q;
    public float R;
    public int S;
    public float T;
    public boolean U;
    public iod a;
    public final wb b;
    public final FrameLayout c;
    public final ld d;
    public boolean e;
    public gs3 f;
    public g21 h;
    public g21 n;
    public hn0 r;
    public hn0 s;
    private final Path w;
    public int x;
    public float y;

    public dd2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = v18.d4;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, zdf.e(-1, -2, 80));
        ld ldVar = new ld((byte) 13, context, (Object) this);
        this.d = ldVar;
        addView(ldVar, zdf.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + cm.M(9.0f) + this.M;
        if (this.x != round || z) {
            this.x = round;
            int M = cm.M(29.0f);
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
        rn0 rn0Var = this.P;
        if (rn0Var == null || (i = rn0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.Q))) {
            return;
        }
        this.P.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        cod codVar = ((kod) this.a).r;
        int i = codVar != null ? codVar.a.f(2).d : 0;
        float c = ((kod) this.a).c();
        ld ldVar = this.d;
        int childCount = ldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = ldVar.getChildAt(i2);
            if (childAt instanceof k06) {
                k06 k06Var = (k06) childAt;
                k06Var.a(i);
                k06Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((kod) this.a).d();
        this.H = ((kod) this.a).c();
        int i2 = 0;
        this.I = ((kod) this.a).s != 1;
        ld ldVar = this.d;
        boolean z = ldVar.getVisibility() == 0;
        boolean z2 = this.I;
        if (z != z2) {
            ldVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((kod) this.a).x;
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
            this.s.u(cm.M(29.0f), cm.M(29.0f), i2, i, true);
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
        float d;
        int[] iArr;
        float f5;
        int[] iArr2;
        float f6;
        xy1 xy1Var;
        yz1 yz1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.H), getMeasuredWidth(), ny6.c(58.0f, getMeasuredHeight() - ((int) this.H), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.J);
        int measuredWidth = getMeasuredWidth() - Math.round(this.K);
        int i3 = this.M;
        Rect rect = this.N;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -cm.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.R));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        gs3 gs3Var = this.f;
        if (gs3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.W.m;
            ns3 ns3Var = gs3Var.b;
            f6c f6cVar = ns3Var.n;
            RectF rectF = ns3Var.y;
            int[] iArr3 = ns3Var.H;
            RectF rectF2 = ns3Var.d0;
            f = 0.45f;
            rs3 rs3Var = ns3Var.x;
            f2 = 0.3f;
            e eVar = ns3Var.f;
            f3 = 1000.0f;
            dt3 dt3Var = ns3Var.w;
            f4 = 22.0f;
            if (dt3Var != null && (dt3Var.W || dt3Var.c0.c > 0.0f || dt3Var.B0 || dt3Var.F0.c > 0.0f)) {
                dt3Var.invalidate();
            }
            if (ns3Var.c0 != null) {
                boolean z = ns3Var.r == 4;
                et3 et3Var = ns3Var.a;
                boolean z2 = et3Var != null && et3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < ns3Var.a0;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = ns3Var.b;
                if (j <= 0 || uptimeMillis < j || ns3Var.b0 || z4) {
                    d = ns3Var.c0.d(ns3Var.b0 || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        ns3Var.b = 0L;
                        ns3Var.c0.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        ns3Var.c0.e(true, 1.0f);
                        d = 1.0f - ns3.M0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    ns3Var.d = false;
                    ns3Var.I(0.0f, 0.0f);
                    eVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = ns3Var.V == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    ns3Var.V = uptimeMillis2;
                    float f11 = z4 ? 0.55f : ns3Var.T;
                    float f12 = ns3Var.U;
                    float z5 = nk4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    ns3Var.U = z5;
                    if (ns3Var.b0 && !z4) {
                        float f13 = ns3Var.T;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - ns3Var.W > 1000) {
                            ns3Var.W = uptimeMillis2;
                            ns3Var.X = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - ns3Var.W) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : i83.g.getInterpolation(f14);
                    float f15 = ns3Var.X;
                    rs3Var.C = interpolation;
                    int[] iArr4 = rs3Var.B;
                    rs3Var.D = f15;
                    ns3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        vt3 vt3Var = ns3Var.I;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - ns3Var.Z) / 1000.0f;
                        Matrix matrix = vt3Var.l;
                        if (vt3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(cm.M(46.0f) * uptimeMillis3, cm.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            vt3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = ns3Var.a.g();
                            ns3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (ns3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * ns3Var.e.e(false, !ns3Var.b0 ? 1.0f : (z4 || z2 || ns3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        ns3Var.x.b(Math.min(cm.M(22.0f), rectF2.height() / 2.0f), e, f6, ns3Var.U, canvas, rectF2);
                        ns3Var.I(e, ns3Var.c);
                        xy1Var = eVar.a.U0;
                        if (xy1Var == null && xy1Var.getVisibility() == 0 && xy1Var.getAlpha() > 0.01f && ns3Var.p(rectF)) {
                            xy1Var.getLocationInWindow(iArr5);
                            int a = rs3Var.a((xy1Var.getWidth() / 2.0f) + iArr5[0], (xy1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (rs3.c(j6c.u0(j6c.X5, f6cVar))) {
                                f10 = lq2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = lq2.f(0.5f, a, iArr2[4]);
                                c = ss3.c(11);
                            }
                            eVar.c(e * c, f10);
                        } else {
                            eVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = ns3Var.D0;
                        yz1Var = eVar.a.I0;
                        if (yz1Var != null) {
                            if (ns3Var.r == 1) {
                                boolean c2 = rs3.c(j6c.u0(j6c.X5, f6cVar));
                                if (ns3Var.A0 == null || ns3Var.B0 != c2 || ns3Var.C0 != rs3.V) {
                                    ns3Var.B0 = c2;
                                    ns3Var.C0 = rs3.V;
                                    int i4 = j6c.Ge;
                                    int u0 = j6c.u0(i4, f6cVar);
                                    if (c2) {
                                        u0 = rs3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = rs3.e(-7359233);
                                        i2 = rs3.e(-7411982);
                                        f8 = rs3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = lq2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = lq2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = lq2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        ns3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{lq2.f(f9, i5, f7), lq2.f(f9, i5, i2), lq2.f(f9, i5, f8), lq2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = j6c.u0(i4, f6cVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = lq2.o(lq2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        ns3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = cm.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                ns3Var.A0.setLocalMatrix(matrix2);
                                yz1Var.p1 = ns3Var.A0;
                                yz1Var.invalidate();
                            } else if (yz1Var.p1 != null) {
                                yz1Var.p1 = null;
                                yz1Var.invalidate();
                            }
                        }
                        ns3Var.e0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * ns3Var.e.e(false, !ns3Var.b0 ? 1.0f : (z4 || z2 || ns3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    ns3Var.x.b(Math.min(cm.M(22.0f), rectF2.height() / 2.0f), e2, f6, ns3Var.U, canvas, rectF2);
                    ns3Var.I(e2, ns3Var.c);
                    xy1Var = eVar.a.U0;
                    if (xy1Var == null) {
                    }
                    eVar.c(0.0f, 0);
                    Matrix matrix22 = ns3Var.D0;
                    yz1Var = eVar.a.I0;
                    if (yz1Var != null) {
                    }
                    ns3Var.e0.postInvalidateOnAnimation();
                }
            }
        }
        g21 g21Var = this.h;
        if (g21Var != null && this.e) {
            Rect rect3 = this.r.W.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) g21Var.b;
            dd2 dd2Var = (dd2) g21Var.c;
            float f17 = ChatActivityEnterView.j9;
            RectF rectF3 = chatActivityEnterView.Q6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
            if (recordCircle != null && chatActivityEnterView.P6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.l0 > 0.003f && uptimeMillis4 - recordCircle.m0 <= 100) {
                    float f18 = recordCircle.n.t;
                    z8d z8dVar = chatActivityEnterView.P6;
                    float max = Math.max(0.0f, Math.min(1.0f, f18));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - z8dVar.d) / f3));
                    z8dVar.d = uptimeMillis4;
                    float f19 = z8dVar.c;
                    z8dVar.c = nk4.z(1.0f, (float) Math.exp((-min3) / (max > f19 ? 0.04f : 0.18f)), max - f19, f19);
                    rectF3.set(rect3);
                    chatActivityEnterView.P6.a(canvas, rectF3, Math.min(cm.M(f4), rectF3.height() / 2.0f), recordCircle.l0, uptimeMillis4, chatActivityEnterView.n5);
                    dd2Var.postInvalidateOnAnimation();
                }
            }
        }
        g21 g21Var2 = this.n;
        if (g21Var2 != null && this.e) {
            Rect rect4 = this.r.W.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) g21Var2.b;
            dd2 dd2Var2 = (dd2) g21Var2.c;
            float f20 = ChatActivityEnterView.j9;
            RectF rectF4 = chatActivityEnterView2.O6;
            et3 et3Var2 = chatActivityEnterView2.B6;
            if (et3Var2 != null && et3Var2.d && chatActivityEnterView2.N6 != null && rs3.c(chatActivityEnterView2.L0(j6c.X5))) {
                float g2 = et3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    rs3 rs3Var2 = chatActivityEnterView2.N6;
                    if (!rs3Var2.h) {
                        rs3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.N6.b(Math.min(cm.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    dd2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - cm.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - cm.M(9.0f);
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
        hn0 hn0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            hn0 hn0Var2 = this.r;
            this.U = (hn0Var2 != null && hn0Var2.c == 255 && hn0Var2.getBounds().contains(x, y)) || ((hn0Var = this.s) != null && hn0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.U = false;
        }
        return this.U;
    }

    public void setBackgroundWithFadeDrawable(rn0 rn0Var) {
        this.P = rn0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.Q != f) {
            this.Q = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.S = i;
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            hn0 hn0Var = this.r;
            if (hn0Var != null) {
                hn0Var.setAlpha((int) (this.S * f));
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

    public void setInputIslandBubbleDrawable(hn0 hn0Var) {
        this.r = hn0Var;
        hn0Var.r(cm.M(7.0f));
        this.r.s(cm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(hn0 hn0Var) {
        this.s = hn0Var;
        hn0Var.Y = true;
        hn0Var.t(cm.M(29.0f), cm.M(29.0f), 0.0f, 0.0f);
        this.s.v(cm.M(32.0f));
        hn0 hn0Var2 = this.s;
        hn0Var2.W.g = 0.4f;
        hn0Var2.o();
    }

    public void setWindowInsetsProvider(iod iodVar) {
        this.a = iodVar;
    }

    @Override // c6c
    public final void updateColors() {
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        hn0 hn0Var2 = this.s;
        if (hn0Var2 != null) {
            hn0Var2.updateColors();
        }
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
