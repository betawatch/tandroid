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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pb2 extends FrameLayout implements ptb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public float I;
    public int J;
    public final Rect K;
    public final RectF L;
    public pm0 M;
    public float N;
    public float O;
    public int P;
    public float Q;
    public boolean R;
    public k9d a;
    public final tb b;
    public final FrameLayout c;
    public final hd d;
    public boolean e;
    public vo3 f;
    public g11 h;
    public g11 n;
    public hm0 r;
    public hm0 s;
    private final Path w;
    public int x;
    public float y;

    public pb2(Context context) {
        super(context);
        this.e = true;
        this.w = new Path();
        this.K = new Rect();
        this.L = new RectF();
        this.P = es7.d4;
        this.Q = 1.0f;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        addView(frameLayout, sye.e(-1, -2, 80));
        hd hdVar = new hd((byte) 13, context, (Object) this);
        this.d = hdVar;
        addView(hdVar, sye.e(-1, -2, 80));
        this.b = new tb((byte) 8, context, this);
    }

    public final void a(boolean z) {
        e();
        int round = Math.round(this.y) + pl.M(9.0f) + this.J;
        if (this.x != round || z) {
            this.x = round;
            int M = pl.M(29.0f);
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
        pm0 pm0Var = this.M;
        if (pm0Var == null || (i = pm0Var.getBounds().top) == (measuredHeight = getMeasuredHeight() - Math.round(this.N))) {
            return;
        }
        this.M.setBounds(0, measuredHeight, getMeasuredWidth(), getMeasuredHeight());
        this.b.invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
        invalidate(0, Math.max(0, Math.min(i, measuredHeight)), getMeasuredWidth(), getMeasuredHeight());
    }

    public final void c() {
        d9d d9dVar = ((n9d) this.a).r;
        int i = d9dVar != null ? d9dVar.a.f(2).d : 0;
        float c = ((n9d) this.a).c();
        hd hdVar = this.d;
        int childCount = hdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            KeyEvent.Callback childAt = hdVar.getChildAt(i2);
            if (childAt instanceof at5) {
                at5 at5Var = (at5) childAt;
                at5Var.a(i);
                at5Var.b(c);
            }
        }
    }

    public final void d() {
        int i;
        WindowInsets rootWindowInsets;
        this.y = ((n9d) this.a).d();
        this.E = ((n9d) this.a).c();
        int i2 = 0;
        this.F = ((n9d) this.a).s != 1;
        hd hdVar = this.d;
        boolean z = hdVar.getVisibility() == 0;
        boolean z2 = this.F;
        if (z != z2) {
            hdVar.setVisibility(z2 ? 0 : 8);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hdVar.getLayoutParams();
        int i3 = layoutParams.height;
        int i4 = ((n9d) this.a).x;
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
            this.s.u(pl.M(29.0f), pl.M(29.0f), i2, i, true);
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
        wx1 wx1Var;
        wy1 wy1Var;
        int f7;
        int i;
        int f8;
        float f9;
        int i2;
        int f10;
        float c;
        this.s.setBounds(0, getMeasuredHeight() - ((int) this.E), getMeasuredWidth(), x07.e(58.0f, getMeasuredHeight() - ((int) this.E), getMeasuredHeight()));
        int measuredHeight = getMeasuredHeight() - this.x;
        int round = Math.round(this.G);
        int measuredWidth = getMeasuredWidth() - Math.round(this.H);
        int i3 = this.J;
        Rect rect = this.K;
        rect.set(round, 0, measuredWidth, i3);
        rect.inset(0, -pl.M(7.0f));
        rect.offset(0, measuredHeight + ((int) this.O));
        this.r.setBounds(rect);
        if (this.e) {
            this.r.draw(canvas);
        }
        vo3 vo3Var = this.f;
        if (vo3Var == null || !this.e) {
            f = 0.45f;
            f2 = 0.3f;
            f3 = 1000.0f;
            f4 = 22.0f;
        } else {
            Rect rect2 = this.r.S.m;
            dp3 dp3Var = vo3Var.b;
            stb stbVar = dp3Var.n;
            RectF rectF = dp3Var.y;
            int[] iArr3 = dp3Var.E;
            RectF rectF2 = dp3Var.a0;
            f = 0.45f;
            hp3 hp3Var = dp3Var.x;
            f2 = 0.3f;
            d dVar = dp3Var.f;
            f3 = 1000.0f;
            sp3 sp3Var = dp3Var.w;
            f4 = 22.0f;
            if (sp3Var != null && (sp3Var.T || sp3Var.W.c > 0.0f || sp3Var.y0 || sp3Var.C0.c > 0.0f)) {
                sp3Var.invalidate();
            }
            if (dp3Var.Z != null) {
                boolean z = dp3Var.r == 4;
                tp3 tp3Var = dp3Var.a;
                boolean z2 = tp3Var != null && tp3Var.d;
                boolean z3 = SystemClock.uptimeMillis() < dp3Var.X;
                long uptimeMillis = SystemClock.uptimeMillis();
                boolean z4 = z;
                long j = dp3Var.b;
                if (j <= 0 || uptimeMillis < j || dp3Var.Y || z4) {
                    d = dp3Var.Z.d(dp3Var.Y || z4 || z3 || z2 || j > 0);
                } else {
                    float min = Math.min(1.0f, (uptimeMillis - j) / 580.0f);
                    if (min >= 1.0f) {
                        dp3Var.b = 0L;
                        dp3Var.Z.e(true, 0.0f);
                        d = 0.0f;
                    } else {
                        dp3Var.Z.e(true, 1.0f);
                        d = 1.0f - dp3.J0.getInterpolation(min);
                    }
                }
                if (d <= 0.0f) {
                    dp3Var.d = false;
                    dp3Var.I(0.0f, 0.0f);
                    dVar.c(0.0f, 0);
                } else {
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    float min2 = dp3Var.S == 0 ? 0.016f : Math.min(0.05f, (uptimeMillis2 - r11) / 1000.0f);
                    dp3Var.S = uptimeMillis2;
                    float f11 = z4 ? 0.55f : dp3Var.Q;
                    float f12 = dp3Var.R;
                    float z5 = en4.z(1.0f, (float) Math.exp((-min2) / (f11 > f12 ? 0.12f : 0.4f)), f11 - f12, f12);
                    dp3Var.R = z5;
                    if (dp3Var.Y && !z4) {
                        float f13 = dp3Var.Q;
                        if (f13 > 0.3f && f13 > (z5 * 1.5f) + 0.08f && uptimeMillis2 - dp3Var.T > 1000) {
                            dp3Var.T = uptimeMillis2;
                            dp3Var.U = (float) (((Math.random() * 3.141592653589793d) * 2.0d) - 3.141592653589793d);
                        }
                    }
                    float f14 = (uptimeMillis2 - dp3Var.T) / 1200.0f;
                    float interpolation = (f14 < 0.0f || f14 >= 1.0f || z4) ? -1.0f : k63.g.getInterpolation(f14);
                    float f15 = dp3Var.U;
                    hp3Var.C = interpolation;
                    int[] iArr4 = hp3Var.B;
                    hp3Var.D = f15;
                    dp3Var.c = (f14 < 0.0f || f14 >= 1.0f) ? 0.0f : (float) Math.sin(f14 * 3.141592653589793d);
                    rectF2.set(rect2);
                    if (z4) {
                        jq3 jq3Var = dp3Var.F;
                        float uptimeMillis3 = (SystemClock.uptimeMillis() - dp3Var.W) / 1000.0f;
                        Matrix matrix = jq3Var.l;
                        if (jq3Var.k == null) {
                            f5 = 0.7f;
                            iArr = iArr3;
                        } else {
                            f5 = 0.7f;
                            iArr = iArr3;
                            float sin = (((float) Math.sin((0.23f * uptimeMillis3) + 1.3f)) * 12.0f) + (((float) Math.sin(uptimeMillis3 * 0.45f)) * 28.0f);
                            matrix.reset();
                            matrix.setRotate(sin);
                            matrix.postTranslate(pl.M(46.0f) * uptimeMillis3, pl.M(10.0f) * ((float) Math.sin(uptimeMillis3 * 0.7f)));
                            jq3Var.k.setLocalMatrix(matrix);
                        }
                        iArr2 = iArr4;
                    } else {
                        iArr = iArr3;
                        f5 = 0.7f;
                        if (z2) {
                            float g = dp3Var.a.g();
                            dp3Var.d = true;
                            iArr2 = iArr4;
                            f6 = g;
                        } else {
                            iArr2 = iArr4;
                            if (dp3Var.d) {
                                f6 = 1.0f;
                            }
                        }
                        float e = d * dp3Var.e.e(false, !dp3Var.Y ? 1.0f : (z4 || z2 || dp3Var.d) ? 0.85f : f5);
                        int[] iArr5 = iArr;
                        dp3Var.x.b(Math.min(pl.M(22.0f), rectF2.height() / 2.0f), e, f6, dp3Var.R, canvas, rectF2);
                        dp3Var.I(e, dp3Var.c);
                        wx1Var = dVar.a.R0;
                        if (wx1Var == null && wx1Var.getVisibility() == 0 && wx1Var.getAlpha() > 0.01f && dp3Var.p(rectF)) {
                            wx1Var.getLocationInWindow(iArr5);
                            int a = hp3Var.a((wx1Var.getWidth() / 2.0f) + iArr5[0], (wx1Var.getHeight() / 2.0f) + iArr5[1], rectF);
                            if (hp3.c(wtb.v0(wtb.d6, stbVar))) {
                                f10 = mo2.f(0.4f, a, -1);
                                c = 1.0f;
                            } else {
                                f10 = mo2.f(0.5f, a, iArr2[4]);
                                c = ip3.c(11);
                            }
                            dVar.c(e * c, f10);
                        } else {
                            dVar.c(0.0f, 0);
                        }
                        Matrix matrix2 = dp3Var.A0;
                        wy1Var = dVar.a.F0;
                        if (wy1Var != null) {
                            if (dp3Var.r == 1) {
                                boolean c2 = hp3.c(wtb.v0(wtb.d6, stbVar));
                                if (dp3Var.x0 == null || dp3Var.y0 != c2 || dp3Var.z0 != hp3.V) {
                                    dp3Var.y0 = c2;
                                    dp3Var.z0 = hp3.V;
                                    int i4 = wtb.Me;
                                    int v0 = wtb.v0(i4, stbVar);
                                    if (c2) {
                                        v0 = hp3.d(v0);
                                    }
                                    int i5 = v0 | (-16777216);
                                    if (c2) {
                                        f7 = hp3.e(-7359233);
                                        i2 = hp3.e(-7411982);
                                        f8 = hp3.e(-4940545);
                                        f9 = 0.92f;
                                        i = -16777216;
                                    } else {
                                        f7 = mo2.f(0.55f, iArr2[0], iArr2[4]);
                                        i = -16777216;
                                        int f16 = mo2.f(0.55f, iArr2[1], iArr2[4]);
                                        f8 = mo2.f(0.55f, iArr2[2], iArr2[4]);
                                        f9 = 0.9f;
                                        i2 = f16;
                                    }
                                    if (c2) {
                                        dp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, new int[]{mo2.f(f9, i5, f7), mo2.f(f9, i5, i2), mo2.f(f9, i5, f8), mo2.f(f9, i5, f7)}, (float[]) null, Shader.TileMode.MIRROR);
                                    } else {
                                        int v02 = wtb.v0(i4, stbVar);
                                        int alpha = Color.alpha(v02);
                                        int[] iArr6 = new int[4];
                                        iArr6[0] = f7;
                                        iArr6[1] = i2;
                                        iArr6[2] = f8;
                                        iArr6[3] = f7;
                                        for (int i6 = 0; i6 < 4; i6++) {
                                            iArr6[i6] = mo2.o(mo2.f(0.12f, v02 | i, iArr6[i6]), alpha);
                                        }
                                        dp3Var.x0 = new LinearGradient(0.0f, 0.0f, 1.0f, 0.0f, iArr6, (float[]) null, Shader.TileMode.MIRROR);
                                    }
                                }
                                float M = pl.M(160.0f);
                                matrix2.setScale(M, 1.0f);
                                matrix2.postTranslate(((SystemClock.uptimeMillis() % 6000) / 6000.0f) * 2.0f * M, 0.0f);
                                dp3Var.x0.setLocalMatrix(matrix2);
                                wy1Var.m1 = dp3Var.x0;
                                wy1Var.invalidate();
                            } else if (wy1Var.m1 != null) {
                                wy1Var.m1 = null;
                                wy1Var.invalidate();
                            }
                        }
                        dp3Var.b0.postInvalidateOnAnimation();
                    }
                    f6 = -1.0f;
                    float e2 = d * dp3Var.e.e(false, !dp3Var.Y ? 1.0f : (z4 || z2 || dp3Var.d) ? 0.85f : f5);
                    int[] iArr52 = iArr;
                    dp3Var.x.b(Math.min(pl.M(22.0f), rectF2.height() / 2.0f), e2, f6, dp3Var.R, canvas, rectF2);
                    dp3Var.I(e2, dp3Var.c);
                    wx1Var = dVar.a.R0;
                    if (wx1Var == null) {
                    }
                    dVar.c(0.0f, 0);
                    Matrix matrix22 = dp3Var.A0;
                    wy1Var = dVar.a.F0;
                    if (wy1Var != null) {
                    }
                    dp3Var.b0.postInvalidateOnAnimation();
                }
            }
        }
        g11 g11Var = this.h;
        if (g11Var != null && this.e) {
            Rect rect3 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) g11Var.b;
            pb2 pb2Var = (pb2) g11Var.c;
            RectF rectF3 = chatActivityEnterView.P6;
            ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
            if (recordCircle != null && chatActivityEnterView.O6 != null) {
                long uptimeMillis4 = SystemClock.uptimeMillis();
                if (recordCircle.e0 > 0.003f && uptimeMillis4 - recordCircle.f0 <= 100) {
                    float f17 = recordCircle.n.t;
                    duc ducVar = chatActivityEnterView.O6;
                    float max = Math.max(0.0f, Math.min(1.0f, f17));
                    float min3 = Math.min(0.1f, Math.max(0.0f, (uptimeMillis4 - ducVar.d) / f3));
                    ducVar.d = uptimeMillis4;
                    float f18 = ducVar.c;
                    ducVar.c = en4.z(1.0f, (float) Math.exp((-min3) / (max > f18 ? 0.04f : 0.18f)), max - f18, f18);
                    rectF3.set(rect3);
                    chatActivityEnterView.O6.a(canvas, rectF3, Math.min(pl.M(f4), rectF3.height() / 2.0f), recordCircle.e0, uptimeMillis4, chatActivityEnterView.k5);
                    pb2Var.postInvalidateOnAnimation();
                }
            }
        }
        g11 g11Var2 = this.n;
        if (g11Var2 != null && this.e) {
            Rect rect4 = this.r.S.m;
            ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) g11Var2.b;
            pb2 pb2Var2 = (pb2) g11Var2.c;
            RectF rectF4 = chatActivityEnterView2.N6;
            tp3 tp3Var2 = chatActivityEnterView2.A6;
            if (tp3Var2 != null && tp3Var2.d && chatActivityEnterView2.M6 != null && hp3.c(chatActivityEnterView2.I0(wtb.d6))) {
                float g2 = tp3Var2.g();
                if (g2 >= 0.0f) {
                    float min4 = Math.min(1.0f, (1.0f - g2) / f2) * Math.min(1.0f, g2 / 0.15f);
                    hp3 hp3Var2 = chatActivityEnterView2.M6;
                    if (!hp3Var2.h) {
                        hp3Var2.h = true;
                    }
                    if (min4 > 0.001f) {
                        rectF4.set(rect4);
                        canvas2 = canvas;
                        chatActivityEnterView2.M6.b(Math.min(pl.M(f4), rectF4.height() / 2.0f), min4 * f, g2, 0.35f, canvas2, rectF4);
                    } else {
                        canvas2 = canvas;
                    }
                    pb2Var2.postInvalidateOnAnimation();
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
        this.c.setTranslationY((-this.y) - pl.M(9.0f));
        this.d.setTranslationY(r0.getMeasuredHeight() - this.E);
    }

    public View getFadeView() {
        return this.b;
    }

    public FrameLayout getInAppKeyboardBubbleContainer() {
        return this.d;
    }

    public float getInputBubbleBottom() {
        return (getMeasuredHeight() - this.y) - pl.M(9.0f);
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
        hm0 hm0Var;
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            hm0 hm0Var2 = this.r;
            this.R = (hm0Var2 != null && hm0Var2.c == 255 && hm0Var2.getBounds().contains(x, y)) || ((hm0Var = this.s) != null && hm0Var.getBounds().contains(x, y));
        }
        if (action == 1 || action == 3) {
            this.R = false;
        }
        return this.R;
    }

    public void setBackgroundWithFadeDrawable(pm0 pm0Var) {
        this.M = pm0Var;
    }

    public void setBlurredBottomHeight(float f) {
        if (this.N != f) {
            this.N = f;
            b();
        }
    }

    public void setInputBubbleAlpha(int i) {
        this.P = i;
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setAlpha((int) (i * this.Q));
        }
    }

    public void setInputBubbleExtraAlpha(float f) {
        if (this.Q != f) {
            this.Q = f;
            hm0 hm0Var = this.r;
            if (hm0Var != null) {
                hm0Var.setAlpha((int) (this.P * f));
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

    public void setInputIslandBubbleDrawable(hm0 hm0Var) {
        this.r = hm0Var;
        hm0Var.r(pl.M(7.0f));
        this.r.s(pl.M(22.0f));
    }

    public void setUnderKeyboardBackgroundDrawable(hm0 hm0Var) {
        this.s = hm0Var;
        hm0Var.U = true;
        hm0Var.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        this.s.v(pl.M(32.0f));
        hm0 hm0Var2 = this.s;
        hm0Var2.S.g = 0.4f;
        hm0Var2.o();
    }

    public void setWindowInsetsProvider(k9d k9dVar) {
        this.a = k9dVar;
    }

    @Override // ptb
    public final void updateColors() {
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.s;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
