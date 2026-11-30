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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ic2 {
    public final fc2 a;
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
    public sj7 q;
    public int r;
    public dd6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public w41 w;
    public hf0 x;

    public ic2(fc2 fc2Var) {
        this.a = fc2Var;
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
        qe9 qe9Var;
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
        mc2 mc2Var;
        int i15;
        RectF rectF2;
        int i16;
        nl nlVar;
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
        dd6 dd6Var;
        float f23;
        byte b4;
        int M4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ix ixVar;
        a77 a77Var;
        qe9 qe9Var2;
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
        ix ixVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        fc2 fc2Var = this.a;
        RadialProgress2 radialProgress2 = fc2Var.Q0;
        ImageReceiver imageReceiver4 = fc2Var.V0;
        RectF rectF4 = fc2Var.M2;
        RectF rectF5 = fc2Var.c4;
        mc2 mc2Var2 = fc2Var.vb;
        nl nlVar2 = fc2Var.U0;
        if (fc2Var.Q5.q4() || fc2Var.Q5.F4() || fc2Var.R1 || fc2Var.T1 || fc2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((fc2Var.getBackgroundDrawableRight() + (mc2Var2 != null ? mc2Var2.i0 : 0.0f)) - hl.M(10 + ((!fc2Var.Q5.O3() || fc2Var.C6 || fc2Var.K) ? 0 : 6))) - fc2Var.getExtraTextX();
            if (fc2Var.T1) {
                V1 = hl.M(14.0f) + fc2Var.hb;
                M2 = fc2Var.p0 - hl.M(10.0f);
            } else {
                if (fc2Var.U1) {
                    V1 = fc2Var.hb + hl.M(14.0f);
                    i2 = fc2Var.p0;
                    M3 = hl.M(1.0f);
                } else {
                    if (!fc2Var.Q5.q4()) {
                        if (fc2Var.Q5.O3()) {
                            i = fc2Var.getExtraTextX() + hl.M(12.0f) + fc2Var.N6;
                            f2 = 1.0f;
                            if (fc2Var.Q5.D == 19) {
                                i -= Math.max(0, (hl.M(14.0f) + (Math.max(fc2Var.X7, fc2Var.Z7) + i)) - hl.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = fc2Var.C6;
                            int i22 = fc2Var.N6;
                            if (z6) {
                                M = hl.M(12.0f) + i22;
                                extraTextX = fc2Var.getExtraTextX();
                            } else {
                                M = hl.M(fc2Var.K ? 12.0f : 18.0f) + i22;
                                extraTextX = fc2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + mc2Var2.h0)) - hl.M(1.33f);
                        int i23 = fc2Var.q0;
                        V1 = mc2Var2.s2 ? hl.V1(mc2Var2.L1, mc2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = fc2Var.W1;
                        if (mc2Var2 == null && mc2Var2.J1) {
                            i4 = M2;
                            i24 = hl.V1(mc2Var2.L1, mc2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        qe9Var = fc2Var.o8;
                        if (qe9Var == null) {
                            qe9Var = new qe9(fc2Var);
                            fc2Var.o8 = qe9Var;
                        }
                        xrb.Y2.setColor(qe9Var.a(fc2Var.Q5, fc2Var.wa, fc2Var.xa, fc2Var.dc, 3));
                        qe9 qe9Var3 = fc2Var.o8;
                        byte b7 = fc2Var.y2;
                        qe9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (fc2Var.Q5.q4() || fc2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !fc2Var.u2 || (b = fc2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = fc2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!fc2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || fc2Var.x1 || b == 26);
                        zb2 zb2Var = fc2Var.fb;
                        z = zb2Var == null && zb2Var.k1(fc2Var, 2);
                        if (!fc2Var.U1 || fc2Var.Q5.v3() || fc2Var.Q5.F4()) {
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
                                this.w = new w41(fc2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (fc2Var.u2 ? hl.M(42.0f) : 0)) / f36) + V1);
                            RectF rectF6 = hl.P;
                            rectF6.set(f3, V1 - hl.M(6.0f), i4 + i3, V1 + i25 + (fc2Var.u2 ? hl.M(42.0f) : 0));
                            fc2Var.o8.o(z);
                            float floor = (float) Math.floor(qia.U0 / (fc2Var.Q5.q4() ? f36 : 3.0f));
                            qe9 qe9Var4 = fc2Var.o8;
                            if (z8) {
                                boolean z10 = mc2Var2.t1;
                                boolean z11 = fc2Var.x1;
                                if (z10) {
                                    f34 = mc2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = hl.M(18.0f) + nlVar2.O0;
                                StaticLayout staticLayout = fc2Var.g2;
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
                            qe9Var4.j(f33);
                            i6 = V1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            qe9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = fc2Var.o8.x;
                            hf0 hf0Var = this.x;
                            if (hf0Var == null) {
                                fc2Var.eb = i26;
                                hf0 Y = xrb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(fc2Var);
                                xrb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(fc2Var);
                            } else if (fc2Var.eb != i26) {
                                fc2Var.eb = i26;
                                xrb.F1(hf0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            fc2Var.o8.f(canvas, rectF6, f);
                            b2 = 1;
                            fc2Var.o8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (fc2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - hl.M(17.0f);
                            if (fc2Var.x1) {
                                nlVar2.L0 = ((i7 + i5) - nlVar2.N0) - hl.M(6.0f);
                                nlVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                nlVar2.L0 = (fc2Var.U1 ? -hl.M(6.3f) : hl.M(f6)) + i7;
                                i9 = i6;
                                nlVar2.M0 = i9;
                            }
                            if (mc2Var2 == null || !mc2Var2.t1) {
                                f30 = 2.0f;
                                if (!fc2Var.x1 && (b6 = fc2Var.M1) != 7 && b6 != b2) {
                                    nlVar2.l0(M6);
                                }
                            } else {
                                if (!fc2Var.x1 && fc2Var.M1 != b2) {
                                    nlVar2.l0((int) hl.S1(mc2Var2.p1, M6, mc2Var2.L1));
                                }
                                nlVar2.L0 = hl.S1(mc2Var2.r1, nlVar2.r(), mc2Var2.L1) - (nlVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                nlVar2.M0 = hl.S1(mc2Var2.s1, nlVar2.s(), mc2Var2.L1) - (nlVar2.O0 / 2.0f);
                            }
                            if (!fc2Var.x1 && fc2Var.y1) {
                                int M7 = hl.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int z12 = (int) dp1.z(nlVar2.N0, f39, f40, nlVar2.L0);
                                fc2Var.K3 = z12;
                                int z13 = (int) dp1.z(nlVar2.O0, f39, f40, nlVar2.M0);
                                fc2Var.L3 = z13;
                                radialProgress2.p(z12, z13, z12 + M7, z13 + M7);
                            }
                            if (fc2Var.Lb && MediaController.z().H(fc2Var.Q5) && (ixVar2 = MediaController.z().M0) != null && ixVar2.d && canvas2.isHardwareAccelerated()) {
                                fc2Var.xb = true;
                                fc2Var.S9 = true;
                            } else {
                                zb2 zb2Var2 = fc2Var.fb;
                                if (zb2Var2 == null || zb2Var2.J1() == null || !fc2Var.fb.J1().g(fc2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        nlVar2.setAlpha(f4);
                                        if (fc2Var.x()) {
                                            fc2Var.xb = nlVar2.g(canvas2);
                                        } else {
                                            fc2Var.xb = true;
                                        }
                                        if (fc2Var.Q5.t2()) {
                                            imageReceiver4.setAlpha(f4);
                                            fc2Var.N0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        nlVar2.setAlpha(1.0f);
                                    } else {
                                        if (fc2Var.x()) {
                                            fc2Var.xb = nlVar2.g(canvas2);
                                        } else {
                                            fc2Var.xb = true;
                                        }
                                        if (fc2Var.Q5.t2()) {
                                            fc2Var.N0(canvas2);
                                        }
                                    }
                                    i10 = (int) (nlVar2.O0 + hl.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (nlVar2.O0 + hl.M(6.0f) + i9);
                        }
                        if (fc2Var.g2 == null) {
                            if (fc2Var.h2 != null) {
                                i10 += hl.M(f7);
                            }
                            int M8 = i10 - hl.M(f7);
                            int alpha = xrb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                xrb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(fc2Var.d2) > f8) {
                                f29 = ((i5 - hl.M(fc2Var.U1 ? 0.0f : 20.0f)) - fc2Var.f2) - fc2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (fc2Var.U1 ? i8 : hl.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - hl.M(f8));
                            hta.g(canvas2, fc2Var.g2);
                            canvas2.restore();
                            if (fc2Var.h2 != null) {
                                float M10 = M9 + fc2Var.e2 + hl.M(12.0f);
                                fc2Var.k2 = M10;
                                fc2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - hl.M(6.0f), fc2Var.l2 - hl.M(2.0f), fc2Var.k2 + fc2Var.i2 + hl.M(6.0f), fc2Var.l2 + fc2Var.j2 + hl.M(2.0f));
                                w41 w41Var = fc2Var.n2;
                                if (w41Var == null) {
                                    w41Var = new w41(fc2Var);
                                    fc2Var.n2 = w41Var;
                                }
                                float a2 = w41Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                xrb.M2.setColor(xrb.Y2.getColor());
                                int alpha2 = xrb.M2.getAlpha();
                                xrb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), xrb.M2);
                                xrb.M2.setAlpha(alpha2);
                                xrb.c3.setColor(xrb.Y2.getColor());
                                xrb.c3.setAlpha(xrb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(fc2Var.k2, fc2Var.l2);
                                fc2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = fc2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            xrb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!fc2Var.T1 || fc2Var.U1) && fc2Var.Q5.V5(mc2Var2) != 0) {
                            i9 = jl9.v(4.0f, fc2Var.Q5.V5(mc2Var2), i9);
                            i10 = jl9.v(4.0f, fc2Var.Q5.V5(mc2Var2), i10);
                        }
                        int i29 = i9;
                        if (fc2Var.O1 && z8) {
                            if (fc2Var.x1) {
                                float f42 = (mc2Var2 == null || !mc2Var2.t1) ? 1.0f : mc2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((hl.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - hl.M(17.0f);
                                f9 = 4.0f;
                                if (fc2Var.x1 || fc2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = hl.Q;
                                    int M12 = hl.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, jl9.v(f43, i7, M11), ((int) nlVar2.O0) + i10);
                                    RectF rectF7 = hl.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = fc2Var.e4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (nlVar2.n() != null) {
                                                int[] b8 = wne.b(nlVar2.n(), xrb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = fc2Var.e4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = fc2Var.e4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = fc2Var.V9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            fc2Var.V9 = new Path();
                                        }
                                        fc2Var.V9.addRoundRect(rectF7, hl.M(4.0f), hl.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(fc2Var.V9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((fc2Var.D2 - nlVar2.N0) - hl.M(f10)) - (mc2Var2 == null ? 0.0f : fc2Var.Q5.O3() ? mc2Var2.h0 : -mc2Var2.i0)) / 2.0f;
                                }
                                if (fc2Var.A2 != 0) {
                                    float M13 = hl.M(f10) + i12;
                                    nlVar2.L0 = dp1.z(this.r, nlVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    nlVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, nlVar2.x());
                                    xrb.M2.setColor(fn2.o(fc2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, hl.M(4.0f), hl.M(4.0f), xrb.M2);
                                } else {
                                    nlVar2.L0 = f26 + f5 + hl.M(f10);
                                    nlVar2.M0 = i10;
                                }
                                if (fc2Var.y2 != 17) {
                                    if (mc2Var2 != null && mc2Var2.t1) {
                                        if (!fc2Var.x1 && fc2Var.M1 != 1) {
                                            nlVar2.l0((int) hl.S1(mc2Var2.p1, M11, mc2Var2.L1));
                                        }
                                        nlVar2.L0 = hl.S1(mc2Var2.r1, nlVar2.r(), mc2Var2.L1) - (nlVar2.N0 / 2.0f);
                                        nlVar2.M0 = hl.S1(mc2Var2.s1, nlVar2.s(), mc2Var2.L1) - (nlVar2.O0 / 2.0f);
                                    } else if (!fc2Var.x1 && fc2Var.M1 != 1) {
                                        nlVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(nlVar2.L0, nlVar2.M0, nlVar2.w(), nlVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        xrb.M2.setShader(null);
                                        xrb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            xrb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = yd0.d(yd0.c(hl.r1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        xrb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            xrb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        sj7 sj7Var = new sj7(true, this.j, this.l, this.m, this.n);
                                        this.q = sj7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            nlVar2.W(sj7Var.k);
                                        }
                                        if (!nlVar2.D()) {
                                            this.q.u(hl.M(4.0f));
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    sj7 sj7Var2 = this.q;
                                    if (sj7Var2 != null) {
                                        sj7Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (fc2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(nlVar2.L0, nlVar2.M0, nlVar2.w(), nlVar2.x(), xrb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, hl.M(4.0f), hl.M(4.0f), xrb.M2);
                                    }
                                    xrb.M2.setShader(null);
                                    xrb.M2.setAlpha(lq7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (fc2Var.O1 && fc2Var.u2 && fc2Var.y2 != 9) {
                                    if (fc2Var.y1) {
                                        int M14 = hl.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int z14 = (int) dp1.z(nlVar2.N0, f45, 2.0f, nlVar2.L0);
                                        fc2Var.K3 = z14;
                                        int z15 = (int) dp1.z(nlVar2.O0, f45, 2.0f, nlVar2.M0);
                                        fc2Var.L3 = z15;
                                        radialProgress2.p(z14, z15, z14 + M14, M14 + z15);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    zb2 zb2Var3 = fc2Var.fb;
                                    if (zb2Var3 != null && zb2Var3.J1() != null && fc2Var.fb.J1().g(fc2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        nlVar2.setAlpha(f4);
                                        if (fc2Var.x()) {
                                            fc2Var.xb = nlVar2.g(canvas2);
                                        } else {
                                            fc2Var.xb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (fc2Var.Q5.t2()) {
                                            imageReceiver.setAlpha(f4);
                                            fc2Var.N0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        nlVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (fc2Var.x()) {
                                            fc2Var.xb = nlVar2.g(canvas2);
                                        } else {
                                            fc2Var.xb = true;
                                        }
                                        if (fc2Var.Q5.t2()) {
                                            fc2Var.N0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (mc2Var2 == null || !mc2Var2.h) {
                                    f13 = 6.0f;
                                    u = jl9.u(nlVar2.O0, hl.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    u = jl9.u(mc2Var2.q0, hl.M(6.0f), f27, i19);
                                }
                                i10 = (int) u;
                                if (fc2Var.Q5.O3()) {
                                    TextPaint textPaint = xrb.Y2;
                                    int i30 = xrb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(fn2.o(fc2Var.a2(i30), i31));
                                    xrb.Z2.setColor(fn2.o(fc2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = xrb.Y2;
                                    int i32 = xrb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(fn2.o(fc2Var.a2(i32), i33));
                                    xrb.Z2.setColor(fn2.o(fc2Var.a2(i32), i33));
                                }
                                if (fc2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += hl.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - hl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(hl.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - hl.M(20.0f)) - this.f) - this.g : 0), (i10 - hl.M(3.0f)) + (!mc2Var2.s2 ? (-mc2Var2.k0) + mc2Var2.j0 : f12));
                                    TextPaint paint = fc2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    hta.g(canvas2, fc2Var.o2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += fc2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += hl.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - hl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(hl.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - hl.M(20.0f)) - this.d) - this.e : 0), (i10 - hl.M(3.0f)) + (!mc2Var2.s2 ? (-mc2Var2.k0) + mc2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    hta.g(canvas2, this.i);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (fc2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += hl.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - hl.M(1.0f);
                                    }
                                    fc2Var.Y1 = i34 - hl.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(hl.M(f10) + i12 + (Math.abs(fc2Var.c2) > 1 ? ((i14 - hl.M(20.0f)) - fc2Var.b2) - fc2Var.c2 : 0), fc2Var.Y1 + (!mc2Var2.s2 ? (-mc2Var2.k0) + mc2Var2.j0 : f12));
                                    if (fc2Var.y0 == -10 && fc2Var.u4.g(canvas2)) {
                                        fc2Var.invalidate();
                                    }
                                    fc2Var.o1(canvas2, -2);
                                    zb2 zb2Var4 = fc2Var.fb;
                                    if (zb2Var4 != null && zb2Var4.l2() != null && fc2Var.getDelegate().l2().y(fc2Var.Q5)) {
                                        fc2Var.fb.l2().X(fc2Var.Q5.O3(), fc2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = fc2Var.p2.getPaint();
                                    if (z3 && (a77Var = fc2Var.Q5) != null && !a77Var.O3() && (qe9Var2 = fc2Var.o8) != null) {
                                        paint3.linkColor = qe9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    hta.g(canvas2, fc2Var.p2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = fc2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    mc2Var = mc2Var2;
                                    nlVar = nlVar2;
                                    hm.drawAnimatedEmojis(canvas2, staticLayout2, fc2Var.Pa, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, fc2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = fc2Var.a2(fc2Var.Q5.O3() ? xrb.Yc : xrb.Xc);
                                    i10 = fc2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    mc2Var = mc2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    nlVar = nlVar2;
                                }
                                int i35 = i11;
                                if (fc2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += hl.M(f14);
                                    }
                                    int M15 = i15 - hl.M(17.0f);
                                    if (fc2Var.x1) {
                                        nlVar.L0 = ((i12 + i15) - nlVar.N0) - hl.M(f13);
                                        nlVar.M0 = i35;
                                    } else {
                                        nlVar.L0 = i12 + (fc2Var.U1 ? -hl.M(6.3f) : hl.M(f10));
                                        nlVar.M0 = i10;
                                    }
                                    if (mc2Var != null && mc2Var.t1) {
                                        if (!fc2Var.x1 && fc2Var.M1 != 1) {
                                            nlVar.l0((int) hl.S1(mc2Var.p1, M15, mc2Var.L1));
                                        }
                                        nlVar.L0 = hl.S1(mc2Var.r1, nlVar.r(), mc2Var.L1) - (nlVar.N0 / f14);
                                        nlVar.M0 = hl.S1(mc2Var.s1, nlVar.s(), mc2Var.L1) - (nlVar.O0 / f14);
                                    } else if (!fc2Var.x1 && (b5 = fc2Var.M1) != 7 && b5 != 1) {
                                        nlVar.l0(M15);
                                    }
                                    if (fc2Var.x1 || !fc2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = hl.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int z16 = (int) dp1.z(nlVar.N0, f46, f16, nlVar.L0);
                                        fc2Var.K3 = z16;
                                        int z17 = (int) dp1.z(nlVar.O0, f46, f16, nlVar.M0);
                                        fc2Var.L3 = z17;
                                        radialProgress2.p(z16, z17, z16 + M16, M16 + z17);
                                    }
                                    if (fc2Var.Lb && MediaController.z().H(fc2Var.Q5) && (ixVar = MediaController.z().M0) != null && ixVar.d && canvas2.isHardwareAccelerated()) {
                                        fc2Var.xb = true;
                                        fc2Var.S9 = true;
                                    } else {
                                        zb2 zb2Var5 = fc2Var.fb;
                                        if (zb2Var5 == null || zb2Var5.J1() == null || !fc2Var.fb.J1().g(fc2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                nlVar.setAlpha(f15);
                                                if (fc2Var.x()) {
                                                    fc2Var.xb = nlVar.g(canvas2);
                                                } else {
                                                    fc2Var.xb = true;
                                                }
                                                if (fc2Var.Q5.t2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    fc2Var.N0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                nlVar.setAlpha(f24);
                                            } else {
                                                if (fc2Var.x()) {
                                                    fc2Var.xb = nlVar.g(canvas2);
                                                } else {
                                                    fc2Var.xb = true;
                                                }
                                                if (fc2Var.Q5.t2()) {
                                                    fc2Var.N0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = fc2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    fc2Var.M3 = (int) (nlVar.L0 + hl.M(8.0f));
                                    int M17 = (int) (nlVar.M0 + hl.M(8.0f));
                                    fc2Var.N3 = M17;
                                    RadialProgress2 radialProgress22 = fc2Var.R0;
                                    int i36 = fc2Var.M3;
                                    radialProgress22.p(i36, M17, hl.M(24.0f) + i36, hl.M(24.0f) + fc2Var.N3);
                                }
                                Paint c2 = fc2Var.c2("paintChatTimeBackground");
                                if (this.h == null && nlVar.R0) {
                                    int M18 = (int) (((nlVar.L0 + nlVar.N0) - hl.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((nlVar.M0 + nlVar.O0) - hl.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - hl.M(f9), M19 - hl.M(1.5f), hl.M(f9) + this.c + M18, hl.M(14.5f) + M19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * fc2Var.l4));
                                    xrb.J2.setAlpha((int) (fc2Var.l4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, hl.M(f9), hl.M(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    xrb.J2.setAlpha(lq7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (fc2Var.q2 != null && ((!(z5 = fc2Var.O1) || nlVar.R0) && fc2Var.A2 == 0)) {
                                    if (fc2Var.T1 && !fc2Var.U1 && fc2Var.M1 != 8) {
                                        i17 = (int) (((nlVar.L0 + nlVar.N0) - hl.M(f17)) - fc2Var.Z1);
                                        i10 = (int) ((nlVar.M0 + nlVar.O0) - hl.M(f19));
                                        rectF3.set(i17 - hl.M(f9), i10 - hl.M(f20), hl.M(f9) + fc2Var.Z1 + i17, hl.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, hl.M(f9), hl.M(f9), fc2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (nlVar.L0 + hl.M(8.5f));
                                        i10 = (int) (nlVar.M0 + hl.M(f13));
                                        rectF3.set(M20 - hl.M(f9), i10 - hl.M(f20), hl.M(f9) + fc2Var.Z1 + M20, hl.M(fc2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, hl.M(f9), hl.M(f9), c2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (fc2Var.U1) {
                                        if (fc2Var.O1) {
                                            xrb.L2.setColor(fc2Var.a2(xrb.Ad));
                                        } else if (fc2Var.Q5.O3()) {
                                            xrb.L2.setColor(fc2Var.a2(xrb.Wc));
                                        } else {
                                            xrb.L2.setColor(fc2Var.a2(xrb.Vc));
                                        }
                                    }
                                    fc2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                fc2Var.C1(canvas2, fc2Var.o8.h());
                                int i37 = i12;
                                fc2Var.P.b(canvas2, fc2Var.hb, i37, fc2Var.dc);
                                fc2Var.Q.b(canvas2, fc2Var.hb, i37, fc2Var.dc);
                                if (fc2Var.u2) {
                                    if (fc2Var.Q5.O3()) {
                                        int a22 = fc2Var.a2(xrb.Ob);
                                        if (fc2Var.m8 == null) {
                                            if (fc2Var.y2 == 27) {
                                                b22 = fc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                fc2Var.m8 = b22;
                                            } else {
                                                b22 = fc2Var.b2("drawableMsgOutInstant");
                                                fc2Var.m8 = b22;
                                            }
                                            fc2Var.l8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (fc2Var.l8 != a22) {
                                            Drawable drawable2 = fc2Var.m8;
                                            fc2Var.l8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = fc2Var.m8;
                                        xrb.M2.setColor(a22);
                                        xrb.Y1.setColor(xrb.p1(0.1f, a22));
                                        dd6 dd6Var2 = this.s;
                                        if (dd6Var2 != null) {
                                            dd6Var2.g(xrb.p1(0.1f, a22), xrb.p1(0.3f, a22), xrb.p1(0.3f, a22), xrb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = fc2Var.a2(xrb.Bd);
                                        if (fc2Var.o8 != null && !fc2Var.Q5.F4()) {
                                            a23 = fc2Var.o8.h();
                                        }
                                        if (fc2Var.m8 == null) {
                                            byte b9 = fc2Var.y2;
                                            if (b9 == 16) {
                                                mutate = fc2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                fc2Var.m8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = fc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                fc2Var.m8 = mutate;
                                            } else {
                                                mutate = fc2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                fc2Var.m8 = mutate;
                                            }
                                            fc2Var.l8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (fc2Var.l8 != a23) {
                                            Drawable drawable3 = fc2Var.m8;
                                            fc2Var.l8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = fc2Var.m8;
                                        xrb.M2.setColor(a23);
                                        xrb.Y1.setColor(xrb.p1(0.1f, a23));
                                        dd6 dd6Var3 = this.s;
                                        if (dd6Var3 != null) {
                                            dd6Var3.g(xrb.p1(0.1f, a23), xrb.p1(0.3f, a23), xrb.p1(0.3f, a23), xrb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = hl.M(14.0f) + i13 + i25;
                                        int alpha7 = xrb.M2.getAlpha();
                                        xrb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(hl.M(f10) + i37, hl.M(f18) + r3, (i37 + i15) - hl.M(7.0f), Math.max(1, hl.M(0.66f)) + hl.M(f18) + r3, xrb.M2);
                                        canvas2 = canvas;
                                        xrb.M2.setAlpha(alpha7);
                                        byte b10 = fc2Var.y2;
                                        float M22 = hl.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + fc2Var.s2;
                                        float z18 = dp1.z(i15, M22, f18, f5);
                                        byte b11 = fc2Var.y2;
                                        if (b11 == 0) {
                                            float M23 = hl.M(1.0f) + M21;
                                            int M24 = hl.M(9.0f);
                                            int M25 = hl.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) z18;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = hl.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) z18;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = hl.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                z18 -= hl.M(11.0f);
                                                float M26 = M22 + z18 + hl.M(f9);
                                                float M27 = M21 - hl.M(2.0f);
                                                int M28 = hl.M(18.0f);
                                                int M29 = hl.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (fc2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(z18 - fc2Var.t2, M21);
                                                hta.g(canvas2, fc2Var.r2);
                                                canvas2.restore();
                                            }
                                        }
                                        z18 += M4;
                                        if (fc2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (fc2Var.Q5.F4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = hl.M(f10) + i44;
                                        dd6 dd6Var4 = this.s;
                                        if (dd6Var4 != null && !z2 && !dd6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        dd6 dd6Var5 = this.s;
                                        if (dd6Var5 == null) {
                                            if (z2) {
                                                dd6 dd6Var6 = new dd6();
                                                this.s = dd6Var6;
                                                dd6Var6.x.setStrokeWidth(hl.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (dd6Var5.c() || this.s.d())) {
                                            dd6 dd6Var7 = this.s;
                                            f22 = 9.0f;
                                            dd6Var7.b = -1L;
                                            dd6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, fc2Var.D2 + i37, hl.M(36.0f) + M30);
                                            float a3 = fc2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            fc2Var.L2[0] = 0;
                                            fc2Var.B0(0);
                                            fc2Var.J2[0].setBounds(i37, M30, fc2Var.D2 + i37, hl.M(36.0f) + M30);
                                            fc2Var.J2[0].draw(canvas2);
                                            dd6Var = this.s;
                                            if (dd6Var != null || dd6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                fc2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, hl.M(f23), hl.M(f23), xrb.Y1);
                                            b4 = fc2Var.y2;
                                            if (b4 != 0) {
                                                int M31 = ((fc2Var.C2 + fc2Var.B2) + i37) - hl.M(15.0f);
                                                int M32 = hl.M(11.5f) + M30;
                                                int M33 = hl.M(f22);
                                                int M34 = hl.M(13.0f);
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
                                                this.u.setColor(xrb.M2.getColor());
                                                this.u.setStrokeWidth(hl.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - hl.M(11.0f), rectF8.top + hl.M(f23));
                                                this.t.lineTo(rectF8.right - hl.M(f23), rectF8.top + hl.M(f23));
                                                this.t.lineTo(rectF8.right - hl.M(f23), rectF8.top + hl.M(11.0f));
                                                this.t.moveTo(rectF8.right - hl.O(11.66f), rectF8.top + hl.M(11.66f));
                                                this.t.lineTo(rectF8.right - hl.M(f23), rectF8.top + hl.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (fc2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(fc2Var.B2 + i37, hl.M(10.5f) + M30);
                                                hta.g(canvas2, fc2Var.r2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, fc2Var.D2 + i37, hl.M(36.0f) + M30);
                                        float a32 = fc2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        fc2Var.L2[0] = 0;
                                        fc2Var.B0(0);
                                        fc2Var.J2[0].setBounds(i37, M30, fc2Var.D2 + i37, hl.M(36.0f) + M30);
                                        fc2Var.J2[0].draw(canvas2);
                                        dd6Var = this.s;
                                        if (dd6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, hl.M(f23), hl.M(f23), xrb.Y1);
                                        b4 = fc2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (fc2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (mc2Var2 != null && mc2Var2.t1) {
                                i10 = (int) se4.A(f8, mc2Var2.L1, (i10 != i29 ? hl.M(2.0f) : i8) + mc2Var2.q1 + hl.M(6.0f), i10);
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
                        if (fc2Var.Q5.O3()) {
                        }
                        if (fc2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (fc2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (fc2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = fc2Var.M1;
                        if (b3 != 4) {
                        }
                        fc2Var.M3 = (int) (nlVar.L0 + hl.M(8.0f));
                        int M172 = (int) (nlVar.M0 + hl.M(8.0f));
                        fc2Var.N3 = M172;
                        RadialProgress2 radialProgress222 = fc2Var.R0;
                        int i362 = fc2Var.M3;
                        radialProgress222.p(i362, M172, hl.M(24.0f) + i362, hl.M(24.0f) + fc2Var.N3);
                        Paint c22 = fc2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (fc2Var.q2 != null) {
                            if (fc2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (fc2Var.U1) {
                            }
                            fc2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        fc2Var.C1(canvas2, fc2Var.o8.h());
                        int i372 = i12;
                        fc2Var.P.b(canvas2, fc2Var.hb, i372, fc2Var.dc);
                        fc2Var.Q.b(canvas2, fc2Var.hb, i372, fc2Var.dc);
                        if (fc2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    V1 = fc2Var.q0 - hl.M(2.0f);
                    i2 = fc2Var.p0;
                    M3 = hl.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = fc2Var.W1;
            if (mc2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            qe9Var = fc2Var.o8;
            if (qe9Var == null) {
            }
            xrb.Y2.setColor(qe9Var.a(fc2Var.Q5, fc2Var.wa, fc2Var.xa, fc2Var.dc, 3));
            qe9 qe9Var32 = fc2Var.o8;
            byte b72 = fc2Var.y2;
            qe9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (fc2Var.Q5.q4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            zb2 zb2Var6 = fc2Var.fb;
            if (zb2Var6 == null) {
            }
            if (fc2Var.U1) {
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
            if (fc2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (fc2Var.g2 == null) {
            }
            if (!fc2Var.T1) {
            }
            i9 = jl9.v(4.0f, fc2Var.Q5.V5(mc2Var2), i9);
            i10 = jl9.v(4.0f, fc2Var.Q5.V5(mc2Var2), i10);
            int i292 = i9;
            if (fc2Var.O1) {
                if (fc2Var.x1) {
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
            if (fc2Var.Q5.O3()) {
            }
            if (fc2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (fc2Var.p2 != null) {
            }
            int i3522 = i11;
            if (fc2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = fc2Var.M1;
            if (b3 != 4) {
            }
            fc2Var.M3 = (int) (nlVar.L0 + hl.M(8.0f));
            int M1722 = (int) (nlVar.M0 + hl.M(8.0f));
            fc2Var.N3 = M1722;
            RadialProgress2 radialProgress2222 = fc2Var.R0;
            int i3622 = fc2Var.M3;
            radialProgress2222.p(i3622, M1722, hl.M(24.0f) + i3622, hl.M(24.0f) + fc2Var.N3);
            Paint c222 = fc2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (fc2Var.q2 != null) {
            }
            fc2Var.C1(canvas2, fc2Var.o8.h());
            int i3722 = i12;
            fc2Var.P.b(canvas2, fc2Var.hb, i3722, fc2Var.dc);
            fc2Var.Q.b(canvas2, fc2Var.hb, i3722, fc2Var.dc);
            if (fc2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
