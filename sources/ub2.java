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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ub2 extends FrameLayout implements rle {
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
    public h4g a;
    public final ub b;
    public final FrameLayout c;
    public final ie d;
    public boolean e;
    public gq3 f;
    public z11 h;
    public z11 n;
    public in0 r;
    public in0 s;
    private final Path w;
    public int x;
    public float y;

    public ub2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.N = new Rect();
        this.O = new RectF();
        this.S = ex7.d4;
        this.T = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, euh.e(-1, -2, 80));
        ie ieVar = new ie((byte) 14, context, (Object) this);
        this.d = ieVar;
        addView(ieVar, euh.e(-1, -2, 80));
        this.b = new ub((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + nm.M(9.0f) + this.M;
        if (this.x != round || z) {
            this.x = round;
            int M = nm.M(29.0f);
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
        b4g b4gVar = ((j4g) this.a).r;
        int i = b4gVar != null ? b4gVar.a.f(2).d : 0;
        float c = ((j4g) this.a).c();
        ie ieVar = this.d;
        int childCount = ieVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = ieVar.getChildAt(i2);
            if (childAt instanceof vv5) {
                vv5 vv5Var = (vv5) childAt;
                vv5Var.a(i);
                vv5Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((j4g) this.a).d();
        this.H = ((j4g) this.a).c();
        int i2 = 0;
        this.I = ((j4g) this.a).s != 1;
        ie ieVar = this.d;
        boolean z = ieVar.getVisibility() == 0;
        boolean z2 = this.I;
        if (z != z2) {
            ieVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ieVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((j4g) this.a).x;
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
            this.s.u(nm.M(29.0f), nm.M(29.0f), i2, i, true);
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
        vx1 vx1Var;
        vy1 vy1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.H), getMeasuredWidth(), zt6.e(58.0f, getMeasuredHeight() - ((int) this.H), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.J);
        int measuredWidth = getMeasuredWidth() - Math.round(this.K);
        int i3 = this.M;
        Rect rect = this.N;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -nm.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.R));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        gq3 gq3Var = this.f;
        if (gq3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.V.m;
            nq3 nq3Var = gq3Var.b;
            ule uleVar = nq3Var.n;
            RectF rectF = nq3Var.y;
            int[] iArr3 = nq3Var.H;
            RectF rectF2 = nq3Var.d0;
            f = 0.45f;
            rq3 rq3Var = nq3Var.x;
            f2 = 0.3f;
            e eVar = nq3Var.f;
            f3 = 1000.0f;
            er3 er3Var = nq3Var.w;
            f4 = 22.0f;
            if (er3Var != null && (er3Var.W || er3Var.c0.c > 0.0f || er3Var.B0 || er3Var.F0.c > 0.0f)) {
                er3Var.invalidate();
            }
            if (nq3Var.c0 != null) {
                boolean z = nq3Var.r == 4;
                fr3 fr3Var = nq3Var.a;
                boolean z2 = fr3Var != null && fr3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < nq3Var.a0;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = nq3Var.b;
                if (j <= 0 || uptimeMillis < j || nq3Var.b0 || z4) {
                    e = nq3Var.c0.e(nq3Var.b0 || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        nq3Var.b = 0L;
                        nq3Var.c0.f(true, 0.0f);
                        e = 0.0f;
                    } else {
                        nq3Var.c0.f(true, 1.0f);
                        e = 1.0f - nq3.M0.getInterpolation(min);
                    }
                }
                if (e <= 0.0f) {
                    nq3Var.d = false;
                    nq3Var.J(0.0f, 0.0f);
                    eVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = nq3Var.V == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    nq3Var.V = uptimeMillis2;
                    float f11 = z4 ? 0.55f : nq3Var.T;
                    float f12 = nq3Var.U;
                    float z5 = sh4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    nq3Var.U = z5;
                    if (nq3Var.b0 && !z4) {
                        float f13 = nq3Var.T;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - nq3Var.W > 1000) {
                            nq3Var.W = uptimeMillis2;
                            nq3Var.X = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - nq3Var.W) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : i63.g.getInterpolation(f14);
                    float f15 = nq3Var.X;
                    rq3Var.C = interpolation;
                    int[] iArr4 = rq3Var.B;
                    rq3Var.D = f15;
                    nq3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        wr3 wr3Var = nq3Var.I;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - nq3Var.Z) / 1000.0f;
                        Matrix matrix = wr3Var.l;
                        if (wr3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(nm.M(46.0f) * uptimeMillis3, nm.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            wr3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = nq3Var.a.g();
                            nq3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (nq3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float f16 = e * nq3Var.e.f(false, !nq3Var.b0 ? 1.0f : (z4 || z2 || nq3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        nq3Var.x.b(Math.min(nm.M(22.0f), rectF2.height() / 2.0f), f16, f6, nq3Var.U, canvas, rectF2);
                        nq3Var.J(f16, nq3Var.c);
                        vx1Var = eVar.a.U0;
                        if (vx1Var == null && vx1Var.getVisibility() == 0 && vx1Var.getAlpha() > 0.01f && nq3Var.n(rectF)) {
                            vx1Var.getLocationInWindow(iArr5);
                            int a = rq3Var.a((vx1Var.getWidth() / 2.0f) + iArr5[0], (vx1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (rq3.c(yle.u0(yle.X5, uleVar))) {
                                f10 = so2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = so2.f(0.5f, a, iArr2[4]);
                                c = sq3.c(11);
                            }
                            eVar.c(f16 * c, f10);
                        } else {
                            eVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = nq3Var.D0;
                        vy1Var = eVar.a.I0;
                        if (vy1Var != null) {
                            if (nq3Var.r == 1) {
                                boolean c2 = rq3.c(yle.u0(yle.X5, uleVar));
                                if (nq3Var.A0 == null || nq3Var.B0 != c2 || nq3Var.C0 != rq3.V) {
                                    nq3Var.B0 = c2;
                                    nq3Var.C0 = rq3.V;
                                    int i4 = yle.Ge;
                                    int u0 = yle.u0(i4, uleVar);
                                    if (c2) {
                                        u0 = rq3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = rq3.e(-7359233);
                                        i2 = rq3.e(-7411982);
                                        f8 = rq3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = so2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f17 = so2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = so2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f17;
                                    }
                                    if (c2) {
                                        nq3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{so2.f(f9, i5, f7), so2.f(f9, i5, i2), so2.f(f9, i5, f8), so2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = yle.u0(i4, uleVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = so2.p(so2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        nq3Var.A0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = nm.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                nq3Var.A0.setLocalMatrix(matrix2);
                                vy1Var.p1 = nq3Var.A0;
                                vy1Var.invalidate();
                            } else if (vy1Var.p1 != null) {
                                vy1Var.p1 = null;
                                vy1Var.invalidate();
                            }
                        }
                        nq3Var.e0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float f162 = e * nq3Var.e.f(false, !nq3Var.b0 ? 1.0f : (z4 || z2 || nq3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    nq3Var.x.b(Math.min(nm.M(22.0f), rectF2.height() / 2.0f), f162, f6, nq3Var.U, canvas, rectF2);
                    nq3Var.J(f162, nq3Var.c);
                    vx1Var = eVar.a.U0;
                    if (vx1Var == null) {
                    }
                    eVar.c(0.0f, 0);
                    Matrix matrix22 = nq3Var.D0;
                    vy1Var = eVar.a.I0;
                    if (vy1Var != null) {
                    }
                    nq3Var.e0.postInvalidateOnAnimation();
                }
            }
        }
        z11 z11Var = this.h;
        if (z11Var != null && this.e) {
            Rect rect3 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) z11Var.b;
            ub2 ub2Var = (ub2) z11Var.c;
            float f18 = ChatActivityEnterView.s9;
            RectF rectF3 = chatActivityEnterView.Q6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
            if (recordCircle != null && chatActivityEnterView.P6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.l0 > 0.003f && uptimeMillis4 - recordCircle.m0 <= 100) {
                    float f19 = recordCircle.n.t;
                    zof zofVar = chatActivityEnterView.P6;
                    float max = Math.max(0.0f, Math.min(1.0f, f19));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - zofVar.d) / f3));
                    zofVar.d = uptimeMillis4;
                    float f20 = zofVar.c;
                    zofVar.c = sh4.z(1.0f, (float) Math.exp((-min3) / (max > f20 ? 0.04f : 0.18f)), max - f20, f20);
                    rectF3.set(rect3);
                    chatActivityEnterView.P6.a(canvas, rectF3, Math.min(nm.M(f4), rectF3.height() / 2.0f), recordCircle.l0, uptimeMillis4, chatActivityEnterView.n5);
                    ub2Var.postInvalidateOnAnimation();
                }
            }
        }
        z11 z11Var2 = this.n;
        if (z11Var2 != null && this.e) {
            Rect rect4 = this.r.V.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) z11Var2.b;
            ub2 ub2Var2 = (ub2) z11Var2.c;
            float f21 = ChatActivityEnterView.s9;
            RectF rectF4 = chatActivityEnterView2.O6;
            fr3 fr3Var2 = chatActivityEnterView2.B6;
            if (fr3Var2 != null && fr3Var2.d && chatActivityEnterView2.N6 != null && rq3.c(chatActivityEnterView2.M0(yle.X5))) {
                float g2 = fr3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    rq3 rq3Var2 = chatActivityEnterView2.N6;
                    if (!rq3Var2.h) {
                        rq3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.N6.b(Math.min(nm.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    ub2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - nm.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.H);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - nm.M(9.0f);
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
        in0 in0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            in0 in0Var2 = this.r;
            this.U = (in0Var2 != null && in0Var2.c == 255 && in0Var2.getBounds().contains(x, y)) || ((in0Var = this.s) != null && in0Var.getBounds().contains(x, y));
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setAlpha((int) (i * this.T));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.T != f) {
            this.T = f;
            in0 in0Var = this.r;
            if (in0Var != null) {
                in0Var.setAlpha((int) (this.S * f));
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

    public void setInputIslandBubbleDrawable(in0 in0Var) {
        this.r = in0Var;
        in0Var.r(nm.M(7.0f));
        this.r.s(nm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(in0 in0Var) {
        this.s = in0Var;
        in0Var.X = true;
        in0Var.t(nm.M(29.0f), nm.M(29.0f), 0.0f, 0.0f);
        this.s.v(nm.M(32.0f));
        in0 in0Var2 = this.s;
        in0Var2.V.g = 0.4f;
        in0Var2.o();
    }

    public void setWindowInsetsProvider(h4g h4gVar) {
        this.a = h4gVar;
    }

    @Override // rle
    public final void updateColors() {
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.s;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        invalidate();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
