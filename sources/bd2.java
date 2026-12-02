// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class bd2 {
    public final yc2 a;
    public GradientDrawable b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public StaticLayout h;
    public StaticLayout i;
    public int j;
    public float k;
    public int l;
    public int m;
    public int n;
    public int o = 45;
    public LinearGradient p;
    public tk7 q;
    public int r;
    public ae6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public h51 w;
    public rf0 x;

    public bd2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0a88  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0acf  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0b4b  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0bc7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0cf3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0e4d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0e8b  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0f27  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0feb  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0f91  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0fdd  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x1043  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x1276  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x1314  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x1319  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x1379  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x1462  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x147e  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x13a5  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x1316  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0ce4  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x063d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f) {
        float f2;
        int M;
        int extraTextX;
        int i;
        int M2;
        int V1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        uf9 uf9Var;
        byte b;
        boolean z;
        float f4;
        int i5;
        int i6;
        float f5;
        boolean z2;
        RectF rectF;
        int i7;
        byte b2;
        int i8;
        float f6;
        boolean z3;
        int i9;
        float f7;
        int i10;
        float f8;
        int i11;
        int i12;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int i13;
        ImageReceiver imageReceiver;
        int i14;
        float f14;
        ImageReceiver imageReceiver2;
        fd2 fd2Var;
        int i15;
        RectF rectF2;
        int i16;
        ml mlVar;
        float f15;
        float f16;
        byte b3;
        float f17;
        float f18;
        float f19;
        float f20;
        RectF rectF3;
        float f21;
        Drawable drawable;
        Drawable mutate;
        float f22;
        boolean z4;
        ae6 ae6Var;
        float f23;
        byte b4;
        int M4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        hx hxVar;
        z77 z77Var;
        uf9 uf9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float u;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        hx hxVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        yc2 yc2Var = this.a;
        RadialProgress2 radialProgress2 = yc2Var.Q0;
        ImageReceiver imageReceiver4 = yc2Var.V0;
        RectF rectF4 = yc2Var.M2;
        RectF rectF5 = yc2Var.c4;
        fd2 fd2Var2 = yc2Var.vb;
        ml mlVar2 = yc2Var.U0;
        if (yc2Var.Q5.q4() || yc2Var.Q5.F4() || yc2Var.R1 || yc2Var.T1 || yc2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((yc2Var.getBackgroundDrawableRight() + (fd2Var2 != null ? fd2Var2.i0 : 0.0f)) - gl.M(10 + ((!yc2Var.Q5.O3() || yc2Var.C6 || yc2Var.K) ? 0 : 6))) - yc2Var.getExtraTextX();
            if (yc2Var.T1) {
                V1 = gl.M(14.0f) + yc2Var.hb;
                M2 = yc2Var.p0 - gl.M(10.0f);
            } else {
                if (yc2Var.U1) {
                    V1 = yc2Var.hb + gl.M(14.0f);
                    i2 = yc2Var.p0;
                    M3 = gl.M(1.0f);
                } else {
                    if (!yc2Var.Q5.q4()) {
                        if (yc2Var.Q5.O3()) {
                            i = yc2Var.getExtraTextX() + gl.M(12.0f) + yc2Var.N6;
                            f2 = 1.0f;
                            if (yc2Var.Q5.D == 19) {
                                i -= Math.max(0, (gl.M(14.0f) + (Math.max(yc2Var.X7, yc2Var.Z7) + i)) - gl.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = yc2Var.C6;
                            int i22 = yc2Var.N6;
                            if (z6) {
                                M = gl.M(12.0f) + i22;
                                extraTextX = yc2Var.getExtraTextX();
                            } else {
                                M = gl.M(yc2Var.K ? 12.0f : 18.0f) + i22;
                                extraTextX = yc2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + fd2Var2.h0)) - gl.M(1.33f);
                        int i23 = yc2Var.q0;
                        V1 = fd2Var2.s2 ? gl.V1(fd2Var2.L1, fd2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = yc2Var.W1;
                        if (fd2Var2 == null && fd2Var2.J1) {
                            i4 = M2;
                            i24 = gl.V1(fd2Var2.L1, fd2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        uf9Var = yc2Var.o8;
                        if (uf9Var == null) {
                            uf9Var = new uf9(yc2Var);
                            yc2Var.o8 = uf9Var;
                        }
                        etb.Y2.setColor(uf9Var.a(yc2Var.Q5, yc2Var.wa, yc2Var.xa, yc2Var.dc, 3));
                        uf9 uf9Var3 = yc2Var.o8;
                        byte b7 = yc2Var.y2;
                        uf9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (yc2Var.Q5.q4() || yc2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !yc2Var.u2 || (b = yc2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = yc2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!yc2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || yc2Var.x1 || b == 26);
                        sc2 sc2Var = yc2Var.fb;
                        z = sc2Var == null && sc2Var.n1(yc2Var, 2);
                        if (!yc2Var.U1 || yc2Var.Q5.v3() || yc2Var.Q5.F4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = V1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            b2 = 1;
                            i8 = 0;
                            f6 = 10.0f;
                            z3 = false;
                        } else {
                            if (this.w == null) {
                                f31 = 2.0f;
                                this.w = new h51(yc2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (yc2Var.u2 ? gl.M(42.0f) : 0)) / f36) + V1);
                            RectF rectF6 = gl.P;
                            rectF6.set(f3, V1 - gl.M(6.0f), i4 + i3, V1 + i25 + (yc2Var.u2 ? gl.M(42.0f) : 0));
                            yc2Var.o8.o(z);
                            float floor = (float) Math.floor(wja.U0 / (yc2Var.Q5.q4() ? f36 : 3.0f));
                            uf9 uf9Var4 = yc2Var.o8;
                            if (z8) {
                                boolean z10 = fd2Var2.t1;
                                boolean z11 = yc2Var.x1;
                                if (z10) {
                                    f34 = fd2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = gl.M(18.0f) + mlVar2.O0;
                                StaticLayout staticLayout = yc2Var.g2;
                                if (staticLayout != null) {
                                    f35 = f37;
                                    i21 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                                } else {
                                    f35 = f37;
                                    i21 = 0;
                                }
                                f33 = (M5 + i21) * f35;
                            } else {
                                f32 = floor;
                                f33 = 0.0f;
                            }
                            uf9Var4.j(f33);
                            i6 = V1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            uf9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = yc2Var.o8.x;
                            rf0 rf0Var = this.x;
                            if (rf0Var == null) {
                                yc2Var.eb = i26;
                                rf0 Y = etb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(yc2Var);
                                etb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(yc2Var);
                            } else if (yc2Var.eb != i26) {
                                yc2Var.eb = i26;
                                etb.F1(rf0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            yc2Var.o8.f(canvas, rectF6, f);
                            b2 = 1;
                            yc2Var.o8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (yc2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - gl.M(17.0f);
                            if (yc2Var.x1) {
                                mlVar2.L0 = ((i7 + i5) - mlVar2.N0) - gl.M(6.0f);
                                mlVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                mlVar2.L0 = (yc2Var.U1 ? -gl.M(6.3f) : gl.M(f6)) + i7;
                                i9 = i6;
                                mlVar2.M0 = i9;
                            }
                            if (fd2Var2 == null || !fd2Var2.t1) {
                                f30 = 2.0f;
                                if (!yc2Var.x1 && (b6 = yc2Var.M1) != 7 && b6 != b2) {
                                    mlVar2.l0(M6);
                                }
                            } else {
                                if (!yc2Var.x1 && yc2Var.M1 != b2) {
                                    mlVar2.l0((int) gl.S1(fd2Var2.p1, M6, fd2Var2.L1));
                                }
                                mlVar2.L0 = gl.S1(fd2Var2.r1, mlVar2.r(), fd2Var2.L1) - (mlVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                mlVar2.M0 = gl.S1(fd2Var2.s1, mlVar2.s(), fd2Var2.L1) - (mlVar2.O0 / 2.0f);
                            }
                            if (!yc2Var.x1 && yc2Var.y1) {
                                int M7 = gl.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int z12 = (int) pp1.z(mlVar2.N0, f39, f40, mlVar2.L0);
                                yc2Var.K3 = z12;
                                int z13 = (int) pp1.z(mlVar2.O0, f39, f40, mlVar2.M0);
                                yc2Var.L3 = z13;
                                radialProgress2.p(z12, z13, z12 + M7, z13 + M7);
                            }
                            if (yc2Var.Lb && MediaController.z().H(yc2Var.Q5) && (hxVar2 = MediaController.z().M0) != null && hxVar2.d && canvas2.isHardwareAccelerated()) {
                                yc2Var.xb = true;
                                yc2Var.S9 = true;
                            } else {
                                sc2 sc2Var2 = yc2Var.fb;
                                if (sc2Var2 == null || sc2Var2.M1() == null || !yc2Var.fb.M1().g(yc2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        mlVar2.setAlpha(f4);
                                        if (yc2Var.w()) {
                                            yc2Var.xb = mlVar2.g(canvas2);
                                        } else {
                                            yc2Var.xb = true;
                                        }
                                        if (yc2Var.Q5.t2()) {
                                            imageReceiver4.setAlpha(f4);
                                            yc2Var.N0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        mlVar2.setAlpha(1.0f);
                                    } else {
                                        if (yc2Var.w()) {
                                            yc2Var.xb = mlVar2.g(canvas2);
                                        } else {
                                            yc2Var.xb = true;
                                        }
                                        if (yc2Var.Q5.t2()) {
                                            yc2Var.N0(canvas2);
                                        }
                                    }
                                    i10 = (int) (mlVar2.O0 + gl.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (mlVar2.O0 + gl.M(6.0f) + i9);
                        }
                        if (yc2Var.g2 == null) {
                            if (yc2Var.h2 != null) {
                                i10 += gl.M(f7);
                            }
                            int M8 = i10 - gl.M(f7);
                            int alpha = etb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                etb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(yc2Var.d2) > f8) {
                                f29 = ((i5 - gl.M(yc2Var.U1 ? 0.0f : 20.0f)) - yc2Var.f2) - yc2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (yc2Var.U1 ? i8 : gl.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - gl.M(f8));
                            mua.g(canvas2, yc2Var.g2);
                            canvas2.restore();
                            if (yc2Var.h2 != null) {
                                float M10 = M9 + yc2Var.e2 + gl.M(12.0f);
                                yc2Var.k2 = M10;
                                yc2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - gl.M(6.0f), yc2Var.l2 - gl.M(2.0f), yc2Var.k2 + yc2Var.i2 + gl.M(6.0f), yc2Var.l2 + yc2Var.j2 + gl.M(2.0f));
                                h51 h51Var = yc2Var.n2;
                                if (h51Var == null) {
                                    h51Var = new h51(yc2Var);
                                    yc2Var.n2 = h51Var;
                                }
                                float a2 = h51Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                etb.M2.setColor(etb.Y2.getColor());
                                int alpha2 = etb.M2.getAlpha();
                                etb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), etb.M2);
                                etb.M2.setAlpha(alpha2);
                                etb.c3.setColor(etb.Y2.getColor());
                                etb.c3.setAlpha(etb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(yc2Var.k2, yc2Var.l2);
                                yc2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = yc2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            etb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!yc2Var.T1 || yc2Var.U1) && yc2Var.Q5.V5(fd2Var2) != 0) {
                            i9 = nm9.v(4.0f, yc2Var.Q5.V5(fd2Var2), i9);
                            i10 = nm9.v(4.0f, yc2Var.Q5.V5(fd2Var2), i10);
                        }
                        int i29 = i9;
                        if (yc2Var.O1 && z8) {
                            if (yc2Var.x1) {
                                float f42 = (fd2Var2 == null || !fd2Var2.t1) ? 1.0f : fd2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((gl.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - gl.M(17.0f);
                                f9 = 4.0f;
                                if (yc2Var.x1 || yc2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = gl.Q;
                                    int M12 = gl.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, nm9.v(f43, i7, M11), ((int) mlVar2.O0) + i10);
                                    RectF rectF7 = gl.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = yc2Var.e4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (mlVar2.n() != null) {
                                                int[] b8 = ape.b(mlVar2.n(), etb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = yc2Var.e4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = yc2Var.e4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = yc2Var.V9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            yc2Var.V9 = new Path();
                                        }
                                        yc2Var.V9.addRoundRect(rectF7, gl.M(4.0f), gl.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(yc2Var.V9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((yc2Var.D2 - mlVar2.N0) - gl.M(f10)) - (fd2Var2 == null ? 0.0f : yc2Var.Q5.O3() ? fd2Var2.h0 : -fd2Var2.i0)) / 2.0f;
                                }
                                if (yc2Var.A2 != 0) {
                                    float M13 = gl.M(f10) + i12;
                                    mlVar2.L0 = pp1.z(this.r, mlVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    mlVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, mlVar2.x());
                                    etb.M2.setColor(yn2.o(yc2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, gl.M(4.0f), gl.M(4.0f), etb.M2);
                                } else {
                                    mlVar2.L0 = f26 + f5 + gl.M(f10);
                                    mlVar2.M0 = i10;
                                }
                                if (yc2Var.y2 != 17) {
                                    if (fd2Var2 != null && fd2Var2.t1) {
                                        if (!yc2Var.x1 && yc2Var.M1 != 1) {
                                            mlVar2.l0((int) gl.S1(fd2Var2.p1, M11, fd2Var2.L1));
                                        }
                                        mlVar2.L0 = gl.S1(fd2Var2.r1, mlVar2.r(), fd2Var2.L1) - (mlVar2.N0 / 2.0f);
                                        mlVar2.M0 = gl.S1(fd2Var2.s1, mlVar2.s(), fd2Var2.L1) - (mlVar2.O0 / 2.0f);
                                    } else if (!yc2Var.x1 && yc2Var.M1 != 1) {
                                        mlVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(mlVar2.L0, mlVar2.M0, mlVar2.w(), mlVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        etb.M2.setShader(null);
                                        etb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            etb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = ie0.d(ie0.c(gl.r1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        etb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            etb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        tk7 tk7Var = new tk7(true, this.j, this.l, this.m, this.n);
                                        this.q = tk7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            mlVar2.W(tk7Var.k);
                                        }
                                        if (!mlVar2.D()) {
                                            this.q.u(gl.M(4.0f));
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    tk7 tk7Var2 = this.q;
                                    if (tk7Var2 != null) {
                                        tk7Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (yc2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(mlVar2.L0, mlVar2.M0, mlVar2.w(), mlVar2.x(), etb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, gl.M(4.0f), gl.M(4.0f), etb.M2);
                                    }
                                    etb.M2.setShader(null);
                                    etb.M2.setAlpha(or7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (yc2Var.O1 && yc2Var.u2 && yc2Var.y2 != 9) {
                                    if (yc2Var.y1) {
                                        int M14 = gl.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int z14 = (int) pp1.z(mlVar2.N0, f45, 2.0f, mlVar2.L0);
                                        yc2Var.K3 = z14;
                                        int z15 = (int) pp1.z(mlVar2.O0, f45, 2.0f, mlVar2.M0);
                                        yc2Var.L3 = z15;
                                        radialProgress2.p(z14, z15, z14 + M14, M14 + z15);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    sc2 sc2Var3 = yc2Var.fb;
                                    if (sc2Var3 != null && sc2Var3.M1() != null && yc2Var.fb.M1().g(yc2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        mlVar2.setAlpha(f4);
                                        if (yc2Var.w()) {
                                            yc2Var.xb = mlVar2.g(canvas2);
                                        } else {
                                            yc2Var.xb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (yc2Var.Q5.t2()) {
                                            imageReceiver.setAlpha(f4);
                                            yc2Var.N0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        mlVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (yc2Var.w()) {
                                            yc2Var.xb = mlVar2.g(canvas2);
                                        } else {
                                            yc2Var.xb = true;
                                        }
                                        if (yc2Var.Q5.t2()) {
                                            yc2Var.N0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (fd2Var2 == null || !fd2Var2.h) {
                                    f13 = 6.0f;
                                    u = nm9.u(mlVar2.O0, gl.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    u = nm9.u(fd2Var2.q0, gl.M(6.0f), f27, i19);
                                }
                                i10 = (int) u;
                                if (yc2Var.Q5.O3()) {
                                    TextPaint textPaint = etb.Y2;
                                    int i30 = etb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(yn2.o(yc2Var.a2(i30), i31));
                                    etb.Z2.setColor(yn2.o(yc2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = etb.Y2;
                                    int i32 = etb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(yn2.o(yc2Var.a2(i32), i33));
                                    etb.Z2.setColor(yn2.o(yc2Var.a2(i32), i33));
                                }
                                if (yc2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += gl.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - gl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(gl.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - gl.M(20.0f)) - this.f) - this.g : 0), (i10 - gl.M(3.0f)) + (!fd2Var2.s2 ? (-fd2Var2.k0) + fd2Var2.j0 : f12));
                                    TextPaint paint = yc2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    mua.g(canvas2, yc2Var.o2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += yc2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += gl.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - gl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(gl.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - gl.M(20.0f)) - this.d) - this.e : 0), (i10 - gl.M(3.0f)) + (!fd2Var2.s2 ? (-fd2Var2.k0) + fd2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    mua.g(canvas2, this.i);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (yc2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += gl.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - gl.M(1.0f);
                                    }
                                    yc2Var.Y1 = i34 - gl.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(gl.M(f10) + i12 + (Math.abs(yc2Var.c2) > 1 ? ((i14 - gl.M(20.0f)) - yc2Var.b2) - yc2Var.c2 : 0), yc2Var.Y1 + (!fd2Var2.s2 ? (-fd2Var2.k0) + fd2Var2.j0 : f12));
                                    if (yc2Var.y0 == -10 && yc2Var.u4.g(canvas2)) {
                                        yc2Var.invalidate();
                                    }
                                    yc2Var.o1(canvas2, -2);
                                    sc2 sc2Var4 = yc2Var.fb;
                                    if (sc2Var4 != null && sc2Var4.p2() != null && yc2Var.getDelegate().p2().y(yc2Var.Q5)) {
                                        yc2Var.fb.p2().X(yc2Var.Q5.O3(), yc2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = yc2Var.p2.getPaint();
                                    if (z3 && (z77Var = yc2Var.Q5) != null && !z77Var.O3() && (uf9Var2 = yc2Var.o8) != null) {
                                        paint3.linkColor = uf9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    mua.g(canvas2, yc2Var.p2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = yc2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    fd2Var = fd2Var2;
                                    mlVar = mlVar2;
                                    gm.drawAnimatedEmojis(canvas2, staticLayout2, yc2Var.Pa, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, yc2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = yc2Var.a2(yc2Var.Q5.O3() ? etb.Yc : etb.Xc);
                                    i10 = yc2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    fd2Var = fd2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    mlVar = mlVar2;
                                }
                                int i35 = i11;
                                if (yc2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += gl.M(f14);
                                    }
                                    int M15 = i15 - gl.M(17.0f);
                                    if (yc2Var.x1) {
                                        mlVar.L0 = ((i12 + i15) - mlVar.N0) - gl.M(f13);
                                        mlVar.M0 = i35;
                                    } else {
                                        mlVar.L0 = i12 + (yc2Var.U1 ? -gl.M(6.3f) : gl.M(f10));
                                        mlVar.M0 = i10;
                                    }
                                    if (fd2Var != null && fd2Var.t1) {
                                        if (!yc2Var.x1 && yc2Var.M1 != 1) {
                                            mlVar.l0((int) gl.S1(fd2Var.p1, M15, fd2Var.L1));
                                        }
                                        mlVar.L0 = gl.S1(fd2Var.r1, mlVar.r(), fd2Var.L1) - (mlVar.N0 / f14);
                                        mlVar.M0 = gl.S1(fd2Var.s1, mlVar.s(), fd2Var.L1) - (mlVar.O0 / f14);
                                    } else if (!yc2Var.x1 && (b5 = yc2Var.M1) != 7 && b5 != 1) {
                                        mlVar.l0(M15);
                                    }
                                    if (yc2Var.x1 || !yc2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = gl.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int z16 = (int) pp1.z(mlVar.N0, f46, f16, mlVar.L0);
                                        yc2Var.K3 = z16;
                                        int z17 = (int) pp1.z(mlVar.O0, f46, f16, mlVar.M0);
                                        yc2Var.L3 = z17;
                                        radialProgress2.p(z16, z17, z16 + M16, M16 + z17);
                                    }
                                    if (yc2Var.Lb && MediaController.z().H(yc2Var.Q5) && (hxVar = MediaController.z().M0) != null && hxVar.d && canvas2.isHardwareAccelerated()) {
                                        yc2Var.xb = true;
                                        yc2Var.S9 = true;
                                    } else {
                                        sc2 sc2Var5 = yc2Var.fb;
                                        if (sc2Var5 == null || sc2Var5.M1() == null || !yc2Var.fb.M1().g(yc2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                mlVar.setAlpha(f15);
                                                if (yc2Var.w()) {
                                                    yc2Var.xb = mlVar.g(canvas2);
                                                } else {
                                                    yc2Var.xb = true;
                                                }
                                                if (yc2Var.Q5.t2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    yc2Var.N0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                mlVar.setAlpha(f24);
                                            } else {
                                                if (yc2Var.w()) {
                                                    yc2Var.xb = mlVar.g(canvas2);
                                                } else {
                                                    yc2Var.xb = true;
                                                }
                                                if (yc2Var.Q5.t2()) {
                                                    yc2Var.N0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = yc2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    yc2Var.M3 = (int) (mlVar.L0 + gl.M(8.0f));
                                    int M17 = (int) (mlVar.M0 + gl.M(8.0f));
                                    yc2Var.N3 = M17;
                                    RadialProgress2 radialProgress22 = yc2Var.R0;
                                    int i36 = yc2Var.M3;
                                    radialProgress22.p(i36, M17, gl.M(24.0f) + i36, gl.M(24.0f) + yc2Var.N3);
                                }
                                Paint c2 = yc2Var.c2("paintChatTimeBackground");
                                if (this.h == null && mlVar.R0) {
                                    int M18 = (int) (((mlVar.L0 + mlVar.N0) - gl.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((mlVar.M0 + mlVar.O0) - gl.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - gl.M(f9), M19 - gl.M(1.5f), gl.M(f9) + this.c + M18, gl.M(14.5f) + M19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * yc2Var.l4));
                                    etb.J2.setAlpha((int) (yc2Var.l4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, gl.M(f9), gl.M(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    etb.J2.setAlpha(or7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (yc2Var.q2 != null && ((!(z5 = yc2Var.O1) || mlVar.R0) && yc2Var.A2 == 0)) {
                                    if (yc2Var.T1 && !yc2Var.U1 && yc2Var.M1 != 8) {
                                        i17 = (int) (((mlVar.L0 + mlVar.N0) - gl.M(f17)) - yc2Var.Z1);
                                        i10 = (int) ((mlVar.M0 + mlVar.O0) - gl.M(f19));
                                        rectF3.set(i17 - gl.M(f9), i10 - gl.M(f20), gl.M(f9) + yc2Var.Z1 + i17, gl.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, gl.M(f9), gl.M(f9), yc2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (mlVar.L0 + gl.M(8.5f));
                                        i10 = (int) (mlVar.M0 + gl.M(f13));
                                        rectF3.set(M20 - gl.M(f9), i10 - gl.M(f20), gl.M(f9) + yc2Var.Z1 + M20, gl.M(yc2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, gl.M(f9), gl.M(f9), c2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (yc2Var.U1) {
                                        if (yc2Var.O1) {
                                            etb.L2.setColor(yc2Var.a2(etb.Ad));
                                        } else if (yc2Var.Q5.O3()) {
                                            etb.L2.setColor(yc2Var.a2(etb.Wc));
                                        } else {
                                            etb.L2.setColor(yc2Var.a2(etb.Vc));
                                        }
                                    }
                                    yc2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                yc2Var.C1(canvas2, yc2Var.o8.h());
                                int i37 = i12;
                                yc2Var.P.b(canvas2, yc2Var.hb, i37, yc2Var.dc);
                                yc2Var.Q.b(canvas2, yc2Var.hb, i37, yc2Var.dc);
                                if (yc2Var.u2) {
                                    if (yc2Var.Q5.O3()) {
                                        int a22 = yc2Var.a2(etb.Ob);
                                        if (yc2Var.m8 == null) {
                                            if (yc2Var.y2 == 27) {
                                                b22 = yc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                yc2Var.m8 = b22;
                                            } else {
                                                b22 = yc2Var.b2("drawableMsgOutInstant");
                                                yc2Var.m8 = b22;
                                            }
                                            yc2Var.l8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (yc2Var.l8 != a22) {
                                            Drawable drawable2 = yc2Var.m8;
                                            yc2Var.l8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = yc2Var.m8;
                                        etb.M2.setColor(a22);
                                        etb.Y1.setColor(etb.p1(0.1f, a22));
                                        ae6 ae6Var2 = this.s;
                                        if (ae6Var2 != null) {
                                            ae6Var2.g(etb.p1(0.1f, a22), etb.p1(0.3f, a22), etb.p1(0.3f, a22), etb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = yc2Var.a2(etb.Bd);
                                        if (yc2Var.o8 != null && !yc2Var.Q5.F4()) {
                                            a23 = yc2Var.o8.h();
                                        }
                                        if (yc2Var.m8 == null) {
                                            byte b9 = yc2Var.y2;
                                            if (b9 == 16) {
                                                mutate = yc2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                yc2Var.m8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = yc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                yc2Var.m8 = mutate;
                                            } else {
                                                mutate = yc2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                yc2Var.m8 = mutate;
                                            }
                                            yc2Var.l8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (yc2Var.l8 != a23) {
                                            Drawable drawable3 = yc2Var.m8;
                                            yc2Var.l8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = yc2Var.m8;
                                        etb.M2.setColor(a23);
                                        etb.Y1.setColor(etb.p1(0.1f, a23));
                                        ae6 ae6Var3 = this.s;
                                        if (ae6Var3 != null) {
                                            ae6Var3.g(etb.p1(0.1f, a23), etb.p1(0.3f, a23), etb.p1(0.3f, a23), etb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = gl.M(14.0f) + i13 + i25;
                                        int alpha7 = etb.M2.getAlpha();
                                        etb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(gl.M(f10) + i37, gl.M(f18) + r3, (i37 + i15) - gl.M(7.0f), Math.max(1, gl.M(0.66f)) + gl.M(f18) + r3, etb.M2);
                                        canvas2 = canvas;
                                        etb.M2.setAlpha(alpha7);
                                        byte b10 = yc2Var.y2;
                                        float M22 = gl.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + yc2Var.s2;
                                        float z18 = pp1.z(i15, M22, f18, f5);
                                        byte b11 = yc2Var.y2;
                                        if (b11 == 0) {
                                            float M23 = gl.M(1.0f) + M21;
                                            int M24 = gl.M(9.0f);
                                            int M25 = gl.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) z18;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = gl.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) z18;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = gl.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                z18 -= gl.M(11.0f);
                                                float M26 = M22 + z18 + gl.M(f9);
                                                float M27 = M21 - gl.M(2.0f);
                                                int M28 = gl.M(18.0f);
                                                int M29 = gl.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (yc2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(z18 - yc2Var.t2, M21);
                                                mua.g(canvas2, yc2Var.r2);
                                                canvas2.restore();
                                            }
                                        }
                                        z18 += M4;
                                        if (yc2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (yc2Var.Q5.F4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = gl.M(f10) + i44;
                                        ae6 ae6Var4 = this.s;
                                        if (ae6Var4 != null && !z2 && !ae6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        ae6 ae6Var5 = this.s;
                                        if (ae6Var5 == null) {
                                            if (z2) {
                                                ae6 ae6Var6 = new ae6();
                                                this.s = ae6Var6;
                                                ae6Var6.x.setStrokeWidth(gl.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (ae6Var5.c() || this.s.d())) {
                                            ae6 ae6Var7 = this.s;
                                            f22 = 9.0f;
                                            ae6Var7.b = -1L;
                                            ae6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, yc2Var.D2 + i37, gl.M(36.0f) + M30);
                                            float a3 = yc2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            yc2Var.L2[0] = 0;
                                            yc2Var.A0(0);
                                            yc2Var.J2[0].setBounds(i37, M30, yc2Var.D2 + i37, gl.M(36.0f) + M30);
                                            yc2Var.J2[0].draw(canvas2);
                                            ae6Var = this.s;
                                            if (ae6Var != null || ae6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                yc2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, gl.M(f23), gl.M(f23), etb.Y1);
                                            b4 = yc2Var.y2;
                                            if (b4 != 0) {
                                                int M31 = ((yc2Var.C2 + yc2Var.B2) + i37) - gl.M(15.0f);
                                                int M32 = gl.M(11.5f) + M30;
                                                int M33 = gl.M(f22);
                                                int M34 = gl.M(13.0f);
                                                if (drawable4 != null) {
                                                    drawable4.setBounds(M31, M32, M33 + M31, M34 + M32);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            } else if (b4 == 16) {
                                                if (this.u == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.u = paint4;
                                                    paint4.setStyle(Paint.Style.STROKE);
                                                    this.u.setStrokeCap(Paint.Cap.ROUND);
                                                    this.u.setStrokeJoin(Paint.Join.ROUND);
                                                }
                                                this.u.setColor(etb.M2.getColor());
                                                this.u.setStrokeWidth(gl.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - gl.M(11.0f), rectF8.top + gl.M(f23));
                                                this.t.lineTo(rectF8.right - gl.M(f23), rectF8.top + gl.M(f23));
                                                this.t.lineTo(rectF8.right - gl.M(f23), rectF8.top + gl.M(11.0f));
                                                this.t.moveTo(rectF8.right - gl.O(11.66f), rectF8.top + gl.M(11.66f));
                                                this.t.lineTo(rectF8.right - gl.M(f23), rectF8.top + gl.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (yc2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(yc2Var.B2 + i37, gl.M(10.5f) + M30);
                                                mua.g(canvas2, yc2Var.r2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, yc2Var.D2 + i37, gl.M(36.0f) + M30);
                                        float a32 = yc2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        yc2Var.L2[0] = 0;
                                        yc2Var.A0(0);
                                        yc2Var.J2[0].setBounds(i37, M30, yc2Var.D2 + i37, gl.M(36.0f) + M30);
                                        yc2Var.J2[0].draw(canvas2);
                                        ae6Var = this.s;
                                        if (ae6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, gl.M(f23), gl.M(f23), etb.Y1);
                                        b4 = yc2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (yc2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (fd2Var2 != null && fd2Var2.t1) {
                                i10 = (int) nf4.A(f8, fd2Var2.L1, (i10 != i29 ? gl.M(2.0f) : i8) + fd2Var2.q1 + gl.M(6.0f), i10);
                            }
                        }
                        i12 = i7;
                        f9 = 4.0f;
                        f10 = f6;
                        f11 = 2.0f;
                        f12 = 0.0f;
                        f13 = 6.0f;
                        i13 = i29;
                        imageReceiver = imageReceiver4;
                        i14 = i5;
                        if (yc2Var.Q5.O3()) {
                        }
                        if (yc2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (yc2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (yc2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = yc2Var.M1;
                        if (b3 != 4) {
                        }
                        yc2Var.M3 = (int) (mlVar.L0 + gl.M(8.0f));
                        int M172 = (int) (mlVar.M0 + gl.M(8.0f));
                        yc2Var.N3 = M172;
                        RadialProgress2 radialProgress222 = yc2Var.R0;
                        int i362 = yc2Var.M3;
                        radialProgress222.p(i362, M172, gl.M(24.0f) + i362, gl.M(24.0f) + yc2Var.N3);
                        Paint c22 = yc2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (yc2Var.q2 != null) {
                            if (yc2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (yc2Var.U1) {
                            }
                            yc2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        yc2Var.C1(canvas2, yc2Var.o8.h());
                        int i372 = i12;
                        yc2Var.P.b(canvas2, yc2Var.hb, i372, yc2Var.dc);
                        yc2Var.Q.b(canvas2, yc2Var.hb, i372, yc2Var.dc);
                        if (yc2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    V1 = yc2Var.q0 - gl.M(2.0f);
                    i2 = yc2Var.p0;
                    M3 = gl.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = yc2Var.W1;
            if (fd2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            uf9Var = yc2Var.o8;
            if (uf9Var == null) {
            }
            etb.Y2.setColor(uf9Var.a(yc2Var.Q5, yc2Var.wa, yc2Var.xa, yc2Var.dc, 3));
            uf9 uf9Var32 = yc2Var.o8;
            byte b72 = yc2Var.y2;
            uf9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (yc2Var.Q5.q4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            sc2 sc2Var6 = yc2Var.fb;
            if (sc2Var6 == null) {
            }
            if (yc2Var.U1) {
            }
            f4 = f;
            i5 = i3;
            i6 = V1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (yc2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (yc2Var.g2 == null) {
            }
            if (!yc2Var.T1) {
            }
            i9 = nm9.v(4.0f, yc2Var.Q5.V5(fd2Var2), i9);
            i10 = nm9.v(4.0f, yc2Var.Q5.V5(fd2Var2), i10);
            int i292 = i9;
            if (yc2Var.O1) {
                if (yc2Var.x1) {
                }
            }
            i12 = i7;
            f9 = 4.0f;
            f10 = f6;
            f11 = 2.0f;
            f12 = 0.0f;
            f13 = 6.0f;
            i13 = i292;
            imageReceiver = imageReceiver4;
            i14 = i5;
            if (yc2Var.Q5.O3()) {
            }
            if (yc2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (yc2Var.p2 != null) {
            }
            int i3522 = i11;
            if (yc2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = yc2Var.M1;
            if (b3 != 4) {
            }
            yc2Var.M3 = (int) (mlVar.L0 + gl.M(8.0f));
            int M1722 = (int) (mlVar.M0 + gl.M(8.0f));
            yc2Var.N3 = M1722;
            RadialProgress2 radialProgress2222 = yc2Var.R0;
            int i3622 = yc2Var.M3;
            radialProgress2222.p(i3622, M1722, gl.M(24.0f) + i3622, gl.M(24.0f) + yc2Var.N3);
            Paint c222 = yc2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (yc2Var.q2 != null) {
            }
            yc2Var.C1(canvas2, yc2Var.o8.h());
            int i3722 = i12;
            yc2Var.P.b(canvas2, yc2Var.hb, i3722, yc2Var.dc);
            yc2Var.Q.b(canvas2, yc2Var.hb, i3722, yc2Var.dc);
            if (yc2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
