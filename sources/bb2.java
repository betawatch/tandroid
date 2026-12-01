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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bb2 extends FrameLayout implements xsb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public cm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public m8d a;
    public final sb b;
    public final FrameLayout c;
    public final yc d;
    public boolean e;
    public zn3 f;
    public t01 h;
    public t01 n;
    public ul0 r;
    public ul0 s;
    private final Path w;
    public int x;
    public float y;

    public bb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = or7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, vxe.e(-1, -2, 80));
        yc ycVar = new yc((byte) 13, context, (Object) this);
        this.d = ycVar;
        addView(ycVar, vxe.e(-1, -2, 80));
        this.b = new sb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + gl.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = gl.M(29.0f);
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
        cm0 cm0Var = this.M;
        if (cm0Var == null || (i = cm0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        f8d f8dVar = ((p8d) this.a).r;
        int i = f8dVar != null ? f8dVar.a.f(2).d : 0;
        float c = ((p8d) this.a).c();
        yc ycVar = this.d;
        int childCount = ycVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = ycVar.getChildAt(i2);
            if (childAt instanceof es5) {
                es5 es5Var = (es5) childAt;
                es5Var.a(i);
                es5Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((p8d) this.a).d();
        this.E = ((p8d) this.a).c();
        int i2 = 0;
        this.F = ((p8d) this.a).s != 1;
        yc ycVar = this.d;
        boolean z = ycVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            ycVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ycVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((p8d) this.a).x;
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
            this.s.u(gl.M(29.0f), gl.M(29.0f), i2, i, true);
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
        ix1 ix1Var;
        iy1 iy1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), rw6.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -gl.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        zn3 zn3Var = this.f;
        if (zn3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.S.m;
            ho3 ho3Var = zn3Var.b;
            atb atbVar = ho3Var.n;
            RectF rectF = ho3Var.y;
            int[] iArr3 = ho3Var.E;
            RectF rectF2 = ho3Var.a0;
            f = 0.45f;
            mo3 mo3Var = ho3Var.x;
            f2 = 0.3f;
            d dVar = ho3Var.f;
            f3 = 1000.0f;
            xo3 xo3Var = ho3Var.w;
            f4 = 22.0f;
            if (xo3Var != null && (xo3Var.T || xo3Var.W.c > 0.0f || xo3Var.y0 || xo3Var.C0.c > 0.0f)) {
                xo3Var.invalidate();
            }
            if (ho3Var.Z != null) {
                boolean z = ho3Var.r == 4;
                yo3 yo3Var = ho3Var.a;
                boolean z2 = yo3Var != null && yo3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < ho3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = ho3Var.b;
                if (j <= 0 || uptimeMillis < j || ho3Var.Y || z4) {
                    d = ho3Var.Z.d(ho3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        ho3Var.b = 0L;
                        ho3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        ho3Var.Z.e(true, 1.0f);
                        d = 1.0f - ho3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    ho3Var.d = false;
                    ho3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = ho3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    ho3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : ho3Var.Q;
                    float f12 = ho3Var.R;
                    float A = nf4.A(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    ho3Var.R = A;
                    if (ho3Var.Y && !z4) {
                        float f13 = ho3Var.Q;
                        if (f13 > 0.3f && f13 > (A * 1.5f) + 0.08f && uptimeMillis2 - ho3Var.T > 1000) {
                            ho3Var.T = uptimeMillis2;
                            ho3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - ho3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : q53.g.getInterpolation(f14);
                    float f15 = ho3Var.U;
                    mo3Var.C = interpolation;
                    int[] iArr4 = mo3Var.B;
                    mo3Var.D = f15;
                    ho3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        np3 np3Var = ho3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - ho3Var.W) / 1000.0f;
                        Matrix matrix = np3Var.l;
                        if (np3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(gl.M(46.0f) * uptimeMillis3, gl.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            np3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = ho3Var.a.g();
                            ho3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (ho3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * ho3Var.e.e(false, !ho3Var.Y ? 1.0f : (z4 || z2 || ho3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        ho3Var.x.b(Math.min(gl.M(22.0f), rectF2.height() / 2.0f), e, f6, ho3Var.R, canvas, rectF2);
                        ho3Var.I(e, ho3Var.c);
                        ix1Var = dVar.a.R0;
                        if (ix1Var == null && ix1Var.getVisibility() == 0 && ix1Var.getAlpha() > 0.01f && ho3Var.p(rectF)) {
                            ix1Var.getLocationInWindow(iArr5);
                            int a = mo3Var.a((ix1Var.getWidth() / 2.0f) + iArr5[0], (ix1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (mo3.c(etb.v0(etb.d6, atbVar))) {
                                f10 = yn2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = yn2.f(0.5f, a, iArr2[4]);
                                c = no3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = ho3Var.A0;
                        iy1Var = dVar.a.F0;
                        if (iy1Var != null) {
                            if (ho3Var.r == 1) {
                                boolean c2 = mo3.c(etb.v0(etb.d6, atbVar));
                                if (ho3Var.x0 == null || ho3Var.y0 != c2 || ho3Var.z0 != mo3.V) {
                                    ho3Var.y0 = c2;
                                    ho3Var.z0 = mo3.V;
                                    int i4 = etb.Me;
                                    int v0 = etb.v0(i4, atbVar);
                                    if (c2) {
                                        v0 = mo3.d(v0);
                                    }
                                    int i5 = v0 | (-16777216);
                                    if (c2) {
                                        f7 = mo3.e(-7359233);
                                        i2 = mo3.e(-7411982);
                                        f8 = mo3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = yn2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = yn2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = yn2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        ho3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{yn2.f(f9, i5, f7), yn2.f(f9, i5, i2), yn2.f(f9, i5, f8), yn2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int v02 = etb.v0(i4, atbVar);
                                        int alpha = Color.alpha(v02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = yn2.o(yn2.f(0.12f, v02 | i, iArr6[i6]), alpha);
                                        }
                                        ho3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = gl.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                ho3Var.x0.setLocalMatrix(matrix2);
                                iy1Var.m1 = ho3Var.x0;
                                iy1Var.invalidate();
                            } else if (iy1Var.m1 != null) {
                                iy1Var.m1 = null;
                                iy1Var.invalidate();
                            }
                        }
                        ho3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * ho3Var.e.e(false, !ho3Var.Y ? 1.0f : (z4 || z2 || ho3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    ho3Var.x.b(Math.min(gl.M(22.0f), rectF2.height() / 2.0f), e2, f6, ho3Var.R, canvas, rectF2);
                    ho3Var.I(e2, ho3Var.c);
                    ix1Var = dVar.a.R0;
                    if (ix1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = ho3Var.A0;
                    iy1Var = dVar.a.F0;
                    if (iy1Var != null) {
                    }
                    ho3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        t01 t01Var = this.h;
        if (t01Var != null && this.e) {
            Rect rect3 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) t01Var.b;
            bb2 bb2Var = (bb2) t01Var.c;
            RectF rectF3 = chatActivityEnterView.O6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.N6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    itc itcVar = chatActivityEnterView.N6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - itcVar.d) / f3));
                    itcVar.d = uptimeMillis4;
                    float f18 = itcVar.c;
                    itcVar.c = nf4.A(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.N6.a(canvas, rectF3, Math.min(gl.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    bb2Var.postInvalidateOnAnimation();
                }
            }
        }
        t01 t01Var2 = this.n;
        if (t01Var2 != null && this.e) {
            Rect rect4 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) t01Var2.b;
            bb2 bb2Var2 = (bb2) t01Var2.c;
            RectF rectF4 = chatActivityEnterView2.M6;
            yo3 yo3Var2 = chatActivityEnterView2.z6;
            if (yo3Var2 != null && yo3Var2.d && chatActivityEnterView2.L6 != null && mo3.c(chatActivityEnterView2.J0(etb.d6))) {
                float g2 = yo3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    mo3 mo3Var2 = chatActivityEnterView2.L6;
                    if (!mo3Var2.h) {
                        mo3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.L6.b(Math.min(gl.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    bb2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - gl.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - gl.M(9.0f);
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
        ul0 ul0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            ul0 ul0Var2 = this.r;
            this.R = (ul0Var2 != null && ul0Var2.c == 255 && ul0Var2.getBounds().contains(x, y)) || ((ul0Var = this.s) != null && ul0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(cm0 cm0Var) {
        this.M = cm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            ul0 ul0Var = this.r;
            if (ul0Var != null) {
                ul0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(ul0 ul0Var) {
        this.r = ul0Var;
        ul0Var.r(gl.M(7.0f));
        this.r.s(gl.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(ul0 ul0Var) {
        this.s = ul0Var;
        ul0Var.U = true;
        ul0Var.t(gl.M(29.0f), gl.M(29.0f), 0.0f, 0.0f);
        this.s.v(gl.M(32.0f));
        ul0 ul0Var2 = this.s;
        ul0Var2.S.g = 0.4f;
        ul0Var2.o();
    }

    public void setWindowInsetsProvider(m8d m8dVar) {
        this.a = m8dVar;
    }

    @Override // xsb
    public final void updateColors() {
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.s;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        invalidate();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
