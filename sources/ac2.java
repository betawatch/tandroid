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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ac2 extends FrameLayout implements oxb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public an0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public kdd a;
    public final wb b;
    public final FrameLayout c;
    public final kd d;
    public boolean e;
    public qp3 f;
    public q11 h;
    public q11 n;
    public rm0 r;
    public rm0 s;
    private final Path w;
    public int x;
    public float y;

    public ac2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = ov7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, x2f.e(-1, -2, 80));
        kd kdVar = new kd((byte) 13, context, (Object) this);
        this.d = kdVar;
        addView(kdVar, x2f.e(-1, -2, 80));
        this.b = new wb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + bm.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = bm.M(29.0f);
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
        an0 an0Var = this.M;
        if (an0Var == null || (i = an0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        edd eddVar = ((mdd) this.a).r;
        int i = eddVar != null ? eddVar.a.f(2).d : 0;
        float c = ((mdd) this.a).c();
        kd kdVar = this.d;
        int childCount = kdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = kdVar.getChildAt(i2);
            if (childAt instanceof mv5) {
                mv5 mv5Var = (mv5) childAt;
                mv5Var.a(i);
                mv5Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((mdd) this.a).d();
        this.E = ((mdd) this.a).c();
        int i2 = 0;
        this.F = ((mdd) this.a).s != 1;
        kd kdVar = this.d;
        boolean z = kdVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            kdVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kdVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((mdd) this.a).x;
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
            this.s.u(bm.M(29.0f), bm.M(29.0f), i2, i, true);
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
        by1 by1Var;
        az1 az1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), a37.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -bm.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        qp3 qp3Var = this.f;
        if (qp3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.T.m;
            xp3 xp3Var = qp3Var.b;
            rxb rxbVar = xp3Var.n;
            RectF rectF = xp3Var.y;
            int[] iArr3 = xp3Var.E;
            RectF rectF2 = xp3Var.a0;
            f = 0.45f;
            bq3 bq3Var = xp3Var.x;
            f2 = 0.3f;
            d dVar = xp3Var.f;
            f3 = 1000.0f;
            mq3 mq3Var = xp3Var.w;
            f4 = 22.0f;
            if (mq3Var != null && (mq3Var.T || mq3Var.W.c > 0.0f || mq3Var.y0 || mq3Var.C0.c > 0.0f)) {
                mq3Var.invalidate();
            }
            if (xp3Var.Z != null) {
                boolean z = xp3Var.r == 4;
                nq3 nq3Var = xp3Var.a;
                boolean z2 = nq3Var != null && nq3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < xp3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = xp3Var.b;
                if (j <= 0 || uptimeMillis < j || xp3Var.Y || z4) {
                    d = xp3Var.Z.d(xp3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        xp3Var.b = 0L;
                        xp3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        xp3Var.Z.e(true, 1.0f);
                        d = 1.0f - xp3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    xp3Var.d = false;
                    xp3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = xp3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    xp3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : xp3Var.Q;
                    float f12 = xp3Var.R;
                    float z5 = go4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    xp3Var.R = z5;
                    if (xp3Var.Y && !z4) {
                        float f13 = xp3Var.Q;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - xp3Var.T > 1000) {
                            xp3Var.T = uptimeMillis2;
                            xp3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - xp3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : f73.g.getInterpolation(f14);
                    float f15 = xp3Var.U;
                    bq3Var.C = interpolation;
                    int[] iArr4 = bq3Var.B;
                    bq3Var.D = f15;
                    xp3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        er3 er3Var = xp3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - xp3Var.W) / 1000.0f;
                        Matrix matrix = er3Var.l;
                        if (er3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(bm.M(46.0f) * uptimeMillis3, bm.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            er3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = xp3Var.a.g();
                            xp3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (xp3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * xp3Var.e.e(false, !xp3Var.Y ? 1.0f : (z4 || z2 || xp3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        xp3Var.x.b(Math.min(bm.M(22.0f), rectF2.height() / 2.0f), e, f6, xp3Var.R, canvas, rectF2);
                        xp3Var.I(e, xp3Var.c);
                        by1Var = dVar.a.R0;
                        if (by1Var == null && by1Var.getVisibility() == 0 && by1Var.getAlpha() > 0.01f && xp3Var.p(rectF)) {
                            by1Var.getLocationInWindow(iArr5);
                            int a = bq3Var.a((by1Var.getWidth() / 2.0f) + iArr5[0], (by1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (bq3.c(vxb.u0(vxb.X5, rxbVar))) {
                                f10 = hp2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = hp2.f(0.5f, a, iArr2[4]);
                                c = cq3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = xp3Var.A0;
                        az1Var = dVar.a.F0;
                        if (az1Var != null) {
                            if (xp3Var.r == 1) {
                                boolean c2 = bq3.c(vxb.u0(vxb.X5, rxbVar));
                                if (xp3Var.x0 == null || xp3Var.y0 != c2 || xp3Var.z0 != bq3.V) {
                                    xp3Var.y0 = c2;
                                    xp3Var.z0 = bq3.V;
                                    int i4 = vxb.Ge;
                                    int u0 = vxb.u0(i4, rxbVar);
                                    if (c2) {
                                        u0 = bq3.d(u0);
                                    }
                                    int i5 = u0 | (-16777216);
                                    if (c2) {
                                        f7 = bq3.e(-7359233);
                                        i2 = bq3.e(-7411982);
                                        f8 = bq3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = hp2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = hp2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = hp2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        xp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{hp2.f(f9, i5, f7), hp2.f(f9, i5, i2), hp2.f(f9, i5, f8), hp2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int u02 = vxb.u0(i4, rxbVar);
                                        int alpha = Color.alpha(u02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = hp2.o(hp2.f(0.12f, u02 | i, iArr6[i6]), alpha);
                                        }
                                        xp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = bm.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                xp3Var.x0.setLocalMatrix(matrix2);
                                az1Var.m1 = xp3Var.x0;
                                az1Var.invalidate();
                            } else if (az1Var.m1 != null) {
                                az1Var.m1 = null;
                                az1Var.invalidate();
                            }
                        }
                        xp3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * xp3Var.e.e(false, !xp3Var.Y ? 1.0f : (z4 || z2 || xp3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    xp3Var.x.b(Math.min(bm.M(22.0f), rectF2.height() / 2.0f), e2, f6, xp3Var.R, canvas, rectF2);
                    xp3Var.I(e2, xp3Var.c);
                    by1Var = dVar.a.R0;
                    if (by1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = xp3Var.A0;
                    az1Var = dVar.a.F0;
                    if (az1Var != null) {
                    }
                    xp3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        q11 q11Var = this.h;
        if (q11Var != null && this.e) {
            Rect rect3 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) q11Var.b;
            ac2 ac2Var = (ac2) q11Var.c;
            RectF rectF3 = chatActivityEnterView.N6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.M6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    dyc dycVar = chatActivityEnterView.M6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - dycVar.d) / f3));
                    dycVar.d = uptimeMillis4;
                    float f18 = dycVar.c;
                    dycVar.c = go4.z(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.M6.a(canvas, rectF3, Math.min(bm.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    ac2Var.postInvalidateOnAnimation();
                }
            }
        }
        q11 q11Var2 = this.n;
        if (q11Var2 != null && this.e) {
            Rect rect4 = this.r.T.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) q11Var2.b;
            ac2 ac2Var2 = (ac2) q11Var2.c;
            RectF rectF4 = chatActivityEnterView2.L6;
            nq3 nq3Var2 = chatActivityEnterView2.y6;
            if (nq3Var2 != null && nq3Var2.d && chatActivityEnterView2.K6 != null && bq3.c(chatActivityEnterView2.I0(vxb.X5))) {
                float g2 = nq3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    bq3 bq3Var2 = chatActivityEnterView2.K6;
                    if (!bq3Var2.h) {
                        bq3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.K6.b(Math.min(bm.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    ac2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - bm.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - bm.M(9.0f);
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
        rm0 rm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            rm0 rm0Var2 = this.r;
            this.R = (rm0Var2 != null && rm0Var2.c == 255 && rm0Var2.getBounds().contains(x, y)) || ((rm0Var = this.s) != null && rm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(an0 an0Var) {
        this.M = an0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            rm0 rm0Var = this.r;
            if (rm0Var != null) {
                rm0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(rm0 rm0Var) {
        this.r = rm0Var;
        rm0Var.r(bm.M(7.0f));
        this.r.s(bm.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(rm0 rm0Var) {
        this.s = rm0Var;
        rm0Var.V = true;
        rm0Var.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        this.s.v(bm.M(32.0f));
        rm0 rm0Var2 = this.s;
        rm0Var2.T.g = 0.4f;
        rm0Var2.o();
    }

    public void setWindowInsetsProvider(kdd kddVar) {
        this.a = kddVar;
    }

    @Override // oxb
    public final void updateColors() {
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.s;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
