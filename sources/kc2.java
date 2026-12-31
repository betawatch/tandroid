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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kc2 {
    public final hc2 a;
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
    public vk7 q;
    public int r;
    public ge6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public a61 w;
    public rq9 x;

    public kc2(hc2 hc2Var) {
        this.a = hc2Var;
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
        int Y1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        pf9 pf9Var;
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
        nc2 nc2Var;
        int i15;
        RectF rectF2;
        int i16;
        vb2 vb2Var;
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
        ge6 ge6Var;
        float f23;
        byte b4;
        int M4;
        Drawable i22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ny nyVar;
        z77 z77Var;
        pf9 pf9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float w;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        ny nyVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        hc2 hc2Var = this.a;
        RadialProgress2 radialProgress2 = hc2Var.T0;
        ImageReceiver imageReceiver4 = hc2Var.Y0;
        RectF rectF4 = hc2Var.P2;
        RectF rectF5 = hc2Var.i4;
        nc2 nc2Var2 = hc2Var.Vb;
        vb2 vb2Var2 = hc2Var.X0;
        if (hc2Var.W5.E4() || hc2Var.W5.U4() || hc2Var.U1 || hc2Var.W1 || hc2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((hc2Var.getBackgroundDrawableRight() + (nc2Var2 != null ? nc2Var2.i0 : 0.0f)) - pm.M(10 + ((!hc2Var.W5.c4() || hc2Var.I6 || hc2Var.M) ? 0 : 6))) - hc2Var.getExtraTextX();
            if (hc2Var.W1) {
                Y1 = pm.M(14.0f) + hc2Var.Gb;
                M2 = hc2Var.s0 - pm.M(10.0f);
            } else {
                if (hc2Var.X1) {
                    Y1 = hc2Var.Gb + pm.M(14.0f);
                    i2 = hc2Var.s0;
                    M3 = pm.M(1.0f);
                } else {
                    if (!hc2Var.W5.E4()) {
                        if (hc2Var.W5.c4()) {
                            i = hc2Var.getExtraTextX() + pm.M(12.0f) + hc2Var.V6;
                            f2 = 1.0f;
                            if (hc2Var.W5.D == 19) {
                                i -= Math.max(0, (pm.M(14.0f) + (Math.max(hc2Var.f8, hc2Var.h8) + i)) - pm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = hc2Var.I6;
                            int i23 = hc2Var.V6;
                            if (z6) {
                                M = pm.M(12.0f) + i23;
                                extraTextX = hc2Var.getExtraTextX();
                            } else {
                                M = pm.M(hc2Var.M ? 12.0f : 18.0f) + i23;
                                extraTextX = hc2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + nc2Var2.h0)) - pm.M(1.33f);
                        int i24 = hc2Var.t0;
                        Y1 = nc2Var2.u2 ? pm.Y1(nc2Var2.N1, nc2Var2.t2, i24) : i24;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i25 = hc2Var.Z1;
                        if (nc2Var2 == null && nc2Var2.L1) {
                            i4 = M2;
                            i25 = pm.Y1(nc2Var2.N1, nc2Var2.K1, i25);
                        } else {
                            i4 = M2;
                        }
                        int i26 = i25;
                        pf9Var = hc2Var.w8;
                        if (pf9Var == null) {
                            pf9Var = new pf9(hc2Var);
                            hc2Var.w8 = pf9Var;
                        }
                        ave.S2.setColor(pf9Var.a(hc2Var.W5, hc2Var.Va, hc2Var.Wa, hc2Var.Dc, 3));
                        pf9 pf9Var3 = hc2Var.w8;
                        byte b7 = hc2Var.B2;
                        pf9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (hc2Var.W5.E4() || hc2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !hc2Var.x2 || (b = hc2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = hc2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!hc2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || hc2Var.A1 || b == 26);
                        ac2 ac2Var = hc2Var.Eb;
                        z = ac2Var == null && ac2Var.j1(hc2Var, 2);
                        if (!hc2Var.X1 || hc2Var.W5.J3() || hc2Var.W5.U4()) {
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
                                f31 = 2.0f;
                                this.w = new a61(hc2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i26 + (hc2Var.x2 ? pm.M(42.0f) : 0)) / f36) + Y1);
                            RectF rectF6 = pm.P;
                            rectF6.set(f3, Y1 - pm.M(6.0f), i4 + i3, Y1 + i26 + (hc2Var.x2 ? pm.M(42.0f) : 0));
                            hc2Var.w8.o(z);
                            float floor = (float) Math.floor(oia.U0 / (hc2Var.W5.E4() ? f36 : 3.0f));
                            pf9 pf9Var4 = hc2Var.w8;
                            if (z8) {
                                boolean z10 = nc2Var2.v1;
                                boolean z11 = hc2Var.A1;
                                if (z10) {
                                    f34 = nc2Var2.N1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = pm.M(18.0f) + vb2Var2.R0;
                                StaticLayout staticLayout = hc2Var.j2;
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
                            pf9Var4.j(f33);
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            pf9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i27 = hc2Var.w8.x;
                            rq9 rq9Var = this.x;
                            if (rq9Var == null) {
                                hc2Var.Db = i27;
                                rq9 W = ave.W(i27, 0, 0);
                                this.x = W;
                                W.setCallback(hc2Var);
                                ave.E1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(hc2Var);
                            } else if (hc2Var.Db != i27) {
                                hc2Var.Db = i27;
                                ave.G1(rq9Var, i27, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            hc2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            hc2Var.w8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (hc2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - pm.M(17.0f);
                            if (hc2Var.A1) {
                                vb2Var2.O0 = ((i7 + i5) - vb2Var2.Q0) - pm.M(6.0f);
                                vb2Var2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                vb2Var2.O0 = (hc2Var.X1 ? -pm.M(6.3f) : pm.M(f6)) + i7;
                                i9 = i6;
                                vb2Var2.P0 = i9;
                            }
                            if (nc2Var2 == null || !nc2Var2.v1) {
                                f30 = 2.0f;
                                if (!hc2Var.A1 && (b6 = hc2Var.P1) != 7 && b6 != b2) {
                                    vb2Var2.j0(M6);
                                }
                            } else {
                                if (!hc2Var.A1 && hc2Var.P1 != b2) {
                                    vb2Var2.j0((int) pm.V1(nc2Var2.r1, M6, nc2Var2.N1));
                                }
                                vb2Var2.O0 = pm.V1(nc2Var2.t1, vb2Var2.q(), nc2Var2.N1) - (vb2Var2.Q0 / 2.0f);
                                f30 = 2.0f;
                                vb2Var2.P0 = pm.V1(nc2Var2.u1, vb2Var2.r(), nc2Var2.N1) - (vb2Var2.R0 / 2.0f);
                            }
                            if (!hc2Var.A1 && hc2Var.B1) {
                                int M7 = pm.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int x = (int) vp1.x(vb2Var2.Q0, f39, f40, vb2Var2.O0);
                                hc2Var.Q3 = x;
                                int x2 = (int) vp1.x(vb2Var2.R0, f39, f40, vb2Var2.P0);
                                hc2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (hc2Var.lc && MediaController.x().H(hc2Var.W5) && (nyVar2 = MediaController.x().P0) != null && nyVar2.d && canvas2.isHardwareAccelerated()) {
                                hc2Var.Xb = true;
                                hc2Var.na = true;
                            } else {
                                ac2 ac2Var2 = hc2Var.Eb;
                                if (ac2Var2 == null || ac2Var2.L1() == null || !hc2Var.Eb.L1().g(hc2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        vb2Var2.setAlpha(f4);
                                        if (hc2Var.t()) {
                                            hc2Var.Xb = vb2Var2.g(canvas2);
                                        } else {
                                            hc2Var.Xb = true;
                                        }
                                        if (hc2Var.W5.E2()) {
                                            imageReceiver4.setAlpha(f4);
                                            hc2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        vb2Var2.setAlpha(1.0f);
                                    } else {
                                        if (hc2Var.t()) {
                                            hc2Var.Xb = vb2Var2.g(canvas2);
                                        } else {
                                            hc2Var.Xb = true;
                                        }
                                        if (hc2Var.W5.E2()) {
                                            hc2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (vb2Var2.R0 + pm.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (vb2Var2.R0 + pm.M(6.0f) + i9);
                        }
                        if (hc2Var.j2 == null) {
                            if (hc2Var.k2 != null) {
                                i10 += pm.M(f7);
                            }
                            int M8 = i10 - pm.M(f7);
                            int alpha = ave.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                ave.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(hc2Var.g2) > f8) {
                                f29 = ((i5 - pm.M(hc2Var.X1 ? 0.0f : 20.0f)) - hc2Var.i2) - hc2Var.g2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (hc2Var.X1 ? i8 : pm.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - pm.M(f8));
                            hc2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (hc2Var.k2 != null) {
                                float M10 = M9 + hc2Var.h2 + pm.M(12.0f);
                                hc2Var.n2 = M10;
                                hc2Var.o2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - pm.M(6.0f), hc2Var.o2 - pm.M(2.0f), hc2Var.n2 + hc2Var.l2 + pm.M(6.0f), hc2Var.o2 + hc2Var.m2 + pm.M(2.0f));
                                a61 a61Var = hc2Var.q2;
                                if (a61Var == null) {
                                    a61Var = new a61(hc2Var);
                                    hc2Var.q2 = a61Var;
                                }
                                float a2 = a61Var.a(0.1f);
                                int i28 = a2 != f8 ? 1 : i8;
                                if (i28 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                ave.G2.setColor(ave.S2.getColor());
                                int alpha2 = ave.G2.getAlpha();
                                ave.G2.setAlpha((int) (alpha * 0.11f));
                                int i29 = i28;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), ave.G2);
                                ave.G2.setAlpha(alpha2);
                                ave.W2.setColor(ave.S2.getColor());
                                ave.W2.setAlpha(ave.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(hc2Var.n2, hc2Var.o2);
                                hc2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i29 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = hc2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            ave.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!hc2Var.W1 || hc2Var.X1) && hc2Var.W5.m6(nc2Var2) != 0) {
                            i9 = dd8.v(4.0f, hc2Var.W5.m6(nc2Var2), i9);
                            i10 = dd8.v(4.0f, hc2Var.W5.m6(nc2Var2), i10);
                        }
                        int i30 = i9;
                        if (hc2Var.R1 && z8) {
                            if (hc2Var.A1) {
                                float f42 = (nc2Var2 == null || !nc2Var2.v1) ? 1.0f : nc2Var2.N1;
                                if (i10 != i30) {
                                    i10 = (int) ((pm.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - pm.M(17.0f);
                                f9 = 4.0f;
                                if (hc2Var.A1 || hc2Var.B2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i30;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = pm.Q;
                                    int M12 = pm.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i30;
                                    f10 = f43;
                                    rect.set(M12, i10, dd8.v(f43, i7, M11), ((int) vb2Var2.R0) + i10);
                                    RectF rectF7 = pm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = hc2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (vb2Var2.m() != null) {
                                                int[] b8 = luh.b(vb2Var2.m(), ave.i1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = hc2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = hc2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = hc2Var.qa;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            hc2Var.qa = new Path();
                                        }
                                        hc2Var.qa.addRoundRect(rectF7, pm.M(4.0f), pm.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(hc2Var.qa);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((hc2Var.G2 - vb2Var2.Q0) - pm.M(f10)) - (nc2Var2 == null ? 0.0f : hc2Var.W5.c4() ? nc2Var2.h0 : -nc2Var2.i0)) / 2.0f;
                                }
                                if (hc2Var.D2 != 0) {
                                    float M13 = pm.M(f10) + i12;
                                    vb2Var2.O0 = vp1.x(this.r, vb2Var2.Q0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    vb2Var2.P0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, vb2Var2.w());
                                    ave.G2.setColor(en2.p(hc2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, pm.M(4.0f), pm.M(4.0f), ave.G2);
                                } else {
                                    vb2Var2.O0 = f26 + f5 + pm.M(f10);
                                    vb2Var2.P0 = i10;
                                }
                                if (hc2Var.B2 != 17) {
                                    if (nc2Var2 != null && nc2Var2.v1) {
                                        if (!hc2Var.A1 && hc2Var.P1 != 1) {
                                            vb2Var2.j0((int) pm.V1(nc2Var2.r1, M11, nc2Var2.N1));
                                        }
                                        vb2Var2.O0 = pm.V1(nc2Var2.t1, vb2Var2.q(), nc2Var2.N1) - (vb2Var2.Q0 / 2.0f);
                                        vb2Var2.P0 = pm.V1(nc2Var2.u1, vb2Var2.r(), nc2Var2.N1) - (vb2Var2.R0 / 2.0f);
                                    } else if (!hc2Var.A1 && hc2Var.P1 != 1) {
                                        vb2Var2.j0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(vb2Var2.O0, vb2Var2.P0, vb2Var2.v(), vb2Var2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        ave.G2.setShader(null);
                                        ave.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            ave.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = qf0.d(qf0.c(pm.u1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        ave.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            ave.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        vk7 vk7Var = new vk7(this.j, this.l, this.m, this.n);
                                        this.q = vk7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            vb2Var2.U(vk7Var.h);
                                        }
                                        if (!vb2Var2.C()) {
                                            vk7 vk7Var2 = this.q;
                                            vk7Var2.U = pm.M(4.0f);
                                            vk7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    vk7 vk7Var3 = this.q;
                                    if (vk7Var3 != null) {
                                        vk7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (hc2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(vb2Var2.O0, vb2Var2.P0, vb2Var2.v(), vb2Var2.w(), ave.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, pm.M(4.0f), pm.M(4.0f), ave.G2);
                                    }
                                    ave.G2.setShader(null);
                                    ave.G2.setAlpha(ws7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (hc2Var.R1 && hc2Var.x2 && hc2Var.B2 != 9) {
                                    if (hc2Var.B1) {
                                        int M14 = pm.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) vp1.x(vb2Var2.Q0, f45, 2.0f, vb2Var2.O0);
                                        hc2Var.Q3 = x3;
                                        int x4 = (int) vp1.x(vb2Var2.R0, f45, 2.0f, vb2Var2.P0);
                                        hc2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    ac2 ac2Var3 = hc2Var.Eb;
                                    if (ac2Var3 != null && ac2Var3.L1() != null && hc2Var.Eb.L1().g(hc2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        vb2Var2.setAlpha(f4);
                                        if (hc2Var.t()) {
                                            hc2Var.Xb = vb2Var2.g(canvas2);
                                        } else {
                                            hc2Var.Xb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (hc2Var.W5.E2()) {
                                            imageReceiver.setAlpha(f4);
                                            hc2Var.O0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        vb2Var2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (hc2Var.t()) {
                                            hc2Var.Xb = vb2Var2.g(canvas2);
                                        } else {
                                            hc2Var.Xb = true;
                                        }
                                        if (hc2Var.W5.E2()) {
                                            hc2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (nc2Var2 == null || !nc2Var2.h) {
                                    f13 = 6.0f;
                                    w = loa.w(vb2Var2.R0, pm.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    w = loa.w(nc2Var2.q0, pm.M(6.0f), f27, i19);
                                }
                                i10 = (int) w;
                                if (hc2Var.W5.c4()) {
                                    TextPaint textPaint = ave.S2;
                                    int i31 = ave.Qc;
                                    f14 = f11;
                                    int i32 = (int) (f4 * 255.0f);
                                    textPaint.setColor(en2.p(hc2Var.h2(i31), i32));
                                    ave.T2.setColor(en2.p(hc2Var.h2(i31), i32));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = ave.S2;
                                    int i33 = ave.Pc;
                                    int i34 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(en2.p(hc2Var.h2(i33), i34));
                                    ave.T2.setColor(en2.p(hc2Var.h2(i33), i34));
                                }
                                if (hc2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += pm.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - pm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(pm.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - pm.M(20.0f)) - this.f) - this.g : 0), (i10 - pm.M(3.0f)) + (!nc2Var2.u2 ? (-nc2Var2.k0) + nc2Var2.j0 : f12));
                                    TextPaint paint = hc2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    hc2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += hc2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += pm.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - pm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(pm.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - pm.M(20.0f)) - this.d) - this.e : 0), (i10 - pm.M(3.0f)) + (!nc2Var2.u2 ? (-nc2Var2.k0) + nc2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (hc2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += pm.M(f14);
                                    }
                                    int i35 = i10;
                                    if (i11 == 0) {
                                        i11 = i35 - pm.M(1.0f);
                                    }
                                    hc2Var.b2 = i35 - pm.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(pm.M(f10) + i12 + (Math.abs(hc2Var.f2) > 1 ? ((i14 - pm.M(20.0f)) - hc2Var.e2) - hc2Var.f2 : 0), hc2Var.b2 + (!nc2Var2.u2 ? (-nc2Var2.k0) + nc2Var2.j0 : f12));
                                    if (hc2Var.B0 == -10 && hc2Var.A4.g(canvas2)) {
                                        hc2Var.invalidate();
                                    }
                                    hc2Var.q1(canvas2, -2);
                                    ac2 ac2Var4 = hc2Var.Eb;
                                    if (ac2Var4 != null && ac2Var4.j2() != null && hc2Var.getDelegate().j2().y(hc2Var.W5)) {
                                        hc2Var.Eb.j2().Y(hc2Var.W5.c4(), hc2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = hc2Var.s2.getPaint();
                                    if (z3 && (z77Var = hc2Var.W5) != null && !z77Var.c4() && (pf9Var2 = hc2Var.w8) != null) {
                                        paint3.linkColor = pf9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    hc2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = hc2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    nc2Var = nc2Var2;
                                    vb2Var = vb2Var2;
                                    pn.drawAnimatedEmojis(canvas2, staticLayout2, hc2Var.ob, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, hc2Var.R1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = hc2Var.h2(hc2Var.W5.c4() ? ave.Sc : ave.Rc);
                                    i10 = hc2Var.s2.getLineBottom(r2.getLineCount() - 1) + i35;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    nc2Var = nc2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    vb2Var = vb2Var2;
                                }
                                int i36 = i11;
                                if (hc2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += pm.M(f14);
                                    }
                                    int M15 = i15 - pm.M(17.0f);
                                    if (hc2Var.A1) {
                                        vb2Var.O0 = ((i12 + i15) - vb2Var.Q0) - pm.M(f13);
                                        vb2Var.P0 = i36;
                                    } else {
                                        vb2Var.O0 = i12 + (hc2Var.X1 ? -pm.M(6.3f) : pm.M(f10));
                                        vb2Var.P0 = i10;
                                    }
                                    if (nc2Var != null && nc2Var.v1) {
                                        if (!hc2Var.A1 && hc2Var.P1 != 1) {
                                            vb2Var.j0((int) pm.V1(nc2Var.r1, M15, nc2Var.N1));
                                        }
                                        vb2Var.O0 = pm.V1(nc2Var.t1, vb2Var.q(), nc2Var.N1) - (vb2Var.Q0 / f14);
                                        vb2Var.P0 = pm.V1(nc2Var.u1, vb2Var.r(), nc2Var.N1) - (vb2Var.R0 / f14);
                                    } else if (!hc2Var.A1 && (b5 = hc2Var.P1) != 7 && b5 != 1) {
                                        vb2Var.j0(M15);
                                    }
                                    if (hc2Var.A1 || !hc2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = pm.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int x5 = (int) vp1.x(vb2Var.Q0, f46, f16, vb2Var.O0);
                                        hc2Var.Q3 = x5;
                                        int x6 = (int) vp1.x(vb2Var.R0, f46, f16, vb2Var.P0);
                                        hc2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (hc2Var.lc && MediaController.x().H(hc2Var.W5) && (nyVar = MediaController.x().P0) != null && nyVar.d && canvas2.isHardwareAccelerated()) {
                                        hc2Var.Xb = true;
                                        hc2Var.na = true;
                                    } else {
                                        ac2 ac2Var5 = hc2Var.Eb;
                                        if (ac2Var5 == null || ac2Var5.L1() == null || !hc2Var.Eb.L1().g(hc2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                vb2Var.setAlpha(f15);
                                                if (hc2Var.t()) {
                                                    hc2Var.Xb = vb2Var.g(canvas2);
                                                } else {
                                                    hc2Var.Xb = true;
                                                }
                                                if (hc2Var.W5.E2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    hc2Var.O0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                vb2Var.setAlpha(f24);
                                            } else {
                                                if (hc2Var.t()) {
                                                    hc2Var.Xb = vb2Var.g(canvas2);
                                                } else {
                                                    hc2Var.Xb = true;
                                                }
                                                if (hc2Var.W5.E2()) {
                                                    hc2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = hc2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    hc2Var.S3 = (int) (vb2Var.O0 + pm.M(8.0f));
                                    int M17 = (int) (vb2Var.P0 + pm.M(8.0f));
                                    hc2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = hc2Var.U0;
                                    int i37 = hc2Var.S3;
                                    radialProgress22.o(i37, M17, pm.M(24.0f) + i37, pm.M(24.0f) + hc2Var.T3);
                                }
                                Paint j2 = hc2Var.j2("paintChatTimeBackground");
                                if (this.h == null && vb2Var.U0) {
                                    int M18 = (int) (((vb2Var.O0 + vb2Var.Q0) - pm.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((vb2Var.P0 + vb2Var.R0) - pm.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - pm.M(f9), M19 - pm.M(1.5f), pm.M(f9) + this.c + M18, pm.M(14.5f) + M19);
                                    int alpha6 = j2.getAlpha();
                                    j2.setAlpha((int) (alpha6 * hc2Var.r4));
                                    ave.D2.setAlpha((int) (hc2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, pm.M(f9), pm.M(f9), j2);
                                    j2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    ave.D2.setAlpha(ws7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (hc2Var.t2 != null && ((!(z5 = hc2Var.R1) || vb2Var.U0) && hc2Var.D2 == 0)) {
                                    if (hc2Var.W1 && !hc2Var.X1 && hc2Var.P1 != 8) {
                                        i17 = (int) (((vb2Var.O0 + vb2Var.Q0) - pm.M(f17)) - hc2Var.c2);
                                        i10 = (int) ((vb2Var.P0 + vb2Var.R0) - pm.M(f19));
                                        rectF3.set(i17 - pm.M(f9), i10 - pm.M(f20), pm.M(f9) + hc2Var.c2 + i17, pm.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, pm.M(f9), pm.M(f9), hc2Var.j2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (vb2Var.O0 + pm.M(8.5f));
                                        i10 = (int) (vb2Var.P0 + pm.M(f13));
                                        rectF3.set(M20 - pm.M(f9), i10 - pm.M(f20), pm.M(f9) + hc2Var.c2 + M20, pm.M(hc2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, pm.M(f9), pm.M(f9), j2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (hc2Var.X1) {
                                        if (hc2Var.R1) {
                                            ave.F2.setColor(hc2Var.h2(ave.ud));
                                        } else if (hc2Var.W5.c4()) {
                                            ave.F2.setColor(hc2Var.h2(ave.Qc));
                                        } else {
                                            ave.F2.setColor(hc2Var.h2(ave.Pc));
                                        }
                                    }
                                    hc2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                hc2Var.G1(canvas2, hc2Var.w8.h());
                                int i38 = i12;
                                hc2Var.S.b(canvas2, hc2Var.Gb, i38, hc2Var.Dc);
                                hc2Var.T.b(canvas2, hc2Var.Gb, i38, hc2Var.Dc);
                                if (hc2Var.x2) {
                                    if (hc2Var.W5.c4()) {
                                        int h2 = hc2Var.h2(ave.Ib);
                                        if (hc2Var.u8 == null) {
                                            if (hc2Var.B2 == 27) {
                                                i22 = hc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                hc2Var.u8 = i22;
                                            } else {
                                                i22 = hc2Var.i2("drawableMsgOutInstant");
                                                hc2Var.u8 = i22;
                                            }
                                            hc2Var.t8 = h2;
                                            i22.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (hc2Var.t8 != h2) {
                                            Drawable drawable2 = hc2Var.u8;
                                            hc2Var.t8 = h2;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = hc2Var.u8;
                                        ave.G2.setColor(h2);
                                        ave.W1.setColor(ave.q1(0.1f, h2));
                                        ge6 ge6Var2 = this.s;
                                        if (ge6Var2 != null) {
                                            ge6Var2.g(ave.q1(0.1f, h2), ave.q1(0.3f, h2), ave.q1(0.3f, h2), ave.q1(1.2f, h2));
                                        }
                                    } else {
                                        int h22 = hc2Var.h2(ave.vd);
                                        if (hc2Var.w8 != null && !hc2Var.W5.U4()) {
                                            h22 = hc2Var.w8.h();
                                        }
                                        if (hc2Var.u8 == null) {
                                            byte b9 = hc2Var.B2;
                                            if (b9 == 16) {
                                                mutate = hc2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                hc2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = hc2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                hc2Var.u8 = mutate;
                                            } else {
                                                mutate = hc2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                hc2Var.u8 = mutate;
                                            }
                                            hc2Var.t8 = h22;
                                            mutate.setColorFilter(new PorterDuffColorFilter(h22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (hc2Var.t8 != h22) {
                                            Drawable drawable3 = hc2Var.u8;
                                            hc2Var.t8 = h22;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(h22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = hc2Var.u8;
                                        ave.G2.setColor(h22);
                                        ave.W1.setColor(ave.q1(0.1f, h22));
                                        ge6 ge6Var3 = this.s;
                                        if (ge6Var3 != null) {
                                            ge6Var3.g(ave.q1(0.1f, h22), ave.q1(0.3f, h22), ave.q1(0.3f, h22), ave.q1(1.2f, h22));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = pm.M(14.0f) + i13 + i26;
                                        int alpha7 = ave.G2.getAlpha();
                                        ave.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(pm.M(f10) + i38, pm.M(f18) + r3, (i38 + i15) - pm.M(7.0f), Math.max(1, pm.M(0.66f)) + pm.M(f18) + r3, ave.G2);
                                        canvas2 = canvas;
                                        ave.G2.setAlpha(alpha7);
                                        byte b10 = hc2Var.B2;
                                        float M22 = pm.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + hc2Var.v2;
                                        float x7 = vp1.x(i15, M22, f18, f5);
                                        byte b11 = hc2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = pm.M(1.0f) + M21;
                                            int M24 = pm.M(9.0f);
                                            int M25 = pm.M(13.0f);
                                            if (drawable4 != null) {
                                                int i39 = (int) x7;
                                                int i40 = (int) M23;
                                                drawable4.setBounds(i39, i40, M24 + i39, M25 + i40);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = pm.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i41 = (int) x7;
                                            int i42 = M21;
                                            drawable4.setBounds(i41, i42, drawable4.getIntrinsicWidth() + i41, drawable4.getIntrinsicHeight() + i42);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = pm.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                x7 -= pm.M(11.0f);
                                                float M26 = M22 + x7 + pm.M(f9);
                                                float M27 = M21 - pm.M(2.0f);
                                                int M28 = pm.M(18.0f);
                                                int M29 = pm.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i43 = (int) M26;
                                                    int i44 = (int) M27;
                                                    drawable4.setBounds(i43, i44, M28 + i43, M29 + i44);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (hc2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - hc2Var.w2, M21);
                                                hc2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (hc2Var.u2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i45 = i13 + i26;
                                        if (hc2Var.W5.U4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = pm.M(f10) + i45;
                                        ge6 ge6Var4 = this.s;
                                        if (ge6Var4 != null && !z2 && !ge6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        ge6 ge6Var5 = this.s;
                                        if (ge6Var5 == null) {
                                            if (z2) {
                                                ge6 ge6Var6 = new ge6();
                                                this.s = ge6Var6;
                                                ge6Var6.x.setStrokeWidth(pm.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (ge6Var5.c() || this.s.d())) {
                                            ge6 ge6Var7 = this.s;
                                            f22 = 9.0f;
                                            ge6Var7.b = -1L;
                                            ge6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, hc2Var.G2 + i38, pm.M(36.0f) + M30);
                                            float a3 = hc2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            hc2Var.O2[0] = 0;
                                            hc2Var.B0(0);
                                            hc2Var.M2[0].setBounds(i38, M30, hc2Var.G2 + i38, pm.M(36.0f) + M30);
                                            hc2Var.M2[0].draw(canvas2);
                                            ge6Var = this.s;
                                            if (ge6Var != null || ge6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                hc2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, pm.M(f23), pm.M(f23), ave.W1);
                                            b4 = hc2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((hc2Var.F2 + hc2Var.E2) + i38) - pm.M(15.0f);
                                                int M32 = pm.M(11.5f) + M30;
                                                int M33 = pm.M(f22);
                                                int M34 = pm.M(13.0f);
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
                                                this.u.setColor(ave.G2.getColor());
                                                this.u.setStrokeWidth(pm.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - pm.M(11.0f), rectF8.top + pm.M(f23));
                                                this.t.lineTo(rectF8.right - pm.M(f23), rectF8.top + pm.M(f23));
                                                this.t.lineTo(rectF8.right - pm.M(f23), rectF8.top + pm.M(11.0f));
                                                this.t.moveTo(rectF8.right - pm.O(11.66f), rectF8.top + pm.M(11.66f));
                                                this.t.lineTo(rectF8.right - pm.M(f23), rectF8.top + pm.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (hc2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(hc2Var.E2 + i38, pm.M(10.5f) + M30);
                                                hc2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, hc2Var.G2 + i38, pm.M(36.0f) + M30);
                                        float a32 = hc2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        hc2Var.O2[0] = 0;
                                        hc2Var.B0(0);
                                        hc2Var.M2[0].setBounds(i38, M30, hc2Var.G2 + i38, pm.M(36.0f) + M30);
                                        hc2Var.M2[0].draw(canvas2);
                                        ge6Var = this.s;
                                        if (ge6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, pm.M(f23), pm.M(f23), ave.W1);
                                        b4 = hc2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (hc2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (nc2Var2 != null && nc2Var2.v1) {
                                i10 = (int) of4.A(f8, nc2Var2.N1, (i10 != i30 ? pm.M(2.0f) : i8) + nc2Var2.s1 + pm.M(6.0f), i10);
                            }
                        }
                        i12 = i7;
                        f9 = 4.0f;
                        f10 = f6;
                        f11 = 2.0f;
                        f12 = 0.0f;
                        f13 = 6.0f;
                        i13 = i30;
                        imageReceiver = imageReceiver4;
                        i14 = i5;
                        if (hc2Var.W5.c4()) {
                        }
                        if (hc2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (hc2Var.s2 != null) {
                        }
                        int i362 = i11;
                        if (hc2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = hc2Var.P1;
                        if (b3 != 4) {
                        }
                        hc2Var.S3 = (int) (vb2Var.O0 + pm.M(8.0f));
                        int M172 = (int) (vb2Var.P0 + pm.M(8.0f));
                        hc2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = hc2Var.U0;
                        int i372 = hc2Var.S3;
                        radialProgress222.o(i372, M172, pm.M(24.0f) + i372, pm.M(24.0f) + hc2Var.T3);
                        Paint j22 = hc2Var.j2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (hc2Var.t2 != null) {
                            if (hc2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (hc2Var.X1) {
                            }
                            hc2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        hc2Var.G1(canvas2, hc2Var.w8.h());
                        int i382 = i12;
                        hc2Var.S.b(canvas2, hc2Var.Gb, i382, hc2Var.Dc);
                        hc2Var.T.b(canvas2, hc2Var.Gb, i382, hc2Var.Dc);
                        if (hc2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    Y1 = hc2Var.t0 - pm.M(2.0f);
                    i2 = hc2Var.s0;
                    M3 = pm.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i252 = hc2Var.Z1;
            if (nc2Var2 == null) {
            }
            i4 = M2;
            int i262 = i252;
            pf9Var = hc2Var.w8;
            if (pf9Var == null) {
            }
            ave.S2.setColor(pf9Var.a(hc2Var.W5, hc2Var.Va, hc2Var.Wa, hc2Var.Dc, 3));
            pf9 pf9Var32 = hc2Var.w8;
            byte b72 = hc2Var.B2;
            pf9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (hc2Var.W5.E4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            ac2 ac2Var6 = hc2Var.Eb;
            if (ac2Var6 == null) {
            }
            if (hc2Var.X1) {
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
            if (hc2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (hc2Var.j2 == null) {
            }
            if (!hc2Var.W1) {
            }
            i9 = dd8.v(4.0f, hc2Var.W5.m6(nc2Var2), i9);
            i10 = dd8.v(4.0f, hc2Var.W5.m6(nc2Var2), i10);
            int i302 = i9;
            if (hc2Var.R1) {
                if (hc2Var.A1) {
                }
            }
            i12 = i7;
            f9 = 4.0f;
            f10 = f6;
            f11 = 2.0f;
            f12 = 0.0f;
            f13 = 6.0f;
            i13 = i302;
            imageReceiver = imageReceiver4;
            i14 = i5;
            if (hc2Var.W5.c4()) {
            }
            if (hc2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (hc2Var.s2 != null) {
            }
            int i3622 = i11;
            if (hc2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = hc2Var.P1;
            if (b3 != 4) {
            }
            hc2Var.S3 = (int) (vb2Var.O0 + pm.M(8.0f));
            int M1722 = (int) (vb2Var.P0 + pm.M(8.0f));
            hc2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = hc2Var.U0;
            int i3722 = hc2Var.S3;
            radialProgress2222.o(i3722, M1722, pm.M(24.0f) + i3722, pm.M(24.0f) + hc2Var.T3);
            Paint j222 = hc2Var.j2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (hc2Var.t2 != null) {
            }
            hc2Var.G1(canvas2, hc2Var.w8.h());
            int i3822 = i12;
            hc2Var.S.b(canvas2, hc2Var.Gb, i3822, hc2Var.Dc);
            hc2Var.T.b(canvas2, hc2Var.Gb, i3822, hc2Var.Dc);
            if (hc2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
