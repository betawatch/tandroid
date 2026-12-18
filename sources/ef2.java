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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ef2 {
    public final bf2 a;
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
    public rt7 q;
    public int r;
    public um6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public v61 w;
    public w2a x;

    public ef2(bf2 bf2Var) {
        this.a = bf2Var;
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
        int X1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        ar9 ar9Var;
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
        if2 if2Var;
        int i15;
        RectF rectF2;
        int i16;
        im imVar;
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
        um6 um6Var;
        float f23;
        byte b4;
        int M4;
        Drawable c2;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        iy iyVar;
        ug7 ug7Var;
        ar9 ar9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float e;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        iy iyVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        bf2 bf2Var = this.a;
        RadialProgress2 radialProgress2 = bf2Var.T0;
        ImageReceiver imageReceiver4 = bf2Var.Y0;
        RectF rectF4 = bf2Var.P2;
        RectF rectF5 = bf2Var.i4;
        if2 if2Var2 = bf2Var.Hb;
        im imVar2 = bf2Var.X0;
        if (bf2Var.W5.v4() || bf2Var.W5.L4() || bf2Var.U1 || bf2Var.W1 || bf2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((bf2Var.getBackgroundDrawableRight() + (if2Var2 != null ? if2Var2.i0 : 0.0f)) - cm.M(10 + ((!bf2Var.W5.T3() || bf2Var.I6 || bf2Var.M) ? 0 : 6))) - bf2Var.getExtraTextX();
            if (bf2Var.W1) {
                X1 = cm.M(14.0f) + bf2Var.tb;
                M2 = bf2Var.s0 - cm.M(10.0f);
            } else {
                if (bf2Var.X1) {
                    X1 = bf2Var.tb + cm.M(14.0f);
                    i2 = bf2Var.s0;
                    M3 = cm.M(1.0f);
                } else {
                    if (!bf2Var.W5.v4()) {
                        if (bf2Var.W5.T3()) {
                            i = bf2Var.getExtraTextX() + cm.M(12.0f) + bf2Var.V6;
                            f2 = 1.0f;
                            if (bf2Var.W5.D == 19) {
                                i -= Math.max(0, (cm.M(14.0f) + (Math.max(bf2Var.f8, bf2Var.h8) + i)) - cm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = bf2Var.I6;
                            int i22 = bf2Var.V6;
                            if (z6) {
                                M = cm.M(12.0f) + i22;
                                extraTextX = bf2Var.getExtraTextX();
                            } else {
                                M = cm.M(bf2Var.M ? 12.0f : 18.0f) + i22;
                                extraTextX = bf2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + if2Var2.h0)) - cm.M(1.33f);
                        int i23 = bf2Var.t0;
                        X1 = if2Var2.s2 ? cm.X1(if2Var2.L1, if2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = bf2Var.Z1;
                        if (if2Var2 == null && if2Var2.J1) {
                            i4 = M2;
                            i24 = cm.X1(if2Var2.L1, if2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        ar9Var = bf2Var.w8;
                        if (ar9Var == null) {
                            ar9Var = new ar9(bf2Var);
                            bf2Var.w8 = ar9Var;
                        }
                        j6c.S2.setColor(ar9Var.a(bf2Var.W5, bf2Var.Ia, bf2Var.Ja, bf2Var.pc, 3));
                        ar9 ar9Var3 = bf2Var.w8;
                        byte b7 = bf2Var.B2;
                        ar9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (bf2Var.W5.v4() || bf2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !bf2Var.x2 || (b = bf2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = bf2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!bf2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || bf2Var.A1 || b == 26);
                        ve2 ve2Var = bf2Var.rb;
                        z = ve2Var == null && ve2Var.j1(bf2Var, 2);
                        if (!bf2Var.X1 || bf2Var.W5.A3() || bf2Var.W5.L4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = X1;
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
                                this.w = new v61(bf2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (bf2Var.x2 ? cm.M(42.0f) : 0)) / f36) + X1);
                            RectF rectF6 = cm.P;
                            rectF6.set(f3, X1 - cm.M(6.0f), i4 + i3, X1 + i25 + (bf2Var.x2 ? cm.M(42.0f) : 0));
                            bf2Var.w8.o(z);
                            float floor = (float) Math.floor(hwa.U0 / (bf2Var.W5.v4() ? f36 : 3.0f));
                            ar9 ar9Var4 = bf2Var.w8;
                            if (z8) {
                                boolean z10 = if2Var2.t1;
                                boolean z11 = bf2Var.A1;
                                if (z10) {
                                    f34 = if2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = cm.M(18.0f) + imVar2.R0;
                                StaticLayout staticLayout = bf2Var.j2;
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
                            ar9Var4.j(f33);
                            i6 = X1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            ar9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = bf2Var.w8.x;
                            w2a w2aVar = this.x;
                            if (w2aVar == null) {
                                bf2Var.qb = i26;
                                w2a V = j6c.V(i26, 0, 0);
                                this.x = V;
                                V.setCallback(bf2Var);
                                j6c.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(bf2Var);
                            } else if (bf2Var.qb != i26) {
                                bf2Var.qb = i26;
                                j6c.F1(w2aVar, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            bf2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            bf2Var.w8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (bf2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - cm.M(17.0f);
                            if (bf2Var.A1) {
                                imVar2.O0 = ((i7 + i5) - imVar2.Q0) - cm.M(6.0f);
                                imVar2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                imVar2.O0 = (bf2Var.X1 ? -cm.M(6.3f) : cm.M(f6)) + i7;
                                i9 = i6;
                                imVar2.P0 = i9;
                            }
                            if (if2Var2 == null || !if2Var2.t1) {
                                f30 = 2.0f;
                                if (!bf2Var.A1 && (b6 = bf2Var.P1) != 7 && b6 != b2) {
                                    imVar2.k0(M6);
                                }
                            } else {
                                if (!bf2Var.A1 && bf2Var.P1 != b2) {
                                    imVar2.k0((int) cm.U1(if2Var2.p1, M6, if2Var2.L1));
                                }
                                imVar2.O0 = cm.U1(if2Var2.r1, imVar2.q(), if2Var2.L1) - (imVar2.Q0 / 2.0f);
                                f30 = 2.0f;
                                imVar2.P0 = cm.U1(if2Var2.s1, imVar2.r(), if2Var2.L1) - (imVar2.R0 / 2.0f);
                            }
                            if (!bf2Var.A1 && bf2Var.B1) {
                                int M7 = cm.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int x = (int) fr1.x(imVar2.Q0, f39, f40, imVar2.O0);
                                bf2Var.Q3 = x;
                                int x2 = (int) fr1.x(imVar2.R0, f39, f40, imVar2.P0);
                                bf2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (bf2Var.Xb && MediaController.x().H(bf2Var.W5) && (iyVar2 = MediaController.x().P0) != null && iyVar2.d && canvas2.isHardwareAccelerated()) {
                                bf2Var.Jb = true;
                                bf2Var.aa = true;
                            } else {
                                ve2 ve2Var2 = bf2Var.rb;
                                if (ve2Var2 == null || ve2Var2.H1() == null || !bf2Var.rb.H1().g(bf2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        imVar2.setAlpha(f4);
                                        if (bf2Var.v()) {
                                            bf2Var.Jb = imVar2.g(canvas2);
                                        } else {
                                            bf2Var.Jb = true;
                                        }
                                        if (bf2Var.W5.x2()) {
                                            imageReceiver4.setAlpha(f4);
                                            bf2Var.M0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        imVar2.setAlpha(1.0f);
                                    } else {
                                        if (bf2Var.v()) {
                                            bf2Var.Jb = imVar2.g(canvas2);
                                        } else {
                                            bf2Var.Jb = true;
                                        }
                                        if (bf2Var.W5.x2()) {
                                            bf2Var.M0(canvas2);
                                        }
                                    }
                                    i10 = (int) (imVar2.R0 + cm.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (imVar2.R0 + cm.M(6.0f) + i9);
                        }
                        if (bf2Var.j2 == null) {
                            if (bf2Var.k2 != null) {
                                i10 += cm.M(f7);
                            }
                            int M8 = i10 - cm.M(f7);
                            int alpha = j6c.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                j6c.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(bf2Var.g2) > f8) {
                                f29 = ((i5 - cm.M(bf2Var.X1 ? 0.0f : 20.0f)) - bf2Var.i2) - bf2Var.g2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (bf2Var.X1 ? i8 : cm.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - cm.M(f8));
                            bf2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (bf2Var.k2 != null) {
                                float M10 = M9 + bf2Var.h2 + cm.M(12.0f);
                                bf2Var.n2 = M10;
                                bf2Var.o2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - cm.M(6.0f), bf2Var.o2 - cm.M(2.0f), bf2Var.n2 + bf2Var.l2 + cm.M(6.0f), bf2Var.o2 + bf2Var.m2 + cm.M(2.0f));
                                v61 v61Var = bf2Var.q2;
                                if (v61Var == null) {
                                    v61Var = new v61(bf2Var);
                                    bf2Var.q2 = v61Var;
                                }
                                float a2 = v61Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                j6c.G2.setColor(j6c.S2.getColor());
                                int alpha2 = j6c.G2.getAlpha();
                                j6c.G2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), j6c.G2);
                                j6c.G2.setAlpha(alpha2);
                                j6c.W2.setColor(j6c.S2.getColor());
                                j6c.W2.setAlpha(j6c.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(bf2Var.n2, bf2Var.o2);
                                bf2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = bf2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            j6c.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!bf2Var.W1 || bf2Var.X1) && bf2Var.W5.d6(if2Var2) != 0) {
                            i9 = le9.w(4.0f, bf2Var.W5.d6(if2Var2), i9);
                            i10 = le9.w(4.0f, bf2Var.W5.d6(if2Var2), i10);
                        }
                        int i29 = i9;
                        if (bf2Var.R1 && z8) {
                            if (bf2Var.A1) {
                                float f42 = (if2Var2 == null || !if2Var2.t1) ? 1.0f : if2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((cm.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - cm.M(17.0f);
                                f9 = 4.0f;
                                if (bf2Var.A1 || bf2Var.B2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = cm.Q;
                                    int M12 = cm.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, le9.w(f43, i7, M11), ((int) imVar2.R0) + i10);
                                    RectF rectF7 = cm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = bf2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (imVar2.m() != null) {
                                                int[] b8 = l5f.b(imVar2.m(), j6c.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = bf2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = bf2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = bf2Var.da;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            bf2Var.da = new Path();
                                        }
                                        bf2Var.da.addRoundRect(rectF7, cm.M(4.0f), cm.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(bf2Var.da);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((bf2Var.G2 - imVar2.Q0) - cm.M(f10)) - (if2Var2 == null ? 0.0f : bf2Var.W5.T3() ? if2Var2.h0 : -if2Var2.i0)) / 2.0f;
                                }
                                if (bf2Var.D2 != 0) {
                                    float M13 = cm.M(f10) + i12;
                                    imVar2.O0 = fr1.x(this.r, imVar2.Q0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    imVar2.P0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, imVar2.w());
                                    j6c.G2.setColor(lq2.o(bf2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, cm.M(4.0f), cm.M(4.0f), j6c.G2);
                                } else {
                                    imVar2.O0 = f26 + f5 + cm.M(f10);
                                    imVar2.P0 = i10;
                                }
                                if (bf2Var.B2 != 17) {
                                    if (if2Var2 != null && if2Var2.t1) {
                                        if (!bf2Var.A1 && bf2Var.P1 != 1) {
                                            imVar2.k0((int) cm.U1(if2Var2.p1, M11, if2Var2.L1));
                                        }
                                        imVar2.O0 = cm.U1(if2Var2.r1, imVar2.q(), if2Var2.L1) - (imVar2.Q0 / 2.0f);
                                        imVar2.P0 = cm.U1(if2Var2.s1, imVar2.r(), if2Var2.L1) - (imVar2.R0 / 2.0f);
                                    } else if (!bf2Var.A1 && bf2Var.P1 != 1) {
                                        imVar2.k0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(imVar2.O0, imVar2.P0, imVar2.v(), imVar2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        j6c.G2.setShader(null);
                                        j6c.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            j6c.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = sf0.d(sf0.c(cm.t1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        j6c.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            j6c.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        rt7 rt7Var = new rt7(this.j, this.l, this.m, this.n);
                                        this.q = rt7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            imVar2.V(rt7Var.h);
                                        }
                                        if (!imVar2.C()) {
                                            rt7 rt7Var2 = this.q;
                                            rt7Var2.U = cm.M(4.0f);
                                            rt7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    rt7 rt7Var3 = this.q;
                                    if (rt7Var3 != null) {
                                        rt7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (bf2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(imVar2.O0, imVar2.P0, imVar2.v(), imVar2.w(), j6c.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, cm.M(4.0f), cm.M(4.0f), j6c.G2);
                                    }
                                    j6c.G2.setShader(null);
                                    j6c.G2.setAlpha(v18.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (bf2Var.R1 && bf2Var.x2 && bf2Var.B2 != 9) {
                                    if (bf2Var.B1) {
                                        int M14 = cm.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) fr1.x(imVar2.Q0, f45, 2.0f, imVar2.O0);
                                        bf2Var.Q3 = x3;
                                        int x4 = (int) fr1.x(imVar2.R0, f45, 2.0f, imVar2.P0);
                                        bf2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    ve2 ve2Var3 = bf2Var.rb;
                                    if (ve2Var3 != null && ve2Var3.H1() != null && bf2Var.rb.H1().g(bf2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        imVar2.setAlpha(f4);
                                        if (bf2Var.v()) {
                                            bf2Var.Jb = imVar2.g(canvas2);
                                        } else {
                                            bf2Var.Jb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (bf2Var.W5.x2()) {
                                            imageReceiver.setAlpha(f4);
                                            bf2Var.M0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        imVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (bf2Var.v()) {
                                            bf2Var.Jb = imVar2.g(canvas2);
                                        } else {
                                            bf2Var.Jb = true;
                                        }
                                        if (bf2Var.W5.x2()) {
                                            bf2Var.M0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (if2Var2 == null || !if2Var2.h) {
                                    f13 = 6.0f;
                                    e = cyb.e(imVar2.R0, cm.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    e = cyb.e(if2Var2.q0, cm.M(6.0f), f27, i19);
                                }
                                i10 = (int) e;
                                if (bf2Var.W5.T3()) {
                                    TextPaint textPaint = j6c.S2;
                                    int i30 = j6c.Qc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(lq2.o(bf2Var.b2(i30), i31));
                                    j6c.T2.setColor(lq2.o(bf2Var.b2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = j6c.S2;
                                    int i32 = j6c.Pc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(lq2.o(bf2Var.b2(i32), i33));
                                    j6c.T2.setColor(lq2.o(bf2Var.b2(i32), i33));
                                }
                                if (bf2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += cm.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - cm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(cm.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - cm.M(20.0f)) - this.f) - this.g : 0), (i10 - cm.M(3.0f)) + (!if2Var2.s2 ? (-if2Var2.k0) + if2Var2.j0 : f12));
                                    TextPaint paint = bf2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    bf2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += bf2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += cm.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - cm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(cm.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - cm.M(20.0f)) - this.d) - this.e : 0), (i10 - cm.M(3.0f)) + (!if2Var2.s2 ? (-if2Var2.k0) + if2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (bf2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += cm.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - cm.M(1.0f);
                                    }
                                    bf2Var.b2 = i34 - cm.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(cm.M(f10) + i12 + (Math.abs(bf2Var.f2) > 1 ? ((i14 - cm.M(20.0f)) - bf2Var.e2) - bf2Var.f2 : 0), bf2Var.b2 + (!if2Var2.s2 ? (-if2Var2.k0) + if2Var2.j0 : f12));
                                    if (bf2Var.B0 == -10 && bf2Var.A4.g(canvas2)) {
                                        bf2Var.invalidate();
                                    }
                                    bf2Var.n1(canvas2, -2);
                                    ve2 ve2Var4 = bf2Var.rb;
                                    if (ve2Var4 != null && ve2Var4.e2() != null && bf2Var.getDelegate().e2().y(bf2Var.W5)) {
                                        bf2Var.rb.e2().X(bf2Var.W5.T3(), bf2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = bf2Var.s2.getPaint();
                                    if (z3 && (ug7Var = bf2Var.W5) != null && !ug7Var.T3() && (ar9Var2 = bf2Var.w8) != null) {
                                        paint3.linkColor = ar9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    bf2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = bf2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    if2Var = if2Var2;
                                    imVar = imVar2;
                                    cn.drawAnimatedEmojis(canvas2, staticLayout2, bf2Var.bb, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, bf2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = bf2Var.b2(bf2Var.W5.T3() ? j6c.Sc : j6c.Rc);
                                    i10 = bf2Var.s2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    if2Var = if2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    imVar = imVar2;
                                }
                                int i35 = i11;
                                if (bf2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += cm.M(f14);
                                    }
                                    int M15 = i15 - cm.M(17.0f);
                                    if (bf2Var.A1) {
                                        imVar.O0 = ((i12 + i15) - imVar.Q0) - cm.M(f13);
                                        imVar.P0 = i35;
                                    } else {
                                        imVar.O0 = i12 + (bf2Var.X1 ? -cm.M(6.3f) : cm.M(f10));
                                        imVar.P0 = i10;
                                    }
                                    if (if2Var != null && if2Var.t1) {
                                        if (!bf2Var.A1 && bf2Var.P1 != 1) {
                                            imVar.k0((int) cm.U1(if2Var.p1, M15, if2Var.L1));
                                        }
                                        imVar.O0 = cm.U1(if2Var.r1, imVar.q(), if2Var.L1) - (imVar.Q0 / f14);
                                        imVar.P0 = cm.U1(if2Var.s1, imVar.r(), if2Var.L1) - (imVar.R0 / f14);
                                    } else if (!bf2Var.A1 && (b5 = bf2Var.P1) != 7 && b5 != 1) {
                                        imVar.k0(M15);
                                    }
                                    if (bf2Var.A1 || !bf2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = cm.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int x5 = (int) fr1.x(imVar.Q0, f46, f16, imVar.O0);
                                        bf2Var.Q3 = x5;
                                        int x6 = (int) fr1.x(imVar.R0, f46, f16, imVar.P0);
                                        bf2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (bf2Var.Xb && MediaController.x().H(bf2Var.W5) && (iyVar = MediaController.x().P0) != null && iyVar.d && canvas2.isHardwareAccelerated()) {
                                        bf2Var.Jb = true;
                                        bf2Var.aa = true;
                                    } else {
                                        ve2 ve2Var5 = bf2Var.rb;
                                        if (ve2Var5 == null || ve2Var5.H1() == null || !bf2Var.rb.H1().g(bf2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                imVar.setAlpha(f15);
                                                if (bf2Var.v()) {
                                                    bf2Var.Jb = imVar.g(canvas2);
                                                } else {
                                                    bf2Var.Jb = true;
                                                }
                                                if (bf2Var.W5.x2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    bf2Var.M0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                imVar.setAlpha(f24);
                                            } else {
                                                if (bf2Var.v()) {
                                                    bf2Var.Jb = imVar.g(canvas2);
                                                } else {
                                                    bf2Var.Jb = true;
                                                }
                                                if (bf2Var.W5.x2()) {
                                                    bf2Var.M0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = bf2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    bf2Var.S3 = (int) (imVar.O0 + cm.M(8.0f));
                                    int M17 = (int) (imVar.P0 + cm.M(8.0f));
                                    bf2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = bf2Var.U0;
                                    int i36 = bf2Var.S3;
                                    radialProgress22.o(i36, M17, cm.M(24.0f) + i36, cm.M(24.0f) + bf2Var.T3);
                                }
                                Paint d2 = bf2Var.d2("paintChatTimeBackground");
                                if (this.h == null && imVar.U0) {
                                    int M18 = (int) (((imVar.O0 + imVar.Q0) - cm.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((imVar.P0 + imVar.R0) - cm.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - cm.M(f9), M19 - cm.M(1.5f), cm.M(f9) + this.c + M18, cm.M(14.5f) + M19);
                                    int alpha6 = d2.getAlpha();
                                    d2.setAlpha((int) (alpha6 * bf2Var.r4));
                                    j6c.D2.setAlpha((int) (bf2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, cm.M(f9), cm.M(f9), d2);
                                    d2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    j6c.D2.setAlpha(v18.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (bf2Var.t2 != null && ((!(z5 = bf2Var.R1) || imVar.U0) && bf2Var.D2 == 0)) {
                                    if (bf2Var.W1 && !bf2Var.X1 && bf2Var.P1 != 8) {
                                        i17 = (int) (((imVar.O0 + imVar.Q0) - cm.M(f17)) - bf2Var.c2);
                                        i10 = (int) ((imVar.P0 + imVar.R0) - cm.M(f19));
                                        rectF3.set(i17 - cm.M(f9), i10 - cm.M(f20), cm.M(f9) + bf2Var.c2 + i17, cm.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, cm.M(f9), cm.M(f9), bf2Var.d2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (imVar.O0 + cm.M(8.5f));
                                        i10 = (int) (imVar.P0 + cm.M(f13));
                                        rectF3.set(M20 - cm.M(f9), i10 - cm.M(f20), cm.M(f9) + bf2Var.c2 + M20, cm.M(bf2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, cm.M(f9), cm.M(f9), d2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (bf2Var.X1) {
                                        if (bf2Var.R1) {
                                            j6c.F2.setColor(bf2Var.b2(j6c.ud));
                                        } else if (bf2Var.W5.T3()) {
                                            j6c.F2.setColor(bf2Var.b2(j6c.Qc));
                                        } else {
                                            j6c.F2.setColor(bf2Var.b2(j6c.Pc));
                                        }
                                    }
                                    bf2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                bf2Var.B1(canvas2, bf2Var.w8.h());
                                int i37 = i12;
                                bf2Var.S.b(canvas2, bf2Var.tb, i37, bf2Var.pc);
                                bf2Var.T.b(canvas2, bf2Var.tb, i37, bf2Var.pc);
                                if (bf2Var.x2) {
                                    if (bf2Var.W5.T3()) {
                                        int b22 = bf2Var.b2(j6c.Ib);
                                        if (bf2Var.u8 == null) {
                                            if (bf2Var.B2 == 27) {
                                                c2 = bf2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                bf2Var.u8 = c2;
                                            } else {
                                                c2 = bf2Var.c2("drawableMsgOutInstant");
                                                bf2Var.u8 = c2;
                                            }
                                            bf2Var.t8 = b22;
                                            c2.setColorFilter(new PorterDuffColorFilter(b22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (bf2Var.t8 != b22) {
                                            Drawable drawable2 = bf2Var.u8;
                                            bf2Var.t8 = b22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(b22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = bf2Var.u8;
                                        j6c.G2.setColor(b22);
                                        j6c.W1.setColor(j6c.p1(0.1f, b22));
                                        um6 um6Var2 = this.s;
                                        if (um6Var2 != null) {
                                            um6Var2.h(j6c.p1(0.1f, b22), j6c.p1(0.3f, b22), j6c.p1(0.3f, b22), j6c.p1(1.2f, b22));
                                        }
                                    } else {
                                        int b23 = bf2Var.b2(j6c.vd);
                                        if (bf2Var.w8 != null && !bf2Var.W5.L4()) {
                                            b23 = bf2Var.w8.h();
                                        }
                                        if (bf2Var.u8 == null) {
                                            byte b9 = bf2Var.B2;
                                            if (b9 == 16) {
                                                mutate = bf2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                bf2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = bf2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                bf2Var.u8 = mutate;
                                            } else {
                                                mutate = bf2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                bf2Var.u8 = mutate;
                                            }
                                            bf2Var.t8 = b23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(b23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (bf2Var.t8 != b23) {
                                            Drawable drawable3 = bf2Var.u8;
                                            bf2Var.t8 = b23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(b23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = bf2Var.u8;
                                        j6c.G2.setColor(b23);
                                        j6c.W1.setColor(j6c.p1(0.1f, b23));
                                        um6 um6Var3 = this.s;
                                        if (um6Var3 != null) {
                                            um6Var3.h(j6c.p1(0.1f, b23), j6c.p1(0.3f, b23), j6c.p1(0.3f, b23), j6c.p1(1.2f, b23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = cm.M(14.0f) + i13 + i25;
                                        int alpha7 = j6c.G2.getAlpha();
                                        j6c.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(cm.M(f10) + i37, cm.M(f18) + r3, (i37 + i15) - cm.M(7.0f), Math.max(1, cm.M(0.66f)) + cm.M(f18) + r3, j6c.G2);
                                        canvas2 = canvas;
                                        j6c.G2.setAlpha(alpha7);
                                        byte b10 = bf2Var.B2;
                                        float M22 = cm.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + bf2Var.v2;
                                        float x7 = fr1.x(i15, M22, f18, f5);
                                        byte b11 = bf2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = cm.M(1.0f) + M21;
                                            int M24 = cm.M(9.0f);
                                            int M25 = cm.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) x7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = cm.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) x7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = cm.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                x7 -= cm.M(11.0f);
                                                float M26 = M22 + x7 + cm.M(f9);
                                                float M27 = M21 - cm.M(2.0f);
                                                int M28 = cm.M(18.0f);
                                                int M29 = cm.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (bf2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - bf2Var.w2, M21);
                                                bf2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (bf2Var.u2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (bf2Var.W5.L4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = cm.M(f10) + i44;
                                        um6 um6Var4 = this.s;
                                        if (um6Var4 != null && !z2 && !um6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        um6 um6Var5 = this.s;
                                        if (um6Var5 == null) {
                                            if (z2) {
                                                um6 um6Var6 = new um6();
                                                this.s = um6Var6;
                                                um6Var6.x.setStrokeWidth(cm.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (um6Var5.c() || this.s.d())) {
                                            um6 um6Var7 = this.s;
                                            f22 = 9.0f;
                                            um6Var7.b = -1L;
                                            um6Var7.e();
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, bf2Var.G2 + i37, cm.M(36.0f) + M30);
                                            float a3 = bf2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            bf2Var.O2[0] = 0;
                                            bf2Var.A0(0);
                                            bf2Var.M2[0].setBounds(i37, M30, bf2Var.G2 + i37, cm.M(36.0f) + M30);
                                            bf2Var.M2[0].draw(canvas2);
                                            um6Var = this.s;
                                            if (um6Var != null || um6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.f(rectF8);
                                                f23 = f13;
                                                this.s.k(f23);
                                                this.s.draw(canvas2);
                                                bf2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, cm.M(f23), cm.M(f23), j6c.W1);
                                            b4 = bf2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((bf2Var.F2 + bf2Var.E2) + i37) - cm.M(15.0f);
                                                int M32 = cm.M(11.5f) + M30;
                                                int M33 = cm.M(f22);
                                                int M34 = cm.M(13.0f);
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
                                                this.u.setColor(j6c.G2.getColor());
                                                this.u.setStrokeWidth(cm.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - cm.M(11.0f), rectF8.top + cm.M(f23));
                                                this.t.lineTo(rectF8.right - cm.M(f23), rectF8.top + cm.M(f23));
                                                this.t.lineTo(rectF8.right - cm.M(f23), rectF8.top + cm.M(11.0f));
                                                this.t.moveTo(rectF8.right - cm.O(11.66f), rectF8.top + cm.M(11.66f));
                                                this.t.lineTo(rectF8.right - cm.M(f23), rectF8.top + cm.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (bf2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(bf2Var.E2 + i37, cm.M(10.5f) + M30);
                                                bf2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, bf2Var.G2 + i37, cm.M(36.0f) + M30);
                                        float a32 = bf2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        bf2Var.O2[0] = 0;
                                        bf2Var.A0(0);
                                        bf2Var.M2[0].setBounds(i37, M30, bf2Var.G2 + i37, cm.M(36.0f) + M30);
                                        bf2Var.M2[0].draw(canvas2);
                                        um6Var = this.s;
                                        if (um6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, cm.M(f23), cm.M(f23), j6c.W1);
                                        b4 = bf2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (bf2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (if2Var2 != null && if2Var2.t1) {
                                i10 = (int) nk4.z(f8, if2Var2.L1, (i10 != i29 ? cm.M(2.0f) : i8) + if2Var2.q1 + cm.M(6.0f), i10);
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
                        if (bf2Var.W5.T3()) {
                        }
                        if (bf2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (bf2Var.s2 != null) {
                        }
                        int i352 = i11;
                        if (bf2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = bf2Var.P1;
                        if (b3 != 4) {
                        }
                        bf2Var.S3 = (int) (imVar.O0 + cm.M(8.0f));
                        int M172 = (int) (imVar.P0 + cm.M(8.0f));
                        bf2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = bf2Var.U0;
                        int i362 = bf2Var.S3;
                        radialProgress222.o(i362, M172, cm.M(24.0f) + i362, cm.M(24.0f) + bf2Var.T3);
                        Paint d22 = bf2Var.d2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (bf2Var.t2 != null) {
                            if (bf2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (bf2Var.X1) {
                            }
                            bf2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        bf2Var.B1(canvas2, bf2Var.w8.h());
                        int i372 = i12;
                        bf2Var.S.b(canvas2, bf2Var.tb, i372, bf2Var.pc);
                        bf2Var.T.b(canvas2, bf2Var.tb, i372, bf2Var.pc);
                        if (bf2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    X1 = bf2Var.t0 - cm.M(2.0f);
                    i2 = bf2Var.s0;
                    M3 = cm.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = bf2Var.Z1;
            if (if2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            ar9Var = bf2Var.w8;
            if (ar9Var == null) {
            }
            j6c.S2.setColor(ar9Var.a(bf2Var.W5, bf2Var.Ia, bf2Var.Ja, bf2Var.pc, 3));
            ar9 ar9Var32 = bf2Var.w8;
            byte b72 = bf2Var.B2;
            ar9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (bf2Var.W5.v4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            ve2 ve2Var6 = bf2Var.rb;
            if (ve2Var6 == null) {
            }
            if (bf2Var.X1) {
            }
            f4 = f;
            i5 = i3;
            i6 = X1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (bf2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (bf2Var.j2 == null) {
            }
            if (!bf2Var.W1) {
            }
            i9 = le9.w(4.0f, bf2Var.W5.d6(if2Var2), i9);
            i10 = le9.w(4.0f, bf2Var.W5.d6(if2Var2), i10);
            int i292 = i9;
            if (bf2Var.R1) {
                if (bf2Var.A1) {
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
            if (bf2Var.W5.T3()) {
            }
            if (bf2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (bf2Var.s2 != null) {
            }
            int i3522 = i11;
            if (bf2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = bf2Var.P1;
            if (b3 != 4) {
            }
            bf2Var.S3 = (int) (imVar.O0 + cm.M(8.0f));
            int M1722 = (int) (imVar.P0 + cm.M(8.0f));
            bf2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = bf2Var.U0;
            int i3622 = bf2Var.S3;
            radialProgress2222.o(i3622, M1722, cm.M(24.0f) + i3622, cm.M(24.0f) + bf2Var.T3);
            Paint d222 = bf2Var.d2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (bf2Var.t2 != null) {
            }
            bf2Var.B1(canvas2, bf2Var.w8.h());
            int i3722 = i12;
            bf2Var.S.b(canvas2, bf2Var.tb, i3722, bf2Var.pc);
            bf2Var.T.b(canvas2, bf2Var.tb, i3722, bf2Var.pc);
            if (bf2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
