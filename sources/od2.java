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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class od2 {
    public final ld2 a;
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
    public nl7 q;
    public int r;
    public ve6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public t51 w;
    public eg0 x;

    public od2(ld2 ld2Var) {
        this.a = ld2Var;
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
        int V1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        kg9 kg9Var;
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
        sd2 sd2Var;
        int i15;
        RectF rectF2;
        int i16;
        ul ulVar;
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
        ve6 ve6Var;
        float f23;
        byte b4;
        int M4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ux uxVar;
        t87 t87Var;
        kg9 kg9Var2;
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
        ux uxVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        ld2 ld2Var = this.a;
        RadialProgress2 radialProgress2 = ld2Var.Q0;
        ImageReceiver imageReceiver4 = ld2Var.V0;
        RectF rectF4 = ld2Var.M2;
        RectF rectF5 = ld2Var.f4;
        sd2 sd2Var2 = ld2Var.yb;
        ul ulVar2 = ld2Var.U0;
        if (ld2Var.T5.q4() || ld2Var.T5.F4() || ld2Var.R1 || ld2Var.T1 || ld2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((ld2Var.getBackgroundDrawableRight() + (sd2Var2 != null ? sd2Var2.i0 : 0.0f)) - ol.M(10 + ((!ld2Var.T5.O3() || ld2Var.F6 || ld2Var.K) ? 0 : 6))) - ld2Var.getExtraTextX();
            if (ld2Var.T1) {
                V1 = ol.M(14.0f) + ld2Var.kb;
                M2 = ld2Var.p0 - ol.M(10.0f);
            } else {
                if (ld2Var.U1) {
                    V1 = ld2Var.kb + ol.M(14.0f);
                    i2 = ld2Var.p0;
                    M3 = ol.M(1.0f);
                } else {
                    if (!ld2Var.T5.q4()) {
                        if (ld2Var.T5.O3()) {
                            i = ld2Var.getExtraTextX() + ol.M(12.0f) + ld2Var.Q6;
                            f2 = 1.0f;
                            if (ld2Var.T5.D == 19) {
                                i -= Math.max(0, (ol.M(14.0f) + (Math.max(ld2Var.a8, ld2Var.c8) + i)) - ol.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = ld2Var.F6;
                            int i22 = ld2Var.Q6;
                            if (z6) {
                                M = ol.M(12.0f) + i22;
                                extraTextX = ld2Var.getExtraTextX();
                            } else {
                                M = ol.M(ld2Var.K ? 12.0f : 18.0f) + i22;
                                extraTextX = ld2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + sd2Var2.h0)) - ol.M(1.33f);
                        int i23 = ld2Var.q0;
                        V1 = sd2Var2.s2 ? ol.V1(sd2Var2.L1, sd2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = ld2Var.W1;
                        if (sd2Var2 == null && sd2Var2.J1) {
                            i4 = M2;
                            i24 = ol.V1(sd2Var2.L1, sd2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        kg9Var = ld2Var.r8;
                        if (kg9Var == null) {
                            kg9Var = new kg9(ld2Var);
                            ld2Var.r8 = kg9Var;
                        }
                        xtb.Y2.setColor(kg9Var.a(ld2Var.T5, ld2Var.za, ld2Var.Aa, ld2Var.gc, 3));
                        kg9 kg9Var3 = ld2Var.r8;
                        byte b7 = ld2Var.y2;
                        kg9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (ld2Var.T5.q4() || ld2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !ld2Var.u2 || (b = ld2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = ld2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!ld2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || ld2Var.x1 || b == 26);
                        fd2 fd2Var = ld2Var.ib;
                        z = fd2Var == null && fd2Var.k1(ld2Var, 2);
                        if (!ld2Var.U1 || ld2Var.T5.v3() || ld2Var.T5.F4()) {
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
                                this.w = new t51(ld2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (ld2Var.u2 ? ol.M(42.0f) : 0)) / f36) + V1);
                            RectF rectF6 = ol.P;
                            rectF6.set(f3, V1 - ol.M(6.0f), i4 + i3, V1 + i25 + (ld2Var.u2 ? ol.M(42.0f) : 0));
                            ld2Var.r8.o(z);
                            float floor = (float) Math.floor(mka.T0 / (ld2Var.T5.q4() ? f36 : 3.0f));
                            kg9 kg9Var4 = ld2Var.r8;
                            if (z8) {
                                boolean z10 = sd2Var2.t1;
                                boolean z11 = ld2Var.x1;
                                if (z10) {
                                    f34 = sd2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = ol.M(18.0f) + ulVar2.O0;
                                StaticLayout staticLayout = ld2Var.g2;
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
                            kg9Var4.j(f33);
                            i6 = V1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            kg9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = ld2Var.r8.x;
                            eg0 eg0Var = this.x;
                            if (eg0Var == null) {
                                ld2Var.hb = i26;
                                eg0 Y = xtb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(ld2Var);
                                xtb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(ld2Var);
                            } else if (ld2Var.hb != i26) {
                                ld2Var.hb = i26;
                                xtb.F1(eg0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            ld2Var.r8.f(canvas, rectF6, f);
                            b2 = 1;
                            ld2Var.r8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (ld2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - ol.M(17.0f);
                            if (ld2Var.x1) {
                                ulVar2.L0 = ((i7 + i5) - ulVar2.N0) - ol.M(6.0f);
                                ulVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                ulVar2.L0 = (ld2Var.U1 ? -ol.M(6.3f) : ol.M(f6)) + i7;
                                i9 = i6;
                                ulVar2.M0 = i9;
                            }
                            if (sd2Var2 == null || !sd2Var2.t1) {
                                f30 = 2.0f;
                                if (!ld2Var.x1 && (b6 = ld2Var.M1) != 7 && b6 != b2) {
                                    ulVar2.l0(M6);
                                }
                            } else {
                                if (!ld2Var.x1 && ld2Var.M1 != b2) {
                                    ulVar2.l0((int) ol.S1(sd2Var2.p1, M6, sd2Var2.L1));
                                }
                                ulVar2.L0 = ol.S1(sd2Var2.r1, ulVar2.r(), sd2Var2.L1) - (ulVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                ulVar2.M0 = ol.S1(sd2Var2.s1, ulVar2.s(), sd2Var2.L1) - (ulVar2.O0 / 2.0f);
                            }
                            if (!ld2Var.x1 && ld2Var.y1) {
                                int M7 = ol.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int z12 = (int) cq1.z(ulVar2.N0, f39, f40, ulVar2.L0);
                                ld2Var.N3 = z12;
                                int z13 = (int) cq1.z(ulVar2.O0, f39, f40, ulVar2.M0);
                                ld2Var.O3 = z13;
                                radialProgress2.p(z12, z13, z12 + M7, z13 + M7);
                            }
                            if (ld2Var.Ob && MediaController.y().G(ld2Var.T5) && (uxVar2 = MediaController.y().M0) != null && uxVar2.d && canvas2.isHardwareAccelerated()) {
                                ld2Var.Ab = true;
                                ld2Var.V9 = true;
                            } else {
                                fd2 fd2Var2 = ld2Var.ib;
                                if (fd2Var2 == null || fd2Var2.J1() == null || !ld2Var.ib.J1().g(ld2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        ulVar2.setAlpha(f4);
                                        if (ld2Var.v()) {
                                            ld2Var.Ab = ulVar2.g(canvas2);
                                        } else {
                                            ld2Var.Ab = true;
                                        }
                                        if (ld2Var.T5.t2()) {
                                            imageReceiver4.setAlpha(f4);
                                            ld2Var.N0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        ulVar2.setAlpha(1.0f);
                                    } else {
                                        if (ld2Var.v()) {
                                            ld2Var.Ab = ulVar2.g(canvas2);
                                        } else {
                                            ld2Var.Ab = true;
                                        }
                                        if (ld2Var.T5.t2()) {
                                            ld2Var.N0(canvas2);
                                        }
                                    }
                                    i10 = (int) (ulVar2.O0 + ol.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (ulVar2.O0 + ol.M(6.0f) + i9);
                        }
                        if (ld2Var.g2 == null) {
                            if (ld2Var.h2 != null) {
                                i10 += ol.M(f7);
                            }
                            int M8 = i10 - ol.M(f7);
                            int alpha = xtb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                xtb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(ld2Var.d2) > f8) {
                                f29 = ((i5 - ol.M(ld2Var.U1 ? 0.0f : 20.0f)) - ld2Var.f2) - ld2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (ld2Var.U1 ? i8 : ol.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - ol.M(f8));
                            fva.g(canvas2, ld2Var.g2);
                            canvas2.restore();
                            if (ld2Var.h2 != null) {
                                float M10 = M9 + ld2Var.e2 + ol.M(12.0f);
                                ld2Var.k2 = M10;
                                ld2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - ol.M(6.0f), ld2Var.l2 - ol.M(2.0f), ld2Var.k2 + ld2Var.i2 + ol.M(6.0f), ld2Var.l2 + ld2Var.j2 + ol.M(2.0f));
                                t51 t51Var = ld2Var.n2;
                                if (t51Var == null) {
                                    t51Var = new t51(ld2Var);
                                    ld2Var.n2 = t51Var;
                                }
                                float a2 = t51Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                xtb.M2.setColor(xtb.Y2.getColor());
                                int alpha2 = xtb.M2.getAlpha();
                                xtb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), xtb.M2);
                                xtb.M2.setAlpha(alpha2);
                                xtb.c3.setColor(xtb.Y2.getColor());
                                xtb.c3.setAlpha(xtb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(ld2Var.k2, ld2Var.l2);
                                ld2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = ld2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            xtb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!ld2Var.T1 || ld2Var.U1) && ld2Var.T5.W5(sd2Var2) != 0) {
                            i9 = dn9.w(4.0f, ld2Var.T5.W5(sd2Var2), i9);
                            i10 = dn9.w(4.0f, ld2Var.T5.W5(sd2Var2), i10);
                        }
                        int i29 = i9;
                        if (ld2Var.O1 && z8) {
                            if (ld2Var.x1) {
                                float f42 = (sd2Var2 == null || !sd2Var2.t1) ? 1.0f : sd2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((ol.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - ol.M(17.0f);
                                f9 = 4.0f;
                                if (ld2Var.x1 || ld2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = ol.Q;
                                    int M12 = ol.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, dn9.w(f43, i7, M11), ((int) ulVar2.O0) + i10);
                                    RectF rectF7 = ol.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = ld2Var.h4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (ulVar2.n() != null) {
                                                int[] b8 = zpe.b(ulVar2.n(), xtb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = ld2Var.h4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = ld2Var.h4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = ld2Var.Y9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            ld2Var.Y9 = new Path();
                                        }
                                        ld2Var.Y9.addRoundRect(rectF7, ol.M(4.0f), ol.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(ld2Var.Y9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((ld2Var.D2 - ulVar2.N0) - ol.M(f10)) - (sd2Var2 == null ? 0.0f : ld2Var.T5.O3() ? sd2Var2.h0 : -sd2Var2.i0)) / 2.0f;
                                }
                                if (ld2Var.A2 != 0) {
                                    float M13 = ol.M(f10) + i12;
                                    ulVar2.L0 = cq1.z(this.r, ulVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    ulVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, ulVar2.x());
                                    xtb.M2.setColor(lo2.o(ld2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, ol.M(4.0f), ol.M(4.0f), xtb.M2);
                                } else {
                                    ulVar2.L0 = f26 + f5 + ol.M(f10);
                                    ulVar2.M0 = i10;
                                }
                                if (ld2Var.y2 != 17) {
                                    if (sd2Var2 != null && sd2Var2.t1) {
                                        if (!ld2Var.x1 && ld2Var.M1 != 1) {
                                            ulVar2.l0((int) ol.S1(sd2Var2.p1, M11, sd2Var2.L1));
                                        }
                                        ulVar2.L0 = ol.S1(sd2Var2.r1, ulVar2.r(), sd2Var2.L1) - (ulVar2.N0 / 2.0f);
                                        ulVar2.M0 = ol.S1(sd2Var2.s1, ulVar2.s(), sd2Var2.L1) - (ulVar2.O0 / 2.0f);
                                    } else if (!ld2Var.x1 && ld2Var.M1 != 1) {
                                        ulVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(ulVar2.L0, ulVar2.M0, ulVar2.w(), ulVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        xtb.M2.setShader(null);
                                        xtb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            xtb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = ve0.d(ve0.c(ol.r1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        xtb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            xtb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        nl7 nl7Var = new nl7(this.j, this.l, this.m, this.n);
                                        this.q = nl7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            ulVar2.W(nl7Var.h);
                                        }
                                        if (!ulVar2.D()) {
                                            nl7 nl7Var2 = this.q;
                                            nl7Var2.P = ol.M(4.0f);
                                            nl7Var2.h();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    nl7 nl7Var3 = this.q;
                                    if (nl7Var3 != null) {
                                        nl7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (ld2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(ulVar2.L0, ulVar2.M0, ulVar2.w(), ulVar2.x(), xtb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, ol.M(4.0f), ol.M(4.0f), xtb.M2);
                                    }
                                    xtb.M2.setShader(null);
                                    xtb.M2.setAlpha(es7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (ld2Var.O1 && ld2Var.u2 && ld2Var.y2 != 9) {
                                    if (ld2Var.y1) {
                                        int M14 = ol.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int z14 = (int) cq1.z(ulVar2.N0, f45, 2.0f, ulVar2.L0);
                                        ld2Var.N3 = z14;
                                        int z15 = (int) cq1.z(ulVar2.O0, f45, 2.0f, ulVar2.M0);
                                        ld2Var.O3 = z15;
                                        radialProgress2.p(z14, z15, z14 + M14, M14 + z15);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    fd2 fd2Var3 = ld2Var.ib;
                                    if (fd2Var3 != null && fd2Var3.J1() != null && ld2Var.ib.J1().g(ld2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        ulVar2.setAlpha(f4);
                                        if (ld2Var.v()) {
                                            ld2Var.Ab = ulVar2.g(canvas2);
                                        } else {
                                            ld2Var.Ab = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (ld2Var.T5.t2()) {
                                            imageReceiver.setAlpha(f4);
                                            ld2Var.N0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        ulVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (ld2Var.v()) {
                                            ld2Var.Ab = ulVar2.g(canvas2);
                                        } else {
                                            ld2Var.Ab = true;
                                        }
                                        if (ld2Var.T5.t2()) {
                                            ld2Var.N0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (sd2Var2 == null || !sd2Var2.h) {
                                    f13 = 6.0f;
                                    v = dn9.v(ulVar2.O0, ol.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    v = dn9.v(sd2Var2.q0, ol.M(6.0f), f27, i19);
                                }
                                i10 = (int) v;
                                if (ld2Var.T5.O3()) {
                                    TextPaint textPaint = xtb.Y2;
                                    int i30 = xtb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(lo2.o(ld2Var.a2(i30), i31));
                                    xtb.Z2.setColor(lo2.o(ld2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = xtb.Y2;
                                    int i32 = xtb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(lo2.o(ld2Var.a2(i32), i33));
                                    xtb.Z2.setColor(lo2.o(ld2Var.a2(i32), i33));
                                }
                                if (ld2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += ol.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - ol.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(ol.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - ol.M(20.0f)) - this.f) - this.g : 0), (i10 - ol.M(3.0f)) + (!sd2Var2.s2 ? (-sd2Var2.k0) + sd2Var2.j0 : f12));
                                    TextPaint paint = ld2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    fva.g(canvas2, ld2Var.o2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += ld2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += ol.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - ol.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(ol.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - ol.M(20.0f)) - this.d) - this.e : 0), (i10 - ol.M(3.0f)) + (!sd2Var2.s2 ? (-sd2Var2.k0) + sd2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    fva.g(canvas2, this.i);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (ld2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += ol.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - ol.M(1.0f);
                                    }
                                    ld2Var.Y1 = i34 - ol.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(ol.M(f10) + i12 + (Math.abs(ld2Var.c2) > 1 ? ((i14 - ol.M(20.0f)) - ld2Var.b2) - ld2Var.c2 : 0), ld2Var.Y1 + (!sd2Var2.s2 ? (-sd2Var2.k0) + sd2Var2.j0 : f12));
                                    if (ld2Var.y0 == -10 && ld2Var.x4.g(canvas2)) {
                                        ld2Var.invalidate();
                                    }
                                    ld2Var.o1(canvas2, -2);
                                    fd2 fd2Var4 = ld2Var.ib;
                                    if (fd2Var4 != null && fd2Var4.l2() != null && ld2Var.getDelegate().l2().y(ld2Var.T5)) {
                                        ld2Var.ib.l2().X(ld2Var.T5.O3(), ld2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = ld2Var.p2.getPaint();
                                    if (z3 && (t87Var = ld2Var.T5) != null && !t87Var.O3() && (kg9Var2 = ld2Var.r8) != null) {
                                        paint3.linkColor = kg9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    fva.g(canvas2, ld2Var.p2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = ld2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    sd2Var = sd2Var2;
                                    ulVar = ulVar2;
                                    om.drawAnimatedEmojis(canvas2, staticLayout2, ld2Var.Sa, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, ld2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = ld2Var.a2(ld2Var.T5.O3() ? xtb.Yc : xtb.Xc);
                                    i10 = ld2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    sd2Var = sd2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    ulVar = ulVar2;
                                }
                                int i35 = i11;
                                if (ld2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += ol.M(f14);
                                    }
                                    int M15 = i15 - ol.M(17.0f);
                                    if (ld2Var.x1) {
                                        ulVar.L0 = ((i12 + i15) - ulVar.N0) - ol.M(f13);
                                        ulVar.M0 = i35;
                                    } else {
                                        ulVar.L0 = i12 + (ld2Var.U1 ? -ol.M(6.3f) : ol.M(f10));
                                        ulVar.M0 = i10;
                                    }
                                    if (sd2Var != null && sd2Var.t1) {
                                        if (!ld2Var.x1 && ld2Var.M1 != 1) {
                                            ulVar.l0((int) ol.S1(sd2Var.p1, M15, sd2Var.L1));
                                        }
                                        ulVar.L0 = ol.S1(sd2Var.r1, ulVar.r(), sd2Var.L1) - (ulVar.N0 / f14);
                                        ulVar.M0 = ol.S1(sd2Var.s1, ulVar.s(), sd2Var.L1) - (ulVar.O0 / f14);
                                    } else if (!ld2Var.x1 && (b5 = ld2Var.M1) != 7 && b5 != 1) {
                                        ulVar.l0(M15);
                                    }
                                    if (ld2Var.x1 || !ld2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = ol.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int z16 = (int) cq1.z(ulVar.N0, f46, f16, ulVar.L0);
                                        ld2Var.N3 = z16;
                                        int z17 = (int) cq1.z(ulVar.O0, f46, f16, ulVar.M0);
                                        ld2Var.O3 = z17;
                                        radialProgress2.p(z16, z17, z16 + M16, M16 + z17);
                                    }
                                    if (ld2Var.Ob && MediaController.y().G(ld2Var.T5) && (uxVar = MediaController.y().M0) != null && uxVar.d && canvas2.isHardwareAccelerated()) {
                                        ld2Var.Ab = true;
                                        ld2Var.V9 = true;
                                    } else {
                                        fd2 fd2Var5 = ld2Var.ib;
                                        if (fd2Var5 == null || fd2Var5.J1() == null || !ld2Var.ib.J1().g(ld2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                ulVar.setAlpha(f15);
                                                if (ld2Var.v()) {
                                                    ld2Var.Ab = ulVar.g(canvas2);
                                                } else {
                                                    ld2Var.Ab = true;
                                                }
                                                if (ld2Var.T5.t2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    ld2Var.N0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                ulVar.setAlpha(f24);
                                            } else {
                                                if (ld2Var.v()) {
                                                    ld2Var.Ab = ulVar.g(canvas2);
                                                } else {
                                                    ld2Var.Ab = true;
                                                }
                                                if (ld2Var.T5.t2()) {
                                                    ld2Var.N0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = ld2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    ld2Var.P3 = (int) (ulVar.L0 + ol.M(8.0f));
                                    int M17 = (int) (ulVar.M0 + ol.M(8.0f));
                                    ld2Var.Q3 = M17;
                                    RadialProgress2 radialProgress22 = ld2Var.R0;
                                    int i36 = ld2Var.P3;
                                    radialProgress22.p(i36, M17, ol.M(24.0f) + i36, ol.M(24.0f) + ld2Var.Q3);
                                }
                                Paint c2 = ld2Var.c2("paintChatTimeBackground");
                                if (this.h == null && ulVar.R0) {
                                    int M18 = (int) (((ulVar.L0 + ulVar.N0) - ol.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((ulVar.M0 + ulVar.O0) - ol.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - ol.M(f9), M19 - ol.M(1.5f), ol.M(f9) + this.c + M18, ol.M(14.5f) + M19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * ld2Var.o4));
                                    xtb.J2.setAlpha((int) (ld2Var.o4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, ol.M(f9), ol.M(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    xtb.J2.setAlpha(es7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (ld2Var.q2 != null && ((!(z5 = ld2Var.O1) || ulVar.R0) && ld2Var.A2 == 0)) {
                                    if (ld2Var.T1 && !ld2Var.U1 && ld2Var.M1 != 8) {
                                        i17 = (int) (((ulVar.L0 + ulVar.N0) - ol.M(f17)) - ld2Var.Z1);
                                        i10 = (int) ((ulVar.M0 + ulVar.O0) - ol.M(f19));
                                        rectF3.set(i17 - ol.M(f9), i10 - ol.M(f20), ol.M(f9) + ld2Var.Z1 + i17, ol.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, ol.M(f9), ol.M(f9), ld2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (ulVar.L0 + ol.M(8.5f));
                                        i10 = (int) (ulVar.M0 + ol.M(f13));
                                        rectF3.set(M20 - ol.M(f9), i10 - ol.M(f20), ol.M(f9) + ld2Var.Z1 + M20, ol.M(ld2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, ol.M(f9), ol.M(f9), c2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (ld2Var.U1) {
                                        if (ld2Var.O1) {
                                            xtb.L2.setColor(ld2Var.a2(xtb.Ad));
                                        } else if (ld2Var.T5.O3()) {
                                            xtb.L2.setColor(ld2Var.a2(xtb.Wc));
                                        } else {
                                            xtb.L2.setColor(ld2Var.a2(xtb.Vc));
                                        }
                                    }
                                    ld2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                ld2Var.C1(canvas2, ld2Var.r8.h());
                                int i37 = i12;
                                ld2Var.P.b(canvas2, ld2Var.kb, i37, ld2Var.gc);
                                ld2Var.Q.b(canvas2, ld2Var.kb, i37, ld2Var.gc);
                                if (ld2Var.u2) {
                                    if (ld2Var.T5.O3()) {
                                        int a22 = ld2Var.a2(xtb.Ob);
                                        if (ld2Var.p8 == null) {
                                            if (ld2Var.y2 == 27) {
                                                b22 = ld2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                ld2Var.p8 = b22;
                                            } else {
                                                b22 = ld2Var.b2("drawableMsgOutInstant");
                                                ld2Var.p8 = b22;
                                            }
                                            ld2Var.o8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (ld2Var.o8 != a22) {
                                            Drawable drawable2 = ld2Var.p8;
                                            ld2Var.o8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = ld2Var.p8;
                                        xtb.M2.setColor(a22);
                                        xtb.Y1.setColor(xtb.p1(0.1f, a22));
                                        ve6 ve6Var2 = this.s;
                                        if (ve6Var2 != null) {
                                            ve6Var2.g(xtb.p1(0.1f, a22), xtb.p1(0.3f, a22), xtb.p1(0.3f, a22), xtb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = ld2Var.a2(xtb.Bd);
                                        if (ld2Var.r8 != null && !ld2Var.T5.F4()) {
                                            a23 = ld2Var.r8.h();
                                        }
                                        if (ld2Var.p8 == null) {
                                            byte b9 = ld2Var.y2;
                                            if (b9 == 16) {
                                                mutate = ld2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                ld2Var.p8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = ld2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                ld2Var.p8 = mutate;
                                            } else {
                                                mutate = ld2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                ld2Var.p8 = mutate;
                                            }
                                            ld2Var.o8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (ld2Var.o8 != a23) {
                                            Drawable drawable3 = ld2Var.p8;
                                            ld2Var.o8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = ld2Var.p8;
                                        xtb.M2.setColor(a23);
                                        xtb.Y1.setColor(xtb.p1(0.1f, a23));
                                        ve6 ve6Var3 = this.s;
                                        if (ve6Var3 != null) {
                                            ve6Var3.g(xtb.p1(0.1f, a23), xtb.p1(0.3f, a23), xtb.p1(0.3f, a23), xtb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = ol.M(14.0f) + i13 + i25;
                                        int alpha7 = xtb.M2.getAlpha();
                                        xtb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(ol.M(f10) + i37, ol.M(f18) + r3, (i37 + i15) - ol.M(7.0f), Math.max(1, ol.M(0.66f)) + ol.M(f18) + r3, xtb.M2);
                                        canvas2 = canvas;
                                        xtb.M2.setAlpha(alpha7);
                                        byte b10 = ld2Var.y2;
                                        float M22 = ol.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + ld2Var.s2;
                                        float z18 = cq1.z(i15, M22, f18, f5);
                                        byte b11 = ld2Var.y2;
                                        if (b11 == 0) {
                                            float M23 = ol.M(1.0f) + M21;
                                            int M24 = ol.M(9.0f);
                                            int M25 = ol.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) z18;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = ol.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) z18;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = ol.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                z18 -= ol.M(11.0f);
                                                float M26 = M22 + z18 + ol.M(f9);
                                                float M27 = M21 - ol.M(2.0f);
                                                int M28 = ol.M(18.0f);
                                                int M29 = ol.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (ld2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(z18 - ld2Var.t2, M21);
                                                fva.g(canvas2, ld2Var.r2);
                                                canvas2.restore();
                                            }
                                        }
                                        z18 += M4;
                                        if (ld2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (ld2Var.T5.F4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = ol.M(f10) + i44;
                                        ve6 ve6Var4 = this.s;
                                        if (ve6Var4 != null && !z2 && !ve6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        ve6 ve6Var5 = this.s;
                                        if (ve6Var5 == null) {
                                            if (z2) {
                                                ve6 ve6Var6 = new ve6();
                                                this.s = ve6Var6;
                                                ve6Var6.x.setStrokeWidth(ol.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (ve6Var5.c() || this.s.d())) {
                                            ve6 ve6Var7 = this.s;
                                            f22 = 9.0f;
                                            ve6Var7.b = -1L;
                                            ve6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, ld2Var.D2 + i37, ol.M(36.0f) + M30);
                                            float a3 = ld2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            ld2Var.L2[0] = 0;
                                            ld2Var.B0(0);
                                            ld2Var.J2[0].setBounds(i37, M30, ld2Var.D2 + i37, ol.M(36.0f) + M30);
                                            ld2Var.J2[0].draw(canvas2);
                                            ve6Var = this.s;
                                            if (ve6Var != null || ve6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                ld2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, ol.M(f23), ol.M(f23), xtb.Y1);
                                            b4 = ld2Var.y2;
                                            if (b4 != 0) {
                                                int M31 = ((ld2Var.C2 + ld2Var.B2) + i37) - ol.M(15.0f);
                                                int M32 = ol.M(11.5f) + M30;
                                                int M33 = ol.M(f22);
                                                int M34 = ol.M(13.0f);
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
                                                this.u.setColor(xtb.M2.getColor());
                                                this.u.setStrokeWidth(ol.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - ol.M(11.0f), rectF8.top + ol.M(f23));
                                                this.t.lineTo(rectF8.right - ol.M(f23), rectF8.top + ol.M(f23));
                                                this.t.lineTo(rectF8.right - ol.M(f23), rectF8.top + ol.M(11.0f));
                                                this.t.moveTo(rectF8.right - ol.O(11.66f), rectF8.top + ol.M(11.66f));
                                                this.t.lineTo(rectF8.right - ol.M(f23), rectF8.top + ol.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (ld2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(ld2Var.B2 + i37, ol.M(10.5f) + M30);
                                                fva.g(canvas2, ld2Var.r2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, ld2Var.D2 + i37, ol.M(36.0f) + M30);
                                        float a32 = ld2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        ld2Var.L2[0] = 0;
                                        ld2Var.B0(0);
                                        ld2Var.J2[0].setBounds(i37, M30, ld2Var.D2 + i37, ol.M(36.0f) + M30);
                                        ld2Var.J2[0].draw(canvas2);
                                        ve6Var = this.s;
                                        if (ve6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, ol.M(f23), ol.M(f23), xtb.Y1);
                                        b4 = ld2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (ld2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (sd2Var2 != null && sd2Var2.t1) {
                                i10 = (int) jg4.A(f8, sd2Var2.L1, (i10 != i29 ? ol.M(2.0f) : i8) + sd2Var2.q1 + ol.M(6.0f), i10);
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
                        if (ld2Var.T5.O3()) {
                        }
                        if (ld2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (ld2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (ld2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = ld2Var.M1;
                        if (b3 != 4) {
                        }
                        ld2Var.P3 = (int) (ulVar.L0 + ol.M(8.0f));
                        int M172 = (int) (ulVar.M0 + ol.M(8.0f));
                        ld2Var.Q3 = M172;
                        RadialProgress2 radialProgress222 = ld2Var.R0;
                        int i362 = ld2Var.P3;
                        radialProgress222.p(i362, M172, ol.M(24.0f) + i362, ol.M(24.0f) + ld2Var.Q3);
                        Paint c22 = ld2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (ld2Var.q2 != null) {
                            if (ld2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (ld2Var.U1) {
                            }
                            ld2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        ld2Var.C1(canvas2, ld2Var.r8.h());
                        int i372 = i12;
                        ld2Var.P.b(canvas2, ld2Var.kb, i372, ld2Var.gc);
                        ld2Var.Q.b(canvas2, ld2Var.kb, i372, ld2Var.gc);
                        if (ld2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    V1 = ld2Var.q0 - ol.M(2.0f);
                    i2 = ld2Var.p0;
                    M3 = ol.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = ld2Var.W1;
            if (sd2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            kg9Var = ld2Var.r8;
            if (kg9Var == null) {
            }
            xtb.Y2.setColor(kg9Var.a(ld2Var.T5, ld2Var.za, ld2Var.Aa, ld2Var.gc, 3));
            kg9 kg9Var32 = ld2Var.r8;
            byte b72 = ld2Var.y2;
            kg9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (ld2Var.T5.q4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            fd2 fd2Var6 = ld2Var.ib;
            if (fd2Var6 == null) {
            }
            if (ld2Var.U1) {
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
            if (ld2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (ld2Var.g2 == null) {
            }
            if (!ld2Var.T1) {
            }
            i9 = dn9.w(4.0f, ld2Var.T5.W5(sd2Var2), i9);
            i10 = dn9.w(4.0f, ld2Var.T5.W5(sd2Var2), i10);
            int i292 = i9;
            if (ld2Var.O1) {
                if (ld2Var.x1) {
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
            if (ld2Var.T5.O3()) {
            }
            if (ld2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (ld2Var.p2 != null) {
            }
            int i3522 = i11;
            if (ld2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = ld2Var.M1;
            if (b3 != 4) {
            }
            ld2Var.P3 = (int) (ulVar.L0 + ol.M(8.0f));
            int M1722 = (int) (ulVar.M0 + ol.M(8.0f));
            ld2Var.Q3 = M1722;
            RadialProgress2 radialProgress2222 = ld2Var.R0;
            int i3622 = ld2Var.P3;
            radialProgress2222.p(i3622, M1722, ol.M(24.0f) + i3622, ol.M(24.0f) + ld2Var.Q3);
            Paint c222 = ld2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (ld2Var.q2 != null) {
            }
            ld2Var.C1(canvas2, ld2Var.r8.h());
            int i3722 = i12;
            ld2Var.P.b(canvas2, ld2Var.kb, i3722, ld2Var.gc);
            ld2Var.Q.b(canvas2, ld2Var.kb, i3722, ld2Var.gc);
            if (ld2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
