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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class td2 {
    public final qd2 a;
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
    public em7 q;
    public int r;
    public lf6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public z51 w;
    public kg0 x;

    public td2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0ce9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0e43  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0e81  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0f1d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0fd3  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x126c  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x130a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x130f  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x136f  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x1458  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x1474  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x139b  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x130c  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0cda  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0aa0  */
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
        int W1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        ai9 ai9Var;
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
        xd2 xd2Var;
        int i15;
        RectF rectF2;
        int i16;
        am amVar;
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
        lf6 lf6Var;
        float f23;
        byte b4;
        int M4;
        Drawable a2;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ay ayVar;
        k97 k97Var;
        ai9 ai9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float v;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        ay ayVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        qd2 qd2Var = this.a;
        RadialProgress2 radialProgress2 = qd2Var.P0;
        ImageReceiver imageReceiver4 = qd2Var.U0;
        RectF rectF4 = qd2Var.L2;
        RectF rectF5 = qd2Var.e4;
        xd2 xd2Var2 = qd2Var.xb;
        am amVar2 = qd2Var.T0;
        if (qd2Var.S5.r4() || qd2Var.S5.G4() || qd2Var.Q1 || qd2Var.S1 || qd2Var.T1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((qd2Var.getBackgroundDrawableRight() + (xd2Var2 != null ? xd2Var2.i0 : 0.0f)) - ul.M(10 + ((!qd2Var.S5.P3() || qd2Var.E6 || qd2Var.J) ? 0 : 6))) - qd2Var.getExtraTextX();
            if (qd2Var.S1) {
                W1 = ul.M(14.0f) + qd2Var.jb;
                M2 = qd2Var.o0 - ul.M(10.0f);
            } else {
                if (qd2Var.T1) {
                    W1 = qd2Var.jb + ul.M(14.0f);
                    i2 = qd2Var.o0;
                    M3 = ul.M(1.0f);
                } else {
                    if (!qd2Var.S5.r4()) {
                        if (qd2Var.S5.P3()) {
                            i = qd2Var.getExtraTextX() + ul.M(12.0f) + qd2Var.P6;
                            f2 = 1.0f;
                            if (qd2Var.S5.D == 19) {
                                i -= Math.max(0, (ul.M(14.0f) + (Math.max(qd2Var.Z7, qd2Var.b8) + i)) - ul.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = qd2Var.E6;
                            int i22 = qd2Var.P6;
                            if (z6) {
                                M = ul.M(12.0f) + i22;
                                extraTextX = qd2Var.getExtraTextX();
                            } else {
                                M = ul.M(qd2Var.J ? 12.0f : 18.0f) + i22;
                                extraTextX = qd2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + xd2Var2.h0)) - ul.M(1.33f);
                        int i23 = qd2Var.p0;
                        W1 = xd2Var2.s2 ? ul.W1(xd2Var2.L1, xd2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = qd2Var.V1;
                        if (xd2Var2 == null && xd2Var2.J1) {
                            i4 = M2;
                            i24 = ul.W1(xd2Var2.L1, xd2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        ai9Var = qd2Var.q8;
                        if (ai9Var == null) {
                            ai9Var = new ai9(qd2Var);
                            qd2Var.q8 = ai9Var;
                        }
                        svb.Y2.setColor(ai9Var.a(qd2Var.S5, qd2Var.ya, qd2Var.za, qd2Var.fc, 3));
                        ai9 ai9Var3 = qd2Var.q8;
                        byte b7 = qd2Var.x2;
                        ai9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (qd2Var.S5.r4() || qd2Var.w1) ? false : true;
                        boolean z8 = !(!z7 || !qd2Var.t2 || (b = qd2Var.x2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = qd2Var.x2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!qd2Var.t2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || qd2Var.w1 || b == 26);
                        kd2 kd2Var = qd2Var.hb;
                        z = kd2Var == null && kd2Var.n1(qd2Var, 2);
                        if (!qd2Var.T1 || qd2Var.S5.w3() || qd2Var.S5.G4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = W1;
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
                                this.w = new z51(qd2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (qd2Var.t2 ? ul.M(42.0f) : 0)) / f36) + W1);
                            RectF rectF6 = ul.P;
                            rectF6.set(f3, W1 - ul.M(6.0f), i4 + i3, W1 + i25 + (qd2Var.t2 ? ul.M(42.0f) : 0));
                            qd2Var.q8.o(z);
                            float floor = (float) Math.floor(fma.T0 / (qd2Var.S5.r4() ? f36 : 3.0f));
                            ai9 ai9Var4 = qd2Var.q8;
                            if (z8) {
                                boolean z10 = xd2Var2.t1;
                                boolean z11 = qd2Var.w1;
                                if (z10) {
                                    f34 = xd2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = ul.M(18.0f) + amVar2.O0;
                                StaticLayout staticLayout = qd2Var.f2;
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
                            ai9Var4.j(f33);
                            i6 = W1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            ai9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = qd2Var.q8.x;
                            kg0 kg0Var = this.x;
                            if (kg0Var == null) {
                                qd2Var.gb = i26;
                                kg0 Y = svb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(qd2Var);
                                svb.F1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(qd2Var);
                            } else if (qd2Var.gb != i26) {
                                qd2Var.gb = i26;
                                svb.H1(kg0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            qd2Var.q8.f(canvas, rectF6, f);
                            b2 = 1;
                            qd2Var.q8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (qd2Var.N1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - ul.M(17.0f);
                            if (qd2Var.w1) {
                                amVar2.L0 = ((i7 + i5) - amVar2.N0) - ul.M(6.0f);
                                amVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                amVar2.L0 = (qd2Var.T1 ? -ul.M(6.3f) : ul.M(f6)) + i7;
                                i9 = i6;
                                amVar2.M0 = i9;
                            }
                            if (xd2Var2 == null || !xd2Var2.t1) {
                                f30 = 2.0f;
                                if (!qd2Var.w1 && (b6 = qd2Var.L1) != 7 && b6 != b2) {
                                    amVar2.l0(M6);
                                }
                            } else {
                                if (!qd2Var.w1 && qd2Var.L1 != b2) {
                                    amVar2.l0((int) ul.T1(xd2Var2.p1, M6, xd2Var2.L1));
                                }
                                amVar2.L0 = ul.T1(xd2Var2.r1, amVar2.r(), xd2Var2.L1) - (amVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                amVar2.M0 = ul.T1(xd2Var2.s1, amVar2.s(), xd2Var2.L1) - (amVar2.O0 / 2.0f);
                            }
                            if (!qd2Var.w1 && qd2Var.x1) {
                                int M7 = ul.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int y = (int) iq1.y(amVar2.N0, f39, f40, amVar2.L0);
                                qd2Var.M3 = y;
                                int y2 = (int) iq1.y(amVar2.O0, f39, f40, amVar2.M0);
                                qd2Var.N3 = y2;
                                radialProgress2.p(y, y2, y + M7, y2 + M7);
                            }
                            if (qd2Var.Nb && MediaController.z().H(qd2Var.S5) && (ayVar2 = MediaController.z().M0) != null && ayVar2.d && canvas2.isHardwareAccelerated()) {
                                qd2Var.zb = true;
                                qd2Var.U9 = true;
                            } else {
                                kd2 kd2Var2 = qd2Var.hb;
                                if (kd2Var2 == null || kd2Var2.I1() == null || !qd2Var.hb.I1().g(qd2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        amVar2.setAlpha(f4);
                                        if (qd2Var.w()) {
                                            qd2Var.zb = amVar2.g(canvas2);
                                        } else {
                                            qd2Var.zb = true;
                                        }
                                        if (qd2Var.S5.u2()) {
                                            imageReceiver4.setAlpha(f4);
                                            qd2Var.M0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        amVar2.setAlpha(1.0f);
                                    } else {
                                        if (qd2Var.w()) {
                                            qd2Var.zb = amVar2.g(canvas2);
                                        } else {
                                            qd2Var.zb = true;
                                        }
                                        if (qd2Var.S5.u2()) {
                                            qd2Var.M0(canvas2);
                                        }
                                    }
                                    i10 = (int) (amVar2.O0 + ul.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (amVar2.O0 + ul.M(6.0f) + i9);
                        }
                        if (qd2Var.f2 == null) {
                            if (qd2Var.g2 != null) {
                                i10 += ul.M(f7);
                            }
                            int M8 = i10 - ul.M(f7);
                            int alpha = svb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                svb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(qd2Var.c2) > f8) {
                                f29 = ((i5 - ul.M(qd2Var.T1 ? 0.0f : 20.0f)) - qd2Var.e2) - qd2Var.c2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (qd2Var.T1 ? i8 : ul.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - ul.M(f8));
                            qd2Var.f2.draw(canvas2);
                            canvas2.restore();
                            if (qd2Var.g2 != null) {
                                float M10 = M9 + qd2Var.d2 + ul.M(12.0f);
                                qd2Var.j2 = M10;
                                qd2Var.k2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - ul.M(6.0f), qd2Var.k2 - ul.M(2.0f), qd2Var.j2 + qd2Var.h2 + ul.M(6.0f), qd2Var.k2 + qd2Var.i2 + ul.M(2.0f));
                                z51 z51Var = qd2Var.m2;
                                if (z51Var == null) {
                                    z51Var = new z51(qd2Var);
                                    qd2Var.m2 = z51Var;
                                }
                                float a3 = z51Var.a(0.1f);
                                int i27 = a3 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a3, a3, rectF5.centerX(), rectF5.centerY());
                                }
                                svb.M2.setColor(svb.Y2.getColor());
                                int alpha2 = svb.M2.getAlpha();
                                svb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), svb.M2);
                                svb.M2.setAlpha(alpha2);
                                svb.c3.setColor(svb.Y2.getColor());
                                svb.c3.setAlpha(svb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(qd2Var.j2, qd2Var.k2);
                                qd2Var.g2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = qd2Var.f2.getLineBottom(r2.getLineCount() - 1) + i20;
                            svb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!qd2Var.S1 || qd2Var.T1) && qd2Var.S5.X5(xd2Var2) != 0) {
                            i9 = to9.w(4.0f, qd2Var.S5.X5(xd2Var2), i9);
                            i10 = to9.w(4.0f, qd2Var.S5.X5(xd2Var2), i10);
                        }
                        int i29 = i9;
                        if (qd2Var.N1 && z8) {
                            if (qd2Var.w1) {
                                float f42 = (xd2Var2 == null || !xd2Var2.t1) ? 1.0f : xd2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((ul.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - ul.M(17.0f);
                                f9 = 4.0f;
                                if (qd2Var.w1 || qd2Var.x2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = ul.Q;
                                    int M12 = ul.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, to9.w(f43, i7, M11), ((int) amVar2.O0) + i10);
                                    RectF rectF7 = ul.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = qd2Var.g4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (amVar2.n() != null) {
                                                int[] b8 = tre.b(amVar2.n(), svb.j1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = qd2Var.g4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = qd2Var.g4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = qd2Var.X9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            qd2Var.X9 = new Path();
                                        }
                                        qd2Var.X9.addRoundRect(rectF7, ul.M(4.0f), ul.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(qd2Var.X9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((qd2Var.C2 - amVar2.N0) - ul.M(f10)) - (xd2Var2 == null ? 0.0f : qd2Var.S5.P3() ? xd2Var2.h0 : -xd2Var2.i0)) / 2.0f;
                                }
                                if (qd2Var.z2 != 0) {
                                    float M13 = ul.M(f10) + i12;
                                    amVar2.L0 = iq1.y(this.r, amVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    amVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, amVar2.x());
                                    svb.M2.setColor(qo2.o(qd2Var.z2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, ul.M(4.0f), ul.M(4.0f), svb.M2);
                                } else {
                                    amVar2.L0 = f26 + f5 + ul.M(f10);
                                    amVar2.M0 = i10;
                                }
                                if (qd2Var.x2 != 17) {
                                    if (xd2Var2 != null && xd2Var2.t1) {
                                        if (!qd2Var.w1 && qd2Var.L1 != 1) {
                                            amVar2.l0((int) ul.T1(xd2Var2.p1, M11, xd2Var2.L1));
                                        }
                                        amVar2.L0 = ul.T1(xd2Var2.r1, amVar2.r(), xd2Var2.L1) - (amVar2.N0 / 2.0f);
                                        amVar2.M0 = ul.T1(xd2Var2.s1, amVar2.s(), xd2Var2.L1) - (amVar2.O0 / 2.0f);
                                    } else if (!qd2Var.w1 && qd2Var.L1 != 1) {
                                        amVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(amVar2.L0, amVar2.M0, amVar2.w(), amVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        svb.M2.setShader(null);
                                        svb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            svb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = bf0.d(bf0.c(ul.s1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        svb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            svb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        em7 em7Var = new em7(this.j, this.l, this.m, this.n);
                                        this.q = em7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            amVar2.W(em7Var.h);
                                        }
                                        if (!amVar2.D()) {
                                            em7 em7Var2 = this.q;
                                            em7Var2.U = ul.M(4.0f);
                                            em7Var2.h();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    em7 em7Var3 = this.q;
                                    if (em7Var3 != null) {
                                        em7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (qd2Var.z2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(amVar2.L0, amVar2.M0, amVar2.w(), amVar2.x(), svb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, ul.M(4.0f), ul.M(4.0f), svb.M2);
                                    }
                                    svb.M2.setShader(null);
                                    svb.M2.setAlpha(yt7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (qd2Var.N1 && qd2Var.t2 && qd2Var.x2 != 9) {
                                    if (qd2Var.x1) {
                                        int M14 = ul.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int y3 = (int) iq1.y(amVar2.N0, f45, 2.0f, amVar2.L0);
                                        qd2Var.M3 = y3;
                                        int y4 = (int) iq1.y(amVar2.O0, f45, 2.0f, amVar2.M0);
                                        qd2Var.N3 = y4;
                                        radialProgress2.p(y3, y4, y3 + M14, M14 + y4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    kd2 kd2Var3 = qd2Var.hb;
                                    if (kd2Var3 != null && kd2Var3.I1() != null && qd2Var.hb.I1().g(qd2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        amVar2.setAlpha(f4);
                                        if (qd2Var.w()) {
                                            qd2Var.zb = amVar2.g(canvas2);
                                        } else {
                                            qd2Var.zb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (qd2Var.S5.u2()) {
                                            imageReceiver.setAlpha(f4);
                                            qd2Var.M0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        amVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (qd2Var.w()) {
                                            qd2Var.zb = amVar2.g(canvas2);
                                        } else {
                                            qd2Var.zb = true;
                                        }
                                        if (qd2Var.S5.u2()) {
                                            qd2Var.M0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (xd2Var2 == null || !xd2Var2.h) {
                                    f13 = 6.0f;
                                    v = to9.v(amVar2.O0, ul.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    v = to9.v(xd2Var2.q0, ul.M(6.0f), f27, i19);
                                }
                                i10 = (int) v;
                                if (qd2Var.S5.P3()) {
                                    TextPaint textPaint = svb.Y2;
                                    int i30 = svb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(qo2.o(qd2Var.Z1(i30), i31));
                                    svb.Z2.setColor(qo2.o(qd2Var.Z1(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = svb.Y2;
                                    int i32 = svb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(qo2.o(qd2Var.Z1(i32), i33));
                                    svb.Z2.setColor(qo2.o(qd2Var.Z1(i32), i33));
                                }
                                if (qd2Var.n2 != null) {
                                    if (i10 != i13) {
                                        i10 += ul.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - ul.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(ul.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - ul.M(20.0f)) - this.f) - this.g : 0), (i10 - ul.M(3.0f)) + (!xd2Var2.s2 ? (-xd2Var2.k0) + xd2Var2.j0 : f12));
                                    TextPaint paint = qd2Var.n2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    qd2Var.n2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += qd2Var.n2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += ul.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - ul.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(ul.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - ul.M(20.0f)) - this.d) - this.e : 0), (i10 - ul.M(3.0f)) + (!xd2Var2.s2 ? (-xd2Var2.k0) + xd2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (qd2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += ul.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - ul.M(1.0f);
                                    }
                                    qd2Var.X1 = i34 - ul.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(ul.M(f10) + i12 + (Math.abs(qd2Var.b2) > 1 ? ((i14 - ul.M(20.0f)) - qd2Var.a2) - qd2Var.b2 : 0), qd2Var.X1 + (!xd2Var2.s2 ? (-xd2Var2.k0) + xd2Var2.j0 : f12));
                                    if (qd2Var.x0 == -10 && qd2Var.w4.g(canvas2)) {
                                        qd2Var.invalidate();
                                    }
                                    qd2Var.n1(canvas2, -2);
                                    kd2 kd2Var4 = qd2Var.hb;
                                    if (kd2Var4 != null && kd2Var4.k2() != null && qd2Var.getDelegate().k2().y(qd2Var.S5)) {
                                        qd2Var.hb.k2().X(qd2Var.S5.P3(), qd2Var.o2, canvas2);
                                    }
                                    TextPaint paint3 = qd2Var.o2.getPaint();
                                    if (z3 && (k97Var = qd2Var.S5) != null && !k97Var.P3() && (ai9Var2 = qd2Var.q8) != null) {
                                        paint3.linkColor = ai9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    qd2Var.o2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = qd2Var.o2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    xd2Var = xd2Var2;
                                    amVar = amVar2;
                                    um.drawAnimatedEmojis(canvas2, staticLayout2, qd2Var.Ra, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, qd2Var.K1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = qd2Var.Z1(qd2Var.S5.P3() ? svb.Yc : svb.Xc);
                                    i10 = qd2Var.o2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    xd2Var = xd2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    amVar = amVar2;
                                }
                                int i35 = i11;
                                if (qd2Var.N1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += ul.M(f14);
                                    }
                                    int M15 = i15 - ul.M(17.0f);
                                    if (qd2Var.w1) {
                                        amVar.L0 = ((i12 + i15) - amVar.N0) - ul.M(f13);
                                        amVar.M0 = i35;
                                    } else {
                                        amVar.L0 = i12 + (qd2Var.T1 ? -ul.M(6.3f) : ul.M(f10));
                                        amVar.M0 = i10;
                                    }
                                    if (xd2Var != null && xd2Var.t1) {
                                        if (!qd2Var.w1 && qd2Var.L1 != 1) {
                                            amVar.l0((int) ul.T1(xd2Var.p1, M15, xd2Var.L1));
                                        }
                                        amVar.L0 = ul.T1(xd2Var.r1, amVar.r(), xd2Var.L1) - (amVar.N0 / f14);
                                        amVar.M0 = ul.T1(xd2Var.s1, amVar.s(), xd2Var.L1) - (amVar.O0 / f14);
                                    } else if (!qd2Var.w1 && (b5 = qd2Var.L1) != 7 && b5 != 1) {
                                        amVar.l0(M15);
                                    }
                                    if (qd2Var.w1 || !qd2Var.x1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = ul.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int y5 = (int) iq1.y(amVar.N0, f46, f16, amVar.L0);
                                        qd2Var.M3 = y5;
                                        int y6 = (int) iq1.y(amVar.O0, f46, f16, amVar.M0);
                                        qd2Var.N3 = y6;
                                        radialProgress2.p(y5, y6, y5 + M16, M16 + y6);
                                    }
                                    if (qd2Var.Nb && MediaController.z().H(qd2Var.S5) && (ayVar = MediaController.z().M0) != null && ayVar.d && canvas2.isHardwareAccelerated()) {
                                        qd2Var.zb = true;
                                        qd2Var.U9 = true;
                                    } else {
                                        kd2 kd2Var5 = qd2Var.hb;
                                        if (kd2Var5 == null || kd2Var5.I1() == null || !qd2Var.hb.I1().g(qd2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                amVar.setAlpha(f15);
                                                if (qd2Var.w()) {
                                                    qd2Var.zb = amVar.g(canvas2);
                                                } else {
                                                    qd2Var.zb = true;
                                                }
                                                if (qd2Var.S5.u2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    qd2Var.M0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                amVar.setAlpha(f24);
                                            } else {
                                                if (qd2Var.w()) {
                                                    qd2Var.zb = amVar.g(canvas2);
                                                } else {
                                                    qd2Var.zb = true;
                                                }
                                                if (qd2Var.S5.u2()) {
                                                    qd2Var.M0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = qd2Var.L1;
                                if (b3 != 4 || b3 == 2) {
                                    qd2Var.O3 = (int) (amVar.L0 + ul.M(8.0f));
                                    int M17 = (int) (amVar.M0 + ul.M(8.0f));
                                    qd2Var.P3 = M17;
                                    RadialProgress2 radialProgress22 = qd2Var.Q0;
                                    int i36 = qd2Var.O3;
                                    radialProgress22.p(i36, M17, ul.M(24.0f) + i36, ul.M(24.0f) + qd2Var.P3);
                                }
                                Paint b22 = qd2Var.b2("paintChatTimeBackground");
                                if (this.h == null && amVar.R0) {
                                    int M18 = (int) (((amVar.L0 + amVar.N0) - ul.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((amVar.M0 + amVar.O0) - ul.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - ul.M(f9), M19 - ul.M(1.5f), ul.M(f9) + this.c + M18, ul.M(14.5f) + M19);
                                    int alpha6 = b22.getAlpha();
                                    b22.setAlpha((int) (alpha6 * qd2Var.n4));
                                    svb.J2.setAlpha((int) (qd2Var.n4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, ul.M(f9), ul.M(f9), b22);
                                    b22.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    svb.J2.setAlpha(yt7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (qd2Var.p2 != null && ((!(z5 = qd2Var.N1) || amVar.R0) && qd2Var.z2 == 0)) {
                                    if (qd2Var.S1 && !qd2Var.T1 && qd2Var.L1 != 8) {
                                        i17 = (int) (((amVar.L0 + amVar.N0) - ul.M(f17)) - qd2Var.Y1);
                                        i10 = (int) ((amVar.M0 + amVar.O0) - ul.M(f19));
                                        rectF3.set(i17 - ul.M(f9), i10 - ul.M(f20), ul.M(f9) + qd2Var.Y1 + i17, ul.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, ul.M(f9), ul.M(f9), qd2Var.b2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (amVar.L0 + ul.M(8.5f));
                                        i10 = (int) (amVar.M0 + ul.M(f13));
                                        rectF3.set(M20 - ul.M(f9), i10 - ul.M(f20), ul.M(f9) + qd2Var.Y1 + M20, ul.M(qd2Var.L1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, ul.M(f9), ul.M(f9), b22);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (qd2Var.T1) {
                                        if (qd2Var.N1) {
                                            svb.L2.setColor(qd2Var.Z1(svb.Ad));
                                        } else if (qd2Var.S5.P3()) {
                                            svb.L2.setColor(qd2Var.Z1(svb.Wc));
                                        } else {
                                            svb.L2.setColor(qd2Var.Z1(svb.Vc));
                                        }
                                    }
                                    qd2Var.p2.draw(canvas2);
                                    canvas2.restore();
                                }
                                qd2Var.B1(canvas2, qd2Var.q8.h());
                                int i37 = i12;
                                qd2Var.O.b(canvas2, qd2Var.jb, i37, qd2Var.fc);
                                qd2Var.P.b(canvas2, qd2Var.jb, i37, qd2Var.fc);
                                if (qd2Var.t2) {
                                    if (qd2Var.S5.P3()) {
                                        int Z1 = qd2Var.Z1(svb.Ob);
                                        if (qd2Var.o8 == null) {
                                            if (qd2Var.x2 == 27) {
                                                a2 = qd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                qd2Var.o8 = a2;
                                            } else {
                                                a2 = qd2Var.a2("drawableMsgOutInstant");
                                                qd2Var.o8 = a2;
                                            }
                                            qd2Var.n8 = Z1;
                                            a2.setColorFilter(new PorterDuffColorFilter(Z1, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (qd2Var.n8 != Z1) {
                                            Drawable drawable2 = qd2Var.o8;
                                            qd2Var.n8 = Z1;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(Z1, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = qd2Var.o8;
                                        svb.M2.setColor(Z1);
                                        svb.Y1.setColor(svb.r1(0.1f, Z1));
                                        lf6 lf6Var2 = this.s;
                                        if (lf6Var2 != null) {
                                            lf6Var2.g(svb.r1(0.1f, Z1), svb.r1(0.3f, Z1), svb.r1(0.3f, Z1), svb.r1(1.2f, Z1));
                                        }
                                    } else {
                                        int Z12 = qd2Var.Z1(svb.Bd);
                                        if (qd2Var.q8 != null && !qd2Var.S5.G4()) {
                                            Z12 = qd2Var.q8.h();
                                        }
                                        if (qd2Var.o8 == null) {
                                            byte b9 = qd2Var.x2;
                                            if (b9 == 16) {
                                                mutate = qd2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                qd2Var.o8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = qd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                qd2Var.o8 = mutate;
                                            } else {
                                                mutate = qd2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                qd2Var.o8 = mutate;
                                            }
                                            qd2Var.n8 = Z12;
                                            mutate.setColorFilter(new PorterDuffColorFilter(Z12, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (qd2Var.n8 != Z12) {
                                            Drawable drawable3 = qd2Var.o8;
                                            qd2Var.n8 = Z12;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(Z12, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = qd2Var.o8;
                                        svb.M2.setColor(Z12);
                                        svb.Y1.setColor(svb.r1(0.1f, Z12));
                                        lf6 lf6Var3 = this.s;
                                        if (lf6Var3 != null) {
                                            lf6Var3.g(svb.r1(0.1f, Z12), svb.r1(0.3f, Z12), svb.r1(0.3f, Z12), svb.r1(1.2f, Z12));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = ul.M(14.0f) + i13 + i25;
                                        int alpha7 = svb.M2.getAlpha();
                                        svb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(ul.M(f10) + i37, ul.M(f18) + r3, (i37 + i15) - ul.M(7.0f), Math.max(1, ul.M(0.66f)) + ul.M(f18) + r3, svb.M2);
                                        canvas2 = canvas;
                                        svb.M2.setAlpha(alpha7);
                                        byte b10 = qd2Var.x2;
                                        float M22 = ul.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + qd2Var.r2;
                                        float y7 = iq1.y(i15, M22, f18, f5);
                                        byte b11 = qd2Var.x2;
                                        if (b11 == 0) {
                                            float M23 = ul.M(1.0f) + M21;
                                            int M24 = ul.M(9.0f);
                                            int M25 = ul.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) y7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = ul.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) y7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = ul.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                y7 -= ul.M(11.0f);
                                                float M26 = M22 + y7 + ul.M(f9);
                                                float M27 = M21 - ul.M(2.0f);
                                                int M28 = ul.M(18.0f);
                                                int M29 = ul.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (qd2Var.q2 != null) {
                                                canvas2.save();
                                                canvas2.translate(y7 - qd2Var.s2, M21);
                                                qd2Var.q2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        y7 += M4;
                                        if (qd2Var.q2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (qd2Var.S5.G4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = ul.M(f10) + i44;
                                        lf6 lf6Var4 = this.s;
                                        if (lf6Var4 != null && !z2 && !lf6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        lf6 lf6Var5 = this.s;
                                        if (lf6Var5 == null) {
                                            if (z2) {
                                                lf6 lf6Var6 = new lf6();
                                                this.s = lf6Var6;
                                                lf6Var6.x.setStrokeWidth(ul.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (lf6Var5.c() || this.s.d())) {
                                            lf6 lf6Var7 = this.s;
                                            f22 = 9.0f;
                                            lf6Var7.b = -1L;
                                            lf6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, qd2Var.C2 + i37, ul.M(36.0f) + M30);
                                            float a4 = qd2Var.G2.a(0.02f);
                                            z4 = a4 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a4, a4, rectF8.centerX(), rectF8.centerY());
                                            }
                                            qd2Var.K2[0] = 0;
                                            qd2Var.A0(0);
                                            qd2Var.I2[0].setBounds(i37, M30, qd2Var.C2 + i37, ul.M(36.0f) + M30);
                                            qd2Var.I2[0].draw(canvas2);
                                            lf6Var = this.s;
                                            if (lf6Var != null || lf6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                qd2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, ul.M(f23), ul.M(f23), svb.Y1);
                                            b4 = qd2Var.x2;
                                            if (b4 != 0) {
                                                int M31 = ((qd2Var.B2 + qd2Var.A2) + i37) - ul.M(15.0f);
                                                int M32 = ul.M(11.5f) + M30;
                                                int M33 = ul.M(f22);
                                                int M34 = ul.M(13.0f);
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
                                                this.u.setColor(svb.M2.getColor());
                                                this.u.setStrokeWidth(ul.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - ul.M(11.0f), rectF8.top + ul.M(f23));
                                                this.t.lineTo(rectF8.right - ul.M(f23), rectF8.top + ul.M(f23));
                                                this.t.lineTo(rectF8.right - ul.M(f23), rectF8.top + ul.M(11.0f));
                                                this.t.moveTo(rectF8.right - ul.O(11.66f), rectF8.top + ul.M(11.66f));
                                                this.t.lineTo(rectF8.right - ul.M(f23), rectF8.top + ul.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (qd2Var.q2 != null) {
                                                canvas2.save();
                                                canvas2.translate(qd2Var.A2 + i37, ul.M(10.5f) + M30);
                                                qd2Var.q2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, qd2Var.C2 + i37, ul.M(36.0f) + M30);
                                        float a42 = qd2Var.G2.a(0.02f);
                                        if (a42 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        qd2Var.K2[0] = 0;
                                        qd2Var.A0(0);
                                        qd2Var.I2[0].setBounds(i37, M30, qd2Var.C2 + i37, ul.M(36.0f) + M30);
                                        qd2Var.I2[0].draw(canvas2);
                                        lf6Var = this.s;
                                        if (lf6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, ul.M(f23), ul.M(f23), svb.Y1);
                                        b4 = qd2Var.x2;
                                        if (b4 != 0) {
                                        }
                                        if (qd2Var.q2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (xd2Var2 != null && xd2Var2.t1) {
                                i10 = (int) xg4.A(f8, xd2Var2.L1, (i10 != i29 ? ul.M(2.0f) : i8) + xd2Var2.q1 + ul.M(6.0f), i10);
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
                        if (qd2Var.S5.P3()) {
                        }
                        if (qd2Var.n2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (qd2Var.o2 != null) {
                        }
                        int i352 = i11;
                        if (qd2Var.N1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = qd2Var.L1;
                        if (b3 != 4) {
                        }
                        qd2Var.O3 = (int) (amVar.L0 + ul.M(8.0f));
                        int M172 = (int) (amVar.M0 + ul.M(8.0f));
                        qd2Var.P3 = M172;
                        RadialProgress2 radialProgress222 = qd2Var.Q0;
                        int i362 = qd2Var.O3;
                        radialProgress222.p(i362, M172, ul.M(24.0f) + i362, ul.M(24.0f) + qd2Var.P3);
                        Paint b222 = qd2Var.b2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (qd2Var.p2 != null) {
                            if (qd2Var.S1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (qd2Var.T1) {
                            }
                            qd2Var.p2.draw(canvas2);
                            canvas2.restore();
                        }
                        qd2Var.B1(canvas2, qd2Var.q8.h());
                        int i372 = i12;
                        qd2Var.O.b(canvas2, qd2Var.jb, i372, qd2Var.fc);
                        qd2Var.P.b(canvas2, qd2Var.jb, i372, qd2Var.fc);
                        if (qd2Var.t2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    W1 = qd2Var.p0 - ul.M(2.0f);
                    i2 = qd2Var.o0;
                    M3 = ul.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = qd2Var.V1;
            if (xd2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            ai9Var = qd2Var.q8;
            if (ai9Var == null) {
            }
            svb.Y2.setColor(ai9Var.a(qd2Var.S5, qd2Var.ya, qd2Var.za, qd2Var.fc, 3));
            ai9 ai9Var32 = qd2Var.q8;
            byte b72 = qd2Var.x2;
            ai9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (qd2Var.S5.r4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            kd2 kd2Var6 = qd2Var.hb;
            if (kd2Var6 == null) {
            }
            if (qd2Var.T1) {
            }
            f4 = f;
            i5 = i3;
            i6 = W1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (qd2Var.N1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (qd2Var.f2 == null) {
            }
            if (!qd2Var.S1) {
            }
            i9 = to9.w(4.0f, qd2Var.S5.X5(xd2Var2), i9);
            i10 = to9.w(4.0f, qd2Var.S5.X5(xd2Var2), i10);
            int i292 = i9;
            if (qd2Var.N1) {
                if (qd2Var.w1) {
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
            if (qd2Var.S5.P3()) {
            }
            if (qd2Var.n2 != null) {
            }
            if (this.i != null) {
            }
            if (qd2Var.o2 != null) {
            }
            int i3522 = i11;
            if (qd2Var.N1) {
            }
            f15 = f;
            f16 = f14;
            b3 = qd2Var.L1;
            if (b3 != 4) {
            }
            qd2Var.O3 = (int) (amVar.L0 + ul.M(8.0f));
            int M1722 = (int) (amVar.M0 + ul.M(8.0f));
            qd2Var.P3 = M1722;
            RadialProgress2 radialProgress2222 = qd2Var.Q0;
            int i3622 = qd2Var.O3;
            radialProgress2222.p(i3622, M1722, ul.M(24.0f) + i3622, ul.M(24.0f) + qd2Var.P3);
            Paint b2222 = qd2Var.b2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (qd2Var.p2 != null) {
            }
            qd2Var.B1(canvas2, qd2Var.q8.h());
            int i3722 = i12;
            qd2Var.O.b(canvas2, qd2Var.jb, i3722, qd2Var.fc);
            qd2Var.P.b(canvas2, qd2Var.jb, i3722, qd2Var.fc);
            if (qd2Var.t2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
