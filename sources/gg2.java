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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gg2 {
    public final dg2 a;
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
    public pu7 q;
    public int r;
    public ao6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public t71 w;
    public k3a x;

    public gg2(dg2 dg2Var) {
        this.a = dg2Var;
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
    /* JADX WARN: Removed duplicated region for block: B:512:0x130b  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x1310  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x1459  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x1475  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x130d  */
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
        int Y1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        sr9 sr9Var;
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
        kg2 kg2Var;
        int i15;
        RectF rectF2;
        int i16;
        rf2 rf2Var;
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
        ao6 ao6Var;
        float f23;
        byte b4;
        int M4;
        Drawable f24;
        boolean z5;
        int i17;
        byte b5;
        float f25;
        iz izVar;
        qh7 qh7Var;
        sr9 sr9Var2;
        float f26;
        ImageReceiver imageReceiver3;
        int i18;
        float f27;
        int i19;
        float f28;
        float f29;
        float f30;
        float f31;
        int i20;
        float f32;
        byte b6;
        iz izVar2;
        float f33;
        float f34;
        float f35;
        float f36;
        float f37;
        int i21;
        Canvas canvas2 = canvas;
        dg2 dg2Var = this.a;
        RadialProgress2 radialProgress2 = dg2Var.T0;
        ImageReceiver imageReceiver4 = dg2Var.Y0;
        RectF rectF4 = dg2Var.P2;
        RectF rectF5 = dg2Var.i4;
        kg2 kg2Var2 = dg2Var.Hb;
        rf2 rf2Var2 = dg2Var.X0;
        if (dg2Var.W5.C4() || dg2Var.W5.S4() || dg2Var.U1 || dg2Var.W1 || dg2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((dg2Var.getBackgroundDrawableRight() + (kg2Var2 != null ? kg2Var2.i0 : 0.0f)) - cn.M(10 + ((!dg2Var.W5.a4() || dg2Var.I6 || dg2Var.M) ? 0 : 6))) - dg2Var.getExtraTextX();
            if (dg2Var.W1) {
                Y1 = cn.M(14.0f) + dg2Var.tb;
                M2 = dg2Var.s0 - cn.M(10.0f);
            } else {
                if (dg2Var.X1) {
                    Y1 = dg2Var.tb + cn.M(14.0f);
                    i2 = dg2Var.s0;
                    M3 = cn.M(1.0f);
                } else {
                    if (!dg2Var.W5.C4()) {
                        if (dg2Var.W5.a4()) {
                            i = dg2Var.getExtraTextX() + cn.M(12.0f) + dg2Var.V6;
                            f2 = 1.0f;
                            if (dg2Var.W5.D == 19) {
                                i -= Math.max(0, (cn.M(14.0f) + (Math.max(dg2Var.f8, dg2Var.h8) + i)) - cn.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = dg2Var.I6;
                            int i22 = dg2Var.V6;
                            if (z6) {
                                M = cn.M(12.0f) + i22;
                                extraTextX = dg2Var.getExtraTextX();
                            } else {
                                M = cn.M(dg2Var.M ? 12.0f : 18.0f) + i22;
                                extraTextX = dg2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + kg2Var2.h0)) - cn.M(1.33f);
                        int i23 = dg2Var.t0;
                        Y1 = kg2Var2.u2 ? cn.Y1(kg2Var2.N1, kg2Var2.t2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = dg2Var.Z1;
                        if (kg2Var2 == null && kg2Var2.L1) {
                            i4 = M2;
                            i24 = cn.Y1(kg2Var2.N1, kg2Var2.K1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        sr9Var = dg2Var.w8;
                        if (sr9Var == null) {
                            sr9Var = new sr9(dg2Var);
                            dg2Var.w8 = sr9Var;
                        }
                        d7c.S2.setColor(sr9Var.a(dg2Var.W5, dg2Var.Ia, dg2Var.Ja, dg2Var.pc, 3));
                        sr9 sr9Var3 = dg2Var.w8;
                        byte b7 = dg2Var.B2;
                        sr9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (dg2Var.W5.C4() || dg2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !dg2Var.x2 || (b = dg2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = dg2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!dg2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || dg2Var.A1 || b == 26);
                        wf2 wf2Var = dg2Var.rb;
                        z = wf2Var == null && wf2Var.f1(dg2Var, 2);
                        if (!dg2Var.X1 || dg2Var.W5.H3() || dg2Var.W5.S4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = Y1;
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
                                f33 = 2.0f;
                                this.w = new t71(dg2Var, 2.0f, 2.0f);
                            } else {
                                f33 = 2.0f;
                            }
                            canvas2.save();
                            float f38 = f33;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f38) + f3, ((i25 + (dg2Var.x2 ? cn.M(42.0f) : 0)) / f38) + Y1);
                            RectF rectF6 = cn.P;
                            rectF6.set(f3, Y1 - cn.M(6.0f), i4 + i3, Y1 + i25 + (dg2Var.x2 ? cn.M(42.0f) : 0));
                            dg2Var.w8.o(z);
                            float floor = (float) Math.floor(xwa.U0 / (dg2Var.W5.C4() ? f38 : 3.0f));
                            sr9 sr9Var4 = dg2Var.w8;
                            if (z8) {
                                boolean z10 = kg2Var2.v1;
                                boolean z11 = dg2Var.A1;
                                if (z10) {
                                    f36 = kg2Var2.N1;
                                    if (!z11) {
                                        f36 = f2 - f36;
                                    }
                                } else {
                                    f36 = z11 ? f2 : 0.0f;
                                }
                                float f39 = f2 - f36;
                                f34 = floor;
                                float M5 = cn.M(18.0f) + rf2Var2.R0;
                                StaticLayout staticLayout = dg2Var.j2;
                                if (staticLayout != null) {
                                    f37 = f39;
                                    i21 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                                } else {
                                    f37 = f39;
                                    i21 = 0;
                                }
                                f35 = (M5 + i21) * f37;
                            } else {
                                f34 = floor;
                                f35 = 0.0f;
                            }
                            sr9Var4.j(f35);
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f40 = f34;
                            f6 = 10.0f;
                            sr9Var4.c(f40, f34, f34, f, canvas, rectF6);
                            int i26 = dg2Var.w8.x;
                            k3a k3aVar = this.x;
                            if (k3aVar == null) {
                                dg2Var.qb = i26;
                                k3a W = d7c.W(i26, 0, 0);
                                this.x = W;
                                W.setCallback(dg2Var);
                                d7c.E1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(dg2Var);
                            } else if (dg2Var.qb != i26) {
                                dg2Var.qb = i26;
                                d7c.G1(k3aVar, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            dg2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            dg2Var.w8.g(f40, f40, f40, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (dg2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - cn.M(17.0f);
                            if (dg2Var.A1) {
                                rf2Var2.O0 = ((i7 + i5) - rf2Var2.Q0) - cn.M(6.0f);
                                rf2Var2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                rf2Var2.O0 = (dg2Var.X1 ? -cn.M(6.3f) : cn.M(f6)) + i7;
                                i9 = i6;
                                rf2Var2.P0 = i9;
                            }
                            if (kg2Var2 == null || !kg2Var2.v1) {
                                f32 = 2.0f;
                                if (!dg2Var.A1 && (b6 = dg2Var.P1) != 7 && b6 != b2) {
                                    rf2Var2.k0(M6);
                                }
                            } else {
                                if (!dg2Var.A1 && dg2Var.P1 != b2) {
                                    rf2Var2.k0((int) cn.V1(kg2Var2.r1, M6, kg2Var2.N1));
                                }
                                rf2Var2.O0 = cn.V1(kg2Var2.t1, rf2Var2.q(), kg2Var2.N1) - (rf2Var2.Q0 / 2.0f);
                                f32 = 2.0f;
                                rf2Var2.P0 = cn.V1(kg2Var2.u1, rf2Var2.r(), kg2Var2.N1) - (rf2Var2.R0 / 2.0f);
                            }
                            if (!dg2Var.A1 && dg2Var.B1) {
                                int M7 = cn.M(48.0f);
                                float f41 = M7;
                                float f42 = f32;
                                int x = (int) bs1.x(rf2Var2.Q0, f41, f42, rf2Var2.O0);
                                dg2Var.Q3 = x;
                                int x2 = (int) bs1.x(rf2Var2.R0, f41, f42, rf2Var2.P0);
                                dg2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (dg2Var.Xb && MediaController.x().H(dg2Var.W5) && (izVar2 = MediaController.x().P0) != null && izVar2.d && canvas2.isHardwareAccelerated()) {
                                dg2Var.Jb = true;
                                dg2Var.aa = true;
                            } else {
                                wf2 wf2Var2 = dg2Var.rb;
                                if (wf2Var2 == null || wf2Var2.G1() == null || !dg2Var.rb.G1().g(dg2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        rf2Var2.setAlpha(f4);
                                        if (dg2Var.t()) {
                                            dg2Var.Jb = rf2Var2.g(canvas2);
                                        } else {
                                            dg2Var.Jb = true;
                                        }
                                        if (dg2Var.W5.C2()) {
                                            imageReceiver4.setAlpha(f4);
                                            dg2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        rf2Var2.setAlpha(1.0f);
                                    } else {
                                        if (dg2Var.t()) {
                                            dg2Var.Jb = rf2Var2.g(canvas2);
                                        } else {
                                            dg2Var.Jb = true;
                                        }
                                        if (dg2Var.W5.C2()) {
                                            dg2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (rf2Var2.R0 + cn.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (rf2Var2.R0 + cn.M(6.0f) + i9);
                        }
                        if (dg2Var.j2 == null) {
                            if (dg2Var.k2 != null) {
                                i10 += cn.M(f7);
                            }
                            int M8 = i10 - cn.M(f7);
                            int alpha = d7c.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                d7c.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(dg2Var.g2) > f8) {
                                f31 = ((i5 - cn.M(dg2Var.X1 ? 0.0f : 20.0f)) - dg2Var.i2) - dg2Var.g2;
                            } else {
                                f31 = 0.0f;
                            }
                            float f43 = f5;
                            float M9 = f31 + (dg2Var.X1 ? i8 : cn.M(f6)) + f43;
                            i11 = M8;
                            canvas2.translate(M9, i10 - cn.M(f8));
                            dg2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (dg2Var.k2 != null) {
                                float M10 = M9 + dg2Var.h2 + cn.M(12.0f);
                                dg2Var.n2 = M10;
                                dg2Var.o2 = i10;
                                i20 = i10;
                                f5 = f43;
                                rectF5.set(M10 - cn.M(6.0f), dg2Var.o2 - cn.M(2.0f), dg2Var.n2 + dg2Var.l2 + cn.M(6.0f), dg2Var.o2 + dg2Var.m2 + cn.M(2.0f));
                                t71 t71Var = dg2Var.q2;
                                if (t71Var == null) {
                                    t71Var = new t71(dg2Var);
                                    dg2Var.q2 = t71Var;
                                }
                                float a2 = t71Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                d7c.G2.setColor(d7c.S2.getColor());
                                int alpha2 = d7c.G2.getAlpha();
                                d7c.G2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), d7c.G2);
                                d7c.G2.setAlpha(alpha2);
                                d7c.W2.setColor(d7c.S2.getColor());
                                d7c.W2.setAlpha(d7c.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(dg2Var.n2, dg2Var.o2);
                                dg2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f43;
                            }
                            i10 = dg2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            d7c.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!dg2Var.W1 || dg2Var.X1) && dg2Var.W5.k6(kg2Var2) != 0) {
                            i9 = hd9.v(4.0f, dg2Var.W5.k6(kg2Var2), i9);
                            i10 = hd9.v(4.0f, dg2Var.W5.k6(kg2Var2), i10);
                        }
                        int i29 = i9;
                        if (dg2Var.R1 && z8) {
                            if (dg2Var.A1) {
                                float f44 = (kg2Var2 == null || !kg2Var2.v1) ? 1.0f : kg2Var2.N1;
                                if (i10 != i29) {
                                    i10 = (int) ((cn.M(2.0f) * f44) + i10);
                                }
                                int M11 = i5 - cn.M(17.0f);
                                f9 = 4.0f;
                                if (dg2Var.A1 || dg2Var.B2 != 17) {
                                    f26 = f44;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f27 = 0.0f;
                                } else {
                                    Rect rect = cn.Q;
                                    int M12 = cn.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f45 = f6;
                                    i18 = i29;
                                    f10 = f45;
                                    rect.set(M12, i10, hd9.v(f45, i7, M11), ((int) rf2Var2.R0) + i10);
                                    RectF rectF7 = cn.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = dg2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f26 = f44;
                                            i12 = i7;
                                            if (rf2Var2.m() != null) {
                                                int[] b8 = t6f.b(rf2Var2.m(), d7c.i1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = dg2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f26 = f44;
                                            TLRPC.PhotoSize photoSize3 = dg2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f26 = f44;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = dg2Var.da;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            dg2Var.da = new Path();
                                        }
                                        dg2Var.da.addRoundRect(rectF7, cn.M(4.0f), cn.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(dg2Var.da);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f27 = (((dg2Var.G2 - rf2Var2.Q0) - cn.M(f10)) - (kg2Var2 == null ? 0.0f : dg2Var.W5.a4() ? kg2Var2.h0 : -kg2Var2.i0)) / 2.0f;
                                }
                                if (dg2Var.D2 != 0) {
                                    float M13 = cn.M(f10) + i12;
                                    rf2Var2.O0 = bs1.x(this.r, rf2Var2.Q0, 2.0f, f27 + M13);
                                    float f46 = i10;
                                    rf2Var2.P0 = f46;
                                    rectF5.set(M13, f46, r5 + r10, rf2Var2.w());
                                    d7c.G2.setColor(mr2.p(dg2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, cn.M(4.0f), cn.M(4.0f), d7c.G2);
                                } else {
                                    rf2Var2.O0 = f27 + f5 + cn.M(f10);
                                    rf2Var2.P0 = i10;
                                }
                                if (dg2Var.B2 != 17) {
                                    if (kg2Var2 != null && kg2Var2.v1) {
                                        if (!dg2Var.A1 && dg2Var.P1 != 1) {
                                            rf2Var2.k0((int) cn.V1(kg2Var2.r1, M11, kg2Var2.N1));
                                        }
                                        rf2Var2.O0 = cn.V1(kg2Var2.t1, rf2Var2.q(), kg2Var2.N1) - (rf2Var2.Q0 / 2.0f);
                                        rf2Var2.P0 = cn.V1(kg2Var2.u1, rf2Var2.r(), kg2Var2.N1) - (rf2Var2.R0 / 2.0f);
                                    } else if (!dg2Var.A1 && dg2Var.P1 != 1) {
                                        rf2Var2.k0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(rf2Var2.O0, rf2Var2.P0, rf2Var2.v(), rf2Var2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        d7c.G2.setShader(null);
                                        d7c.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            d7c.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = sg0.d(sg0.c(cn.u1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        d7c.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            d7c.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        pu7 pu7Var = new pu7(this.j, this.l, this.m, this.n);
                                        this.q = pu7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            rf2Var2.V(pu7Var.h);
                                        }
                                        if (!rf2Var2.C()) {
                                            pu7 pu7Var2 = this.q;
                                            pu7Var2.U = cn.M(4.0f);
                                            pu7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    pu7 pu7Var3 = this.q;
                                    if (pu7Var3 != null) {
                                        pu7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f28 = f26;
                                    } else if (dg2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f28 = f26;
                                        canvas2.drawRect(rf2Var2.O0, rf2Var2.P0, rf2Var2.v(), rf2Var2.w(), d7c.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f28 = f26;
                                        canvas2.drawRoundRect(rectF5, cn.M(4.0f), cn.M(4.0f), d7c.G2);
                                    }
                                    d7c.G2.setShader(null);
                                    d7c.G2.setAlpha(v28.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f28 = f26;
                                    f12 = 0.0f;
                                }
                                if (dg2Var.R1 && dg2Var.x2 && dg2Var.B2 != 9) {
                                    if (dg2Var.B1) {
                                        int M14 = cn.M(48.0f);
                                        float f47 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) bs1.x(rf2Var2.Q0, f47, 2.0f, rf2Var2.O0);
                                        dg2Var.Q3 = x3;
                                        int x4 = (int) bs1.x(rf2Var2.R0, f47, 2.0f, rf2Var2.P0);
                                        dg2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    wf2 wf2Var3 = dg2Var.rb;
                                    if (wf2Var3 != null && wf2Var3.G1() != null && dg2Var.rb.G1().g(dg2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        rf2Var2.setAlpha(f4);
                                        if (dg2Var.t()) {
                                            dg2Var.Jb = rf2Var2.g(canvas2);
                                        } else {
                                            dg2Var.Jb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (dg2Var.W5.C2()) {
                                            imageReceiver.setAlpha(f4);
                                            dg2Var.O0(canvas2);
                                            f30 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f30 = 1.0f;
                                        }
                                        rf2Var2.setAlpha(f30);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (dg2Var.t()) {
                                            dg2Var.Jb = rf2Var2.g(canvas2);
                                        } else {
                                            dg2Var.Jb = true;
                                        }
                                        if (dg2Var.W5.C2()) {
                                            dg2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (kg2Var2 == null || !kg2Var2.h) {
                                    f13 = 6.0f;
                                    f29 = bxb.f(rf2Var2.R0, cn.M(6.0f), f28, i19);
                                } else {
                                    f13 = 6.0f;
                                    f29 = bxb.f(kg2Var2.q0, cn.M(6.0f), f28, i19);
                                }
                                i10 = (int) f29;
                                if (dg2Var.W5.a4()) {
                                    TextPaint textPaint = d7c.S2;
                                    int i30 = d7c.Qc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(mr2.p(dg2Var.e2(i30), i31));
                                    d7c.T2.setColor(mr2.p(dg2Var.e2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = d7c.S2;
                                    int i32 = d7c.Pc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(mr2.p(dg2Var.e2(i32), i33));
                                    d7c.T2.setColor(mr2.p(dg2Var.e2(i32), i33));
                                }
                                if (dg2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += cn.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - cn.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(cn.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - cn.M(20.0f)) - this.f) - this.g : 0), (i10 - cn.M(3.0f)) + (!kg2Var2.u2 ? (-kg2Var2.k0) + kg2Var2.j0 : f12));
                                    TextPaint paint = dg2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    dg2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += dg2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += cn.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - cn.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(cn.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - cn.M(20.0f)) - this.d) - this.e : 0), (i10 - cn.M(3.0f)) + (!kg2Var2.u2 ? (-kg2Var2.k0) + kg2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (dg2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += cn.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - cn.M(1.0f);
                                    }
                                    dg2Var.b2 = i34 - cn.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(cn.M(f10) + i12 + (Math.abs(dg2Var.f2) > 1 ? ((i14 - cn.M(20.0f)) - dg2Var.e2) - dg2Var.f2 : 0), dg2Var.b2 + (!kg2Var2.u2 ? (-kg2Var2.k0) + kg2Var2.j0 : f12));
                                    if (dg2Var.B0 == -10 && dg2Var.A4.g(canvas2)) {
                                        dg2Var.invalidate();
                                    }
                                    dg2Var.p1(canvas2, -2);
                                    wf2 wf2Var4 = dg2Var.rb;
                                    if (wf2Var4 != null && wf2Var4.h2() != null && dg2Var.getDelegate().h2().y(dg2Var.W5)) {
                                        dg2Var.rb.h2().X(dg2Var.W5.a4(), dg2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = dg2Var.s2.getPaint();
                                    if (z3 && (qh7Var = dg2Var.W5) != null && !qh7Var.a4() && (sr9Var2 = dg2Var.w8) != null) {
                                        paint3.linkColor = sr9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    dg2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = dg2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    kg2Var = kg2Var2;
                                    rf2Var = rf2Var2;
                                    co.drawAnimatedEmojis(canvas2, staticLayout2, dg2Var.bb, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, dg2Var.O1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = dg2Var.e2(dg2Var.W5.a4() ? d7c.Sc : d7c.Rc);
                                    i10 = dg2Var.s2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    kg2Var = kg2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    rf2Var = rf2Var2;
                                }
                                int i35 = i11;
                                if (dg2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += cn.M(f14);
                                    }
                                    int M15 = i15 - cn.M(17.0f);
                                    if (dg2Var.A1) {
                                        rf2Var.O0 = ((i12 + i15) - rf2Var.Q0) - cn.M(f13);
                                        rf2Var.P0 = i35;
                                    } else {
                                        rf2Var.O0 = i12 + (dg2Var.X1 ? -cn.M(6.3f) : cn.M(f10));
                                        rf2Var.P0 = i10;
                                    }
                                    if (kg2Var != null && kg2Var.v1) {
                                        if (!dg2Var.A1 && dg2Var.P1 != 1) {
                                            rf2Var.k0((int) cn.V1(kg2Var.r1, M15, kg2Var.N1));
                                        }
                                        rf2Var.O0 = cn.V1(kg2Var.t1, rf2Var.q(), kg2Var.N1) - (rf2Var.Q0 / f14);
                                        rf2Var.P0 = cn.V1(kg2Var.u1, rf2Var.r(), kg2Var.N1) - (rf2Var.R0 / f14);
                                    } else if (!dg2Var.A1 && (b5 = dg2Var.P1) != 7 && b5 != 1) {
                                        rf2Var.k0(M15);
                                    }
                                    if (dg2Var.A1 || !dg2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = cn.M(48.0f);
                                        float f48 = M16;
                                        f16 = f14;
                                        int x5 = (int) bs1.x(rf2Var.Q0, f48, f16, rf2Var.O0);
                                        dg2Var.Q3 = x5;
                                        int x6 = (int) bs1.x(rf2Var.R0, f48, f16, rf2Var.P0);
                                        dg2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (dg2Var.Xb && MediaController.x().H(dg2Var.W5) && (izVar = MediaController.x().P0) != null && izVar.d && canvas2.isHardwareAccelerated()) {
                                        dg2Var.Jb = true;
                                        dg2Var.aa = true;
                                    } else {
                                        wf2 wf2Var5 = dg2Var.rb;
                                        if (wf2Var5 == null || wf2Var5.G1() == null || !dg2Var.rb.G1().g(dg2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                rf2Var.setAlpha(f15);
                                                if (dg2Var.t()) {
                                                    dg2Var.Jb = rf2Var.g(canvas2);
                                                } else {
                                                    dg2Var.Jb = true;
                                                }
                                                if (dg2Var.W5.C2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    dg2Var.O0(canvas2);
                                                    f25 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f25 = 1.0f;
                                                }
                                                rf2Var.setAlpha(f25);
                                            } else {
                                                if (dg2Var.t()) {
                                                    dg2Var.Jb = rf2Var.g(canvas2);
                                                } else {
                                                    dg2Var.Jb = true;
                                                }
                                                if (dg2Var.W5.C2()) {
                                                    dg2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = dg2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    dg2Var.S3 = (int) (rf2Var.O0 + cn.M(8.0f));
                                    int M17 = (int) (rf2Var.P0 + cn.M(8.0f));
                                    dg2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = dg2Var.U0;
                                    int i36 = dg2Var.S3;
                                    radialProgress22.o(i36, M17, cn.M(24.0f) + i36, cn.M(24.0f) + dg2Var.T3);
                                }
                                Paint g2 = dg2Var.g2("paintChatTimeBackground");
                                if (this.h == null && rf2Var.U0) {
                                    int M18 = (int) (((rf2Var.O0 + rf2Var.Q0) - cn.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((rf2Var.P0 + rf2Var.R0) - cn.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - cn.M(f9), M19 - cn.M(1.5f), cn.M(f9) + this.c + M18, cn.M(14.5f) + M19);
                                    int alpha6 = g2.getAlpha();
                                    g2.setAlpha((int) (alpha6 * dg2Var.r4));
                                    d7c.D2.setAlpha((int) (dg2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, cn.M(f9), cn.M(f9), g2);
                                    g2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    d7c.D2.setAlpha(v28.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (dg2Var.t2 != null && ((!(z5 = dg2Var.R1) || rf2Var.U0) && dg2Var.D2 == 0)) {
                                    if (dg2Var.W1 && !dg2Var.X1 && dg2Var.P1 != 8) {
                                        i17 = (int) (((rf2Var.O0 + rf2Var.Q0) - cn.M(f17)) - dg2Var.c2);
                                        i10 = (int) ((rf2Var.P0 + rf2Var.R0) - cn.M(f19));
                                        rectF3.set(i17 - cn.M(f9), i10 - cn.M(f20), cn.M(f9) + dg2Var.c2 + i17, cn.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, cn.M(f9), cn.M(f9), dg2Var.g2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (rf2Var.O0 + cn.M(8.5f));
                                        i10 = (int) (rf2Var.P0 + cn.M(f13));
                                        rectF3.set(M20 - cn.M(f9), i10 - cn.M(f20), cn.M(f9) + dg2Var.c2 + M20, cn.M(dg2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, cn.M(f9), cn.M(f9), g2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (dg2Var.X1) {
                                        if (dg2Var.R1) {
                                            d7c.F2.setColor(dg2Var.e2(d7c.ud));
                                        } else if (dg2Var.W5.a4()) {
                                            d7c.F2.setColor(dg2Var.e2(d7c.Qc));
                                        } else {
                                            d7c.F2.setColor(dg2Var.e2(d7c.Pc));
                                        }
                                    }
                                    dg2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                dg2Var.E1(canvas2, dg2Var.w8.h());
                                int i37 = i12;
                                dg2Var.S.b(canvas2, dg2Var.tb, i37, dg2Var.pc);
                                dg2Var.T.b(canvas2, dg2Var.tb, i37, dg2Var.pc);
                                if (dg2Var.x2) {
                                    if (dg2Var.W5.a4()) {
                                        int e2 = dg2Var.e2(d7c.Ib);
                                        if (dg2Var.u8 == null) {
                                            if (dg2Var.B2 == 27) {
                                                f24 = dg2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                dg2Var.u8 = f24;
                                            } else {
                                                f24 = dg2Var.f2("drawableMsgOutInstant");
                                                dg2Var.u8 = f24;
                                            }
                                            dg2Var.t8 = e2;
                                            f24.setColorFilter(new PorterDuffColorFilter(e2, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (dg2Var.t8 != e2) {
                                            Drawable drawable2 = dg2Var.u8;
                                            dg2Var.t8 = e2;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(e2, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = dg2Var.u8;
                                        d7c.G2.setColor(e2);
                                        d7c.W1.setColor(d7c.q1(0.1f, e2));
                                        ao6 ao6Var2 = this.s;
                                        if (ao6Var2 != null) {
                                            ao6Var2.h(d7c.q1(0.1f, e2), d7c.q1(0.3f, e2), d7c.q1(0.3f, e2), d7c.q1(1.2f, e2));
                                        }
                                    } else {
                                        int e22 = dg2Var.e2(d7c.vd);
                                        if (dg2Var.w8 != null && !dg2Var.W5.S4()) {
                                            e22 = dg2Var.w8.h();
                                        }
                                        if (dg2Var.u8 == null) {
                                            byte b9 = dg2Var.B2;
                                            if (b9 == 16) {
                                                mutate = dg2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                dg2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = dg2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                dg2Var.u8 = mutate;
                                            } else {
                                                mutate = dg2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                dg2Var.u8 = mutate;
                                            }
                                            dg2Var.t8 = e22;
                                            mutate.setColorFilter(new PorterDuffColorFilter(e22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (dg2Var.t8 != e22) {
                                            Drawable drawable3 = dg2Var.u8;
                                            dg2Var.t8 = e22;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(e22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = dg2Var.u8;
                                        d7c.G2.setColor(e22);
                                        d7c.W1.setColor(d7c.q1(0.1f, e22));
                                        ao6 ao6Var3 = this.s;
                                        if (ao6Var3 != null) {
                                            ao6Var3.h(d7c.q1(0.1f, e22), d7c.q1(0.3f, e22), d7c.q1(0.3f, e22), d7c.q1(1.2f, e22));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = cn.M(14.0f) + i13 + i25;
                                        int alpha7 = d7c.G2.getAlpha();
                                        d7c.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(cn.M(f10) + i37, cn.M(f18) + r3, (i37 + i15) - cn.M(7.0f), Math.max(1, cn.M(0.66f)) + cn.M(f18) + r3, d7c.G2);
                                        canvas2 = canvas;
                                        d7c.G2.setAlpha(alpha7);
                                        byte b10 = dg2Var.B2;
                                        float M22 = cn.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + dg2Var.v2;
                                        float x7 = bs1.x(i15, M22, f18, f5);
                                        byte b11 = dg2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = cn.M(1.0f) + M21;
                                            int M24 = cn.M(9.0f);
                                            int M25 = cn.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) x7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = cn.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) x7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = cn.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                x7 -= cn.M(11.0f);
                                                float M26 = M22 + x7 + cn.M(f9);
                                                float M27 = M21 - cn.M(2.0f);
                                                int M28 = cn.M(18.0f);
                                                int M29 = cn.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (dg2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - dg2Var.w2, M21);
                                                dg2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (dg2Var.u2 != null) {
                                        }
                                    } else {
                                        float f49 = f5;
                                        int i44 = i13 + i25;
                                        if (dg2Var.W5.S4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = cn.M(f10) + i44;
                                        ao6 ao6Var4 = this.s;
                                        if (ao6Var4 != null && !z2 && !ao6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        ao6 ao6Var5 = this.s;
                                        if (ao6Var5 == null) {
                                            if (z2) {
                                                ao6 ao6Var6 = new ao6();
                                                this.s = ao6Var6;
                                                ao6Var6.x.setStrokeWidth(cn.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (ao6Var5.c() || this.s.d())) {
                                            ao6 ao6Var7 = this.s;
                                            f22 = 9.0f;
                                            ao6Var7.b = -1L;
                                            ao6Var7.e();
                                            RectF rectF8 = rectF;
                                            rectF8.set(f49, M30, dg2Var.G2 + i37, cn.M(36.0f) + M30);
                                            float a3 = dg2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            dg2Var.O2[0] = 0;
                                            dg2Var.B0(0);
                                            dg2Var.M2[0].setBounds(i37, M30, dg2Var.G2 + i37, cn.M(36.0f) + M30);
                                            dg2Var.M2[0].draw(canvas2);
                                            ao6Var = this.s;
                                            if (ao6Var != null || ao6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.f(rectF8);
                                                f23 = f13;
                                                this.s.k(f23);
                                                this.s.draw(canvas2);
                                                dg2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, cn.M(f23), cn.M(f23), d7c.W1);
                                            b4 = dg2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((dg2Var.F2 + dg2Var.E2) + i37) - cn.M(15.0f);
                                                int M32 = cn.M(11.5f) + M30;
                                                int M33 = cn.M(f22);
                                                int M34 = cn.M(13.0f);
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
                                                this.u.setColor(d7c.G2.getColor());
                                                this.u.setStrokeWidth(cn.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - cn.M(11.0f), rectF8.top + cn.M(f23));
                                                this.t.lineTo(rectF8.right - cn.M(f23), rectF8.top + cn.M(f23));
                                                this.t.lineTo(rectF8.right - cn.M(f23), rectF8.top + cn.M(11.0f));
                                                this.t.moveTo(rectF8.right - cn.O(11.66f), rectF8.top + cn.M(11.66f));
                                                this.t.lineTo(rectF8.right - cn.M(f23), rectF8.top + cn.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (dg2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(dg2Var.E2 + i37, cn.M(10.5f) + M30);
                                                dg2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f49, M30, dg2Var.G2 + i37, cn.M(36.0f) + M30);
                                        float a32 = dg2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        dg2Var.O2[0] = 0;
                                        dg2Var.B0(0);
                                        dg2Var.M2[0].setBounds(i37, M30, dg2Var.G2 + i37, cn.M(36.0f) + M30);
                                        dg2Var.M2[0].draw(canvas2);
                                        ao6Var = this.s;
                                        if (ao6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, cn.M(f23), cn.M(f23), d7c.W1);
                                        b4 = dg2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (dg2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (kg2Var2 != null && kg2Var2.v1) {
                                i10 = (int) pl4.z(f8, kg2Var2.N1, (i10 != i29 ? cn.M(2.0f) : i8) + kg2Var2.s1 + cn.M(6.0f), i10);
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
                        if (dg2Var.W5.a4()) {
                        }
                        if (dg2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (dg2Var.s2 != null) {
                        }
                        int i352 = i11;
                        if (dg2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = dg2Var.P1;
                        if (b3 != 4) {
                        }
                        dg2Var.S3 = (int) (rf2Var.O0 + cn.M(8.0f));
                        int M172 = (int) (rf2Var.P0 + cn.M(8.0f));
                        dg2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = dg2Var.U0;
                        int i362 = dg2Var.S3;
                        radialProgress222.o(i362, M172, cn.M(24.0f) + i362, cn.M(24.0f) + dg2Var.T3);
                        Paint g22 = dg2Var.g2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (dg2Var.t2 != null) {
                            if (dg2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (dg2Var.X1) {
                            }
                            dg2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        dg2Var.E1(canvas2, dg2Var.w8.h());
                        int i372 = i12;
                        dg2Var.S.b(canvas2, dg2Var.tb, i372, dg2Var.pc);
                        dg2Var.T.b(canvas2, dg2Var.tb, i372, dg2Var.pc);
                        if (dg2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    Y1 = dg2Var.t0 - cn.M(2.0f);
                    i2 = dg2Var.s0;
                    M3 = cn.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = dg2Var.Z1;
            if (kg2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            sr9Var = dg2Var.w8;
            if (sr9Var == null) {
            }
            d7c.S2.setColor(sr9Var.a(dg2Var.W5, dg2Var.Ia, dg2Var.Ja, dg2Var.pc, 3));
            sr9 sr9Var32 = dg2Var.w8;
            byte b72 = dg2Var.B2;
            sr9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (dg2Var.W5.C4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            wf2 wf2Var6 = dg2Var.rb;
            if (wf2Var6 == null) {
            }
            if (dg2Var.X1) {
            }
            f4 = f;
            i5 = i3;
            i6 = Y1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (dg2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (dg2Var.j2 == null) {
            }
            if (!dg2Var.W1) {
            }
            i9 = hd9.v(4.0f, dg2Var.W5.k6(kg2Var2), i9);
            i10 = hd9.v(4.0f, dg2Var.W5.k6(kg2Var2), i10);
            int i292 = i9;
            if (dg2Var.R1) {
                if (dg2Var.A1) {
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
            if (dg2Var.W5.a4()) {
            }
            if (dg2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (dg2Var.s2 != null) {
            }
            int i3522 = i11;
            if (dg2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = dg2Var.P1;
            if (b3 != 4) {
            }
            dg2Var.S3 = (int) (rf2Var.O0 + cn.M(8.0f));
            int M1722 = (int) (rf2Var.P0 + cn.M(8.0f));
            dg2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = dg2Var.U0;
            int i3622 = dg2Var.S3;
            radialProgress2222.o(i3622, M1722, cn.M(24.0f) + i3622, cn.M(24.0f) + dg2Var.T3);
            Paint g222 = dg2Var.g2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (dg2Var.t2 != null) {
            }
            dg2Var.E1(canvas2, dg2Var.w8.h());
            int i3722 = i12;
            dg2Var.S.b(canvas2, dg2Var.tb, i3722, dg2Var.pc);
            dg2Var.T.b(canvas2, dg2Var.tb, i3722, dg2Var.pc);
            if (dg2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
