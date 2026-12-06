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
import org.telegram.ui.Components.d;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tb2 extends FrameLayout implements kvb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public um0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public gbd a;
    public final vb b;
    public final FrameLayout c;
    public final ld d;
    public boolean e;
    public bp3 f;
    public l11 h;
    public l11 n;
    public lm0 r;
    public lm0 s;
    private final Path w;
    public int x;
    public float y;

    public tb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = yt7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, n0f.e(-1, -2, 80));
        ld ldVar = new ld((byte) 13, context, (Object) this);
        this.d = ldVar;
        addView(ldVar, n0f.e(-1, -2, 80));
        this.b = new vb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + ul.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = ul.M(29.0f);
            float measuredHeight = getMeasuredHeight() - this.E;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight();
            RectF rectF = this.L;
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
        um0 um0Var = this.M;
        if (um0Var == null || (i = um0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        zad zadVar = ((ibd) this.a).r;
        int i = zadVar != null ? zadVar.a.f(2).d : 0;
        float c = ((ibd) this.a).c();
        ld ldVar = this.d;
        int childCount = ldVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = ldVar.getChildAt(i2);
            if (childAt instanceof ot5) {
                ot5 ot5Var = (ot5) childAt;
                ot5Var.b(i);
                ot5Var.c(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((ibd) this.a).d();
        this.E = ((ibd) this.a).c();
        int i2 = 0;
        this.F = ((ibd) this.a).s != 1;
        ld ldVar = this.d;
        boolean z = ldVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            ldVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ldVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((ibd) this.a).x;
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
            this.s.u(ul.M(29.0f), ul.M(29.0f), i2, i, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0597  */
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
        ay1 ay1Var;
        az1 az1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), ez6.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -ul.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        bp3 bp3Var = this.f;
        if (bp3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.T.m;
            ip3 ip3Var = bp3Var.b;
            nvb nvbVar = ip3Var.n;
            RectF rectF = ip3Var.y;
            int[] iArr3 = ip3Var.E;
            RectF rectF2 = ip3Var.a0;
            f = 0.45f;
            mp3 mp3Var = ip3Var.x;
            f2 = 0.3f;
            d dVar = ip3Var.f;
            f3 = 1000.0f;
            xp3 xp3Var = ip3Var.w;
            f4 = 22.0f;
            if (xp3Var != null && (xp3Var.T || xp3Var.W.c > 0.0f || xp3Var.y0 || xp3Var.C0.c > 0.0f)) {
                xp3Var.invalidate();
            }
            if (ip3Var.Z != null) {
                boolean z = ip3Var.r == 4;
                yp3 yp3Var = ip3Var.a;
                boolean z2 = yp3Var != null && yp3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < ip3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = ip3Var.b;
                if (j <= 0 || uptimeMillis < j || ip3Var.Y || z4) {
                    d = ip3Var.Z.d(ip3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        ip3Var.b = 0L;
                        ip3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        ip3Var.Z.e(true, 1.0f);
                        d = 1.0f - ip3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    ip3Var.d = false;
                    ip3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = ip3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    ip3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : ip3Var.Q;
                    float f12 = ip3Var.R;
                    float A = xg4.A(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    ip3Var.R = A;
                    if (ip3Var.Y && !z4) {
                        float f13 = ip3Var.Q;
                        if (f13 > 0.3f && f13 > (A * 1.5f) + 0.08f && uptimeMillis2 - ip3Var.T > 1000) {
                            ip3Var.T = uptimeMillis2;
                            ip3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - ip3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : n63.g.getInterpolation(f14);
                    float f15 = ip3Var.U;
                    mp3Var.C = interpolation;
                    int[] iArr4 = mp3Var.B;
                    mp3Var.D = f15;
                    ip3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        oq3 oq3Var = ip3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - ip3Var.W) / 1000.0f;
                        Matrix matrix = oq3Var.l;
                        if (oq3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(ul.M(46.0f) * uptimeMillis3, ul.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            oq3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = ip3Var.a.g();
                            ip3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (ip3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * ip3Var.e.e(false, !ip3Var.Y ? 1.0f : (z4 || z2 || ip3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        ip3Var.x.b(Math.min(ul.M(22.0f), rectF2.height() / 2.0f), e, f6, ip3Var.R, canvas, rectF2);
                        ip3Var.I(e, ip3Var.c);
                        ay1Var = dVar.a.R0;
                        if (ay1Var == null && ay1Var.getVisibility() == 0 && ay1Var.getAlpha() > 0.01f && ip3Var.p(rectF)) {
                            ay1Var.getLocationInWindow(iArr5);
                            int a = mp3Var.a((ay1Var.getWidth() / 2.0f) + iArr5[0], (ay1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (mp3.c(svb.w0(svb.d6, nvbVar))) {
                                f10 = qo2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = qo2.f(0.5f, a, iArr2[4]);
                                c = np3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = ip3Var.A0;
                        az1Var = dVar.a.F0;
                        if (az1Var != null) {
                            if (ip3Var.r == 1) {
                                boolean c2 = mp3.c(svb.w0(svb.d6, nvbVar));
                                if (ip3Var.x0 == null || ip3Var.y0 != c2 || ip3Var.z0 != mp3.V) {
                                    ip3Var.y0 = c2;
                                    ip3Var.z0 = mp3.V;
                                    int i4 = svb.Me;
                                    int w0 = svb.w0(i4, nvbVar);
                                    if (c2) {
                                        w0 = mp3.d(w0);
                                    }
                                    int i5 = w0 | (-16777216);
                                    if (c2) {
                                        f7 = mp3.e(-7359233);
                                        i2 = mp3.e(-7411982);
                                        f8 = mp3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = qo2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = qo2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = qo2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        ip3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{qo2.f(f9, i5, f7), qo2.f(f9, i5, i2), qo2.f(f9, i5, f8), qo2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int w02 = svb.w0(i4, nvbVar);
                                        int alpha = Color.alpha(w02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = qo2.o(qo2.f(0.12f, w02 | i, iArr6[i6]), alpha);
                                        }
                                        ip3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = ul.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                ip3Var.x0.setLocalMatrix(matrix2);
                                az1Var.m1 = ip3Var.x0;
                                az1Var.invalidate();
                            } else if (az1Var.m1 != null) {
                                az1Var.m1 = null;
                                az1Var.invalidate();
                            }
                        }
                        ip3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * ip3Var.e.e(false, !ip3Var.Y ? 1.0f : (z4 || z2 || ip3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    ip3Var.x.b(Math.min(ul.M(22.0f), rectF2.height() / 2.0f), e2, f6, ip3Var.R, canvas, rectF2);
                    ip3Var.I(e2, ip3Var.c);
                    ay1Var = dVar.a.R0;
                    if (ay1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = ip3Var.A0;
                    az1Var = dVar.a.F0;
                    if (az1Var != null) {
                    }
                    ip3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        l11 l11Var = this.h;
        if (l11Var != null && this.e) {
            Rect rect3 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) l11Var.b;
            tb2 tb2Var = (tb2) l11Var.c;
            RectF rectF3 = chatActivityEnterView.N6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.M6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    zvc zvcVar = chatActivityEnterView.M6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - zvcVar.d) / f3));
                    zvcVar.d = uptimeMillis4;
                    float f18 = zvcVar.c;
                    zvcVar.c = xg4.A(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.M6.a(canvas, rectF3, Math.min(ul.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    tb2Var.postInvalidateOnAnimation();
                }
            }
        }
        l11 l11Var2 = this.n;
        if (l11Var2 != null && this.e) {
            Rect rect4 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) l11Var2.b;
            tb2 tb2Var2 = (tb2) l11Var2.c;
            RectF rectF4 = chatActivityEnterView2.L6;
            yp3 yp3Var2 = chatActivityEnterView2.y6;
            if (yp3Var2 != null && yp3Var2.d && chatActivityEnterView2.K6 != null && mp3.c(chatActivityEnterView2.I0(svb.d6))) {
                float g2 = yp3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    mp3 mp3Var2 = chatActivityEnterView2.K6;
                    if (!mp3Var2.h) {
                        mp3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.K6.b(Math.min(ul.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    tb2Var2.postInvalidateOnAnimation();
                    if (this.F) {
                        this.s.draw(canvas2);
                    }
                    super.dispatchDraw(canvas);
                }
            }
        }
        canvas2 = canvas;
        if (this.F) {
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
        this.c.setTranslationY((-this.y) - ul.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - ul.M(9.0f);
    }

    public float getInputBubbleHeight() {
        return this.I;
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
        lm0 lm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            lm0 lm0Var2 = this.r;
            this.R = (lm0Var2 != null && lm0Var2.c == 255 && lm0Var2.getBounds().contains(x, y)) || ((lm0Var = this.s) != null && lm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(um0 um0Var) {
        this.M = um0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            lm0 lm0Var = this.r;
            if (lm0Var != null) {
                lm0Var.setAlpha((int) (this.P * f));
            }
            invalidate();
        }
    }

    public void setInputBubbleHeight(float f) {
        this.I = f;
        this.J = Math.round(f);
        a(false);
    }

    public void setInputBubbleTranslationY(float f) {
        this.O = f;
        invalidate();
    }

    public void setInputIslandBubbleDrawable(lm0 lm0Var) {
        this.r = lm0Var;
        lm0Var.r(ul.M(7.0f));
        this.r.s(ul.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(lm0 lm0Var) {
        this.s = lm0Var;
        lm0Var.V = true;
        lm0Var.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
        this.s.v(ul.M(32.0f));
        lm0 lm0Var2 = this.s;
        lm0Var2.T.g = 0.4f;
        lm0Var2.o();
    }

    public void setWindowInsetsProvider(gbd gbdVar) {
        this.a = gbdVar;
    }

    @Override // kvb
    public final void updateColors() {
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        lm0 lm0Var2 = this.s;
        if (lm0Var2 != null) {
            lm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
