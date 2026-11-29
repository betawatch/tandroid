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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class db2 extends FrameLayout implements tqb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public rm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public a6d a;
    public final tb b;
    public final FrameLayout c;
    public final zd d;
    public boolean e;
    public bo3 f;
    public h11 h;
    public h11 n;
    public jm0 r;
    public jm0 s;
    private final Path w;
    public int x;
    public float y;

    public db2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = op7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, dve.e(-1, -2, 80));
        zd zdVar = new zd((byte) 13, context, (Object) this);
        this.d = zdVar;
        addView(zdVar, dve.e(-1, -2, 80));
        this.b = new tb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + hm.L(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int L = hm.L(29.0f);
            float measuredHeight = getMeasuredHeight() - this.E;
            float measuredWidth = getMeasuredWidth();
            float measuredHeight2 = getMeasuredHeight();
            RectF rectF = this.L;
            rectF.set(0.0f, measuredHeight, measuredWidth, measuredHeight2);
            this.w.rewind();
            float f = L;
            this.w.addRoundRect(rectF, new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CW);
            this.w.close();
            invalidate();
        }
    }

    public final void b() {
        int i;
        int measuredHeight;
        rm0 rm0Var = this.M;
        if (rm0Var == null || (i = rm0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        t5d t5dVar = ((d6d) this.a).r;
        int i = t5dVar != null ? t5dVar.a.f(2).d : 0;
        float c = ((d6d) this.a).c();
        zd zdVar = this.d;
        int childCount = zdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = zdVar.getChildAt(i2);
            if (childAt instanceof ar5) {
                ar5 ar5Var = (ar5) childAt;
                ar5Var.a(i);
                ar5Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((d6d) this.a).d();
        this.E = ((d6d) this.a).c();
        int i2 = 0;
        this.F = ((d6d) this.a).s != 1;
        zd zdVar = this.d;
        boolean z = zdVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            zdVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zdVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((d6d) this.a).x;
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
            this.s.u(hm.L(29.0f), hm.L(29.0f), i2, i, true);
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
        ux1 ux1Var;
        ty1 ty1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), ow6.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -hm.L(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        bo3 bo3Var = this.f;
        if (bo3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.S.m;
            io3 io3Var = bo3Var.b;
            wqb wqbVar = io3Var.n;
            RectF rectF = io3Var.y;
            int[] iArr3 = io3Var.E;
            RectF rectF2 = io3Var.a0;
            f = 0.45f;
            no3 no3Var = io3Var.x;
            f2 = 0.3f;
            d dVar = io3Var.f;
            f3 = 1000.0f;
            yo3 yo3Var = io3Var.w;
            f4 = 22.0f;
            if (yo3Var != null && (yo3Var.T || yo3Var.W.c > 0.0f || yo3Var.y0 || yo3Var.C0.c > 0.0f)) {
                yo3Var.invalidate();
            }
            if (io3Var.Z != null) {
                boolean z = io3Var.r == 4;
                zo3 zo3Var = io3Var.a;
                boolean z2 = zo3Var != null && zo3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < io3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = io3Var.b;
                if (j <= 0 || uptimeMillis < j || io3Var.Y || z4) {
                    d = io3Var.Z.d(io3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        io3Var.b = 0L;
                        io3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        io3Var.Z.e(true, 1.0f);
                        d = 1.0f - io3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    io3Var.d = false;
                    io3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = io3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    io3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : io3Var.Q;
                    float f12 = io3Var.R;
                    float A = te4.A(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    io3Var.R = A;
                    if (io3Var.Y && !z4) {
                        float f13 = io3Var.Q;
                        if (f13 > 0.3f && f13 > (A * 1.5f) + 0.08f && uptimeMillis2 - io3Var.T > 1000) {
                            io3Var.T = uptimeMillis2;
                            io3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - io3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : r53.g.getInterpolation(f14);
                    float f15 = io3Var.U;
                    no3Var.C = interpolation;
                    int[] iArr4 = no3Var.B;
                    no3Var.D = f15;
                    io3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        op3 op3Var = io3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - io3Var.W) / 1000.0f;
                        Matrix matrix = op3Var.l;
                        if (op3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(hm.L(46.0f) * uptimeMillis3, hm.L(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            op3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = io3Var.a.g();
                            io3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (io3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * io3Var.e.e(false, !io3Var.Y ? 1.0f : (z4 || z2 || io3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        io3Var.x.b(Math.min(hm.L(22.0f), rectF2.height() / 2.0f), e, f6, io3Var.R, canvas, rectF2);
                        io3Var.I(e, io3Var.c);
                        ux1Var = dVar.a.R0;
                        if (ux1Var == null && ux1Var.getVisibility() == 0 && ux1Var.getAlpha() > 0.01f && io3Var.p(rectF)) {
                            ux1Var.getLocationInWindow(iArr5);
                            int a = no3Var.a((ux1Var.getWidth() / 2.0f) + iArr5[0], (ux1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (no3.c(brb.v0(brb.d6, wqbVar))) {
                                f10 = co2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = co2.f(0.5f, a, iArr2[4]);
                                c = oo3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = io3Var.A0;
                        ty1Var = dVar.a.F0;
                        if (ty1Var != null) {
                            if (io3Var.r == 1) {
                                boolean c2 = no3.c(brb.v0(brb.d6, wqbVar));
                                if (io3Var.x0 == null || io3Var.y0 != c2 || io3Var.z0 != no3.V) {
                                    io3Var.y0 = c2;
                                    io3Var.z0 = no3.V;
                                    int i4 = brb.Me;
                                    int v0 = brb.v0(i4, wqbVar);
                                    if (c2) {
                                        v0 = no3.d(v0);
                                    }
                                    int i5 = v0 | (-16777216);
                                    if (c2) {
                                        f7 = no3.e(-7359233);
                                        i2 = no3.e(-7411982);
                                        f8 = no3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = co2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = co2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = co2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        io3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{co2.f(f9, i5, f7), co2.f(f9, i5, i2), co2.f(f9, i5, f8), co2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int v02 = brb.v0(i4, wqbVar);
                                        int alpha = Color.alpha(v02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = co2.p(co2.f(0.12f, v02 | i, iArr6[i6]), alpha);
                                        }
                                        io3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float L = hm.L(160.0f);
                                matrix2.setScale(L, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * L, 0.0f);
                                io3Var.x0.setLocalMatrix(matrix2);
                                ty1Var.m1 = io3Var.x0;
                                ty1Var.invalidate();
                            } else if (ty1Var.m1 != null) {
                                ty1Var.m1 = null;
                                ty1Var.invalidate();
                            }
                        }
                        io3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * io3Var.e.e(false, !io3Var.Y ? 1.0f : (z4 || z2 || io3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    io3Var.x.b(Math.min(hm.L(22.0f), rectF2.height() / 2.0f), e2, f6, io3Var.R, canvas, rectF2);
                    io3Var.I(e2, io3Var.c);
                    ux1Var = dVar.a.R0;
                    if (ux1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = io3Var.A0;
                    ty1Var = dVar.a.F0;
                    if (ty1Var != null) {
                    }
                    io3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        h11 h11Var = this.h;
        if (h11Var != null && this.e) {
            Rect rect3 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) h11Var.b;
            db2 db2Var = (db2) h11Var.c;
            RectF rectF3 = chatActivityEnterView.O6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.N6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    drc drcVar = chatActivityEnterView.N6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - drcVar.d) / f3));
                    drcVar.d = uptimeMillis4;
                    float f18 = drcVar.c;
                    drcVar.c = te4.A(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.N6.a(canvas, rectF3, Math.min(hm.L(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    db2Var.postInvalidateOnAnimation();
                }
            }
        }
        h11 h11Var2 = this.n;
        if (h11Var2 != null && this.e) {
            Rect rect4 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) h11Var2.b;
            db2 db2Var2 = (db2) h11Var2.c;
            RectF rectF4 = chatActivityEnterView2.M6;
            zo3 zo3Var2 = chatActivityEnterView2.z6;
            if (zo3Var2 != null && zo3Var2.d && chatActivityEnterView2.L6 != null && no3.c(chatActivityEnterView2.J0(brb.d6))) {
                float g2 = zo3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    no3 no3Var2 = chatActivityEnterView2.L6;
                    if (!no3Var2.h) {
                        no3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.L6.b(Math.min(hm.L(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    db2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - hm.L(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - hm.L(9.0f);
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
        jm0 jm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            jm0 jm0Var2 = this.r;
            this.R = (jm0Var2 != null && jm0Var2.c == 255 && jm0Var2.getBounds().contains(x, y)) || ((jm0Var = this.s) != null && jm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(rm0 rm0Var) {
        this.M = rm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            jm0 jm0Var = this.r;
            if (jm0Var != null) {
                jm0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(jm0 jm0Var) {
        this.r = jm0Var;
        jm0Var.r(hm.L(7.0f));
        this.r.s(hm.L(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(jm0 jm0Var) {
        this.s = jm0Var;
        jm0Var.U = true;
        jm0Var.t(hm.L(29.0f), hm.L(29.0f), 0.0f, 0.0f);
        this.s.v(hm.L(32.0f));
        jm0 jm0Var2 = this.s;
        jm0Var2.S.g = 0.4f;
        jm0Var2.o();
    }

    public void setWindowInsetsProvider(a6d a6dVar) {
        this.a = a6dVar;
    }

    @Override // tqb
    public final void updateColors() {
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.updateColors();
        }
        jm0 jm0Var2 = this.s;
        if (jm0Var2 != null) {
            jm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
