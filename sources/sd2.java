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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sd2 {
    public final pd2 a;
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
    public bp7 q;
    public int r;
    public uh6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public m61 w;
    public qw9 x;

    public sd2(pd2 pd2Var) {
        this.a = pd2Var;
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
        al9 al9Var;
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
        wd2 wd2Var;
        int i15;
        RectF rectF2;
        int i16;
        dd2 dd2Var;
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
        uh6 uh6Var;
        float f23;
        byte b4;
        int M4;
        Drawable i22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ry ryVar;
        dc7 dc7Var;
        al9 al9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float g;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        ry ryVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        pd2 pd2Var = this.a;
        RadialProgress2 radialProgress2 = pd2Var.T0;
        ImageReceiver imageReceiver4 = pd2Var.Y0;
        RectF rectF4 = pd2Var.P2;
        RectF rectF5 = pd2Var.i4;
        wd2 wd2Var2 = pd2Var.Vb;
        dd2 dd2Var2 = pd2Var.X0;
        if (pd2Var.W5.E4() || pd2Var.W5.U4() || pd2Var.U1 || pd2Var.W1 || pd2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((pd2Var.getBackgroundDrawableRight() + (wd2Var2 != null ? wd2Var2.i0 : 0.0f)) - nm.M(10 + ((!pd2Var.W5.c4() || pd2Var.I6 || pd2Var.M) ? 0 : 6))) - pd2Var.getExtraTextX();
            if (pd2Var.W1) {
                Y1 = nm.M(14.0f) + pd2Var.Gb;
                M2 = pd2Var.s0 - nm.M(10.0f);
            } else {
                if (pd2Var.X1) {
                    Y1 = pd2Var.Gb + nm.M(14.0f);
                    i2 = pd2Var.s0;
                    M3 = nm.M(1.0f);
                } else {
                    if (!pd2Var.W5.E4()) {
                        if (pd2Var.W5.c4()) {
                            i = pd2Var.getExtraTextX() + nm.M(12.0f) + pd2Var.V6;
                            f2 = 1.0f;
                            if (pd2Var.W5.D == 19) {
                                i -= Math.max(0, (nm.M(14.0f) + (Math.max(pd2Var.f8, pd2Var.h8) + i)) - nm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = pd2Var.I6;
                            int i23 = pd2Var.V6;
                            if (z6) {
                                M = nm.M(12.0f) + i23;
                                extraTextX = pd2Var.getExtraTextX();
                            } else {
                                M = nm.M(pd2Var.M ? 12.0f : 18.0f) + i23;
                                extraTextX = pd2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + wd2Var2.h0)) - nm.M(1.33f);
                        int i24 = pd2Var.t0;
                        Y1 = wd2Var2.u2 ? nm.Y1(wd2Var2.N1, wd2Var2.t2, i24) : i24;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i25 = pd2Var.Z1;
                        if (wd2Var2 == null && wd2Var2.L1) {
                            i4 = M2;
                            i25 = nm.Y1(wd2Var2.N1, wd2Var2.K1, i25);
                        } else {
                            i4 = M2;
                        }
                        int i26 = i25;
                        al9Var = pd2Var.w8;
                        if (al9Var == null) {
                            al9Var = new al9(pd2Var);
                            pd2Var.w8 = al9Var;
                        }
                        yle.S2.setColor(al9Var.a(pd2Var.W5, pd2Var.Va, pd2Var.Wa, pd2Var.Dc, 3));
                        al9 al9Var3 = pd2Var.w8;
                        byte b7 = pd2Var.B2;
                        al9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (pd2Var.W5.E4() || pd2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !pd2Var.x2 || (b = pd2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = pd2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!pd2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || pd2Var.A1 || b == 26);
                        id2 id2Var = pd2Var.Eb;
                        z = id2Var == null && id2Var.p1(pd2Var, 2);
                        if (!pd2Var.X1 || pd2Var.W5.J3() || pd2Var.W5.U4()) {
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
                                this.w = new m61(pd2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i26 + (pd2Var.x2 ? nm.M(42.0f) : 0)) / f36) + Y1);
                            RectF rectF6 = nm.P;
                            rectF6.set(f3, Y1 - nm.M(6.0f), i4 + i3, Y1 + i26 + (pd2Var.x2 ? nm.M(42.0f) : 0));
                            pd2Var.w8.o(z);
                            float floor = (float) Math.floor(apa.U0 / (pd2Var.W5.E4() ? f36 : 3.0f));
                            al9 al9Var4 = pd2Var.w8;
                            if (z8) {
                                boolean z10 = wd2Var2.v1;
                                boolean z11 = pd2Var.A1;
                                if (z10) {
                                    f34 = wd2Var2.N1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = nm.M(18.0f) + dd2Var2.R0;
                                StaticLayout staticLayout = pd2Var.j2;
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
                            al9Var4.j(f33);
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            al9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i27 = pd2Var.w8.x;
                            qw9 qw9Var = this.x;
                            if (qw9Var == null) {
                                pd2Var.Db = i27;
                                qw9 W = yle.W(i27, 0, 0);
                                this.x = W;
                                W.setCallback(pd2Var);
                                yle.E1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(pd2Var);
                            } else if (pd2Var.Db != i27) {
                                pd2Var.Db = i27;
                                yle.G1(qw9Var, i27, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            pd2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            pd2Var.w8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (pd2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - nm.M(17.0f);
                            if (pd2Var.A1) {
                                dd2Var2.O0 = ((i7 + i5) - dd2Var2.Q0) - nm.M(6.0f);
                                dd2Var2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                dd2Var2.O0 = (pd2Var.X1 ? -nm.M(6.3f) : nm.M(f6)) + i7;
                                i9 = i6;
                                dd2Var2.P0 = i9;
                            }
                            if (wd2Var2 == null || !wd2Var2.v1) {
                                f30 = 2.0f;
                                if (!pd2Var.A1 && (b6 = pd2Var.P1) != 7 && b6 != b2) {
                                    dd2Var2.j0(M6);
                                }
                            } else {
                                if (!pd2Var.A1 && pd2Var.P1 != b2) {
                                    dd2Var2.j0((int) nm.V1(wd2Var2.r1, M6, wd2Var2.N1));
                                }
                                dd2Var2.O0 = nm.V1(wd2Var2.t1, dd2Var2.q(), wd2Var2.N1) - (dd2Var2.Q0 / 2.0f);
                                f30 = 2.0f;
                                dd2Var2.P0 = nm.V1(wd2Var2.u1, dd2Var2.r(), wd2Var2.N1) - (dd2Var2.R0 / 2.0f);
                            }
                            if (!pd2Var.A1 && pd2Var.B1) {
                                int M7 = nm.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int x = (int) oq1.x(dd2Var2.Q0, f39, f40, dd2Var2.O0);
                                pd2Var.Q3 = x;
                                int x2 = (int) oq1.x(dd2Var2.R0, f39, f40, dd2Var2.P0);
                                pd2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (pd2Var.lc && MediaController.x().H(pd2Var.W5) && (ryVar2 = MediaController.x().P0) != null && ryVar2.d && canvas2.isHardwareAccelerated()) {
                                pd2Var.Xb = true;
                                pd2Var.na = true;
                            } else {
                                id2 id2Var2 = pd2Var.Eb;
                                if (id2Var2 == null || id2Var2.R1() == null || !pd2Var.Eb.R1().g(pd2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        dd2Var2.setAlpha(f4);
                                        if (pd2Var.u()) {
                                            pd2Var.Xb = dd2Var2.g(canvas2);
                                        } else {
                                            pd2Var.Xb = true;
                                        }
                                        if (pd2Var.W5.E2()) {
                                            imageReceiver4.setAlpha(f4);
                                            pd2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        dd2Var2.setAlpha(1.0f);
                                    } else {
                                        if (pd2Var.u()) {
                                            pd2Var.Xb = dd2Var2.g(canvas2);
                                        } else {
                                            pd2Var.Xb = true;
                                        }
                                        if (pd2Var.W5.E2()) {
                                            pd2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (dd2Var2.R0 + nm.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (dd2Var2.R0 + nm.M(6.0f) + i9);
                        }
                        if (pd2Var.j2 == null) {
                            if (pd2Var.k2 != null) {
                                i10 += nm.M(f7);
                            }
                            int M8 = i10 - nm.M(f7);
                            int alpha = yle.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                yle.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(pd2Var.g2) > f8) {
                                f29 = ((i5 - nm.M(pd2Var.X1 ? 0.0f : 20.0f)) - pd2Var.i2) - pd2Var.g2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (pd2Var.X1 ? i8 : nm.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - nm.M(f8));
                            pd2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (pd2Var.k2 != null) {
                                float M10 = M9 + pd2Var.h2 + nm.M(12.0f);
                                pd2Var.n2 = M10;
                                pd2Var.o2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - nm.M(6.0f), pd2Var.o2 - nm.M(2.0f), pd2Var.n2 + pd2Var.l2 + nm.M(6.0f), pd2Var.o2 + pd2Var.m2 + nm.M(2.0f));
                                m61 m61Var = pd2Var.q2;
                                if (m61Var == null) {
                                    m61Var = new m61(pd2Var);
                                    pd2Var.q2 = m61Var;
                                }
                                float a2 = m61Var.a(0.1f);
                                int i28 = a2 != f8 ? 1 : i8;
                                if (i28 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                yle.G2.setColor(yle.S2.getColor());
                                int alpha2 = yle.G2.getAlpha();
                                yle.G2.setAlpha((int) (alpha * 0.11f));
                                int i29 = i28;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), yle.G2);
                                yle.G2.setAlpha(alpha2);
                                yle.W2.setColor(yle.S2.getColor());
                                yle.W2.setAlpha(yle.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(pd2Var.n2, pd2Var.o2);
                                pd2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i29 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = pd2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            yle.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!pd2Var.W1 || pd2Var.X1) && pd2Var.W5.m6(wd2Var2) != 0) {
                            i9 = y69.v(4.0f, pd2Var.W5.m6(wd2Var2), i9);
                            i10 = y69.v(4.0f, pd2Var.W5.m6(wd2Var2), i10);
                        }
                        int i30 = i9;
                        if (pd2Var.R1 && z8) {
                            if (pd2Var.A1) {
                                float f42 = (wd2Var2 == null || !wd2Var2.v1) ? 1.0f : wd2Var2.N1;
                                if (i10 != i30) {
                                    i10 = (int) ((nm.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - nm.M(17.0f);
                                f9 = 4.0f;
                                if (pd2Var.A1 || pd2Var.B2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i30;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = nm.Q;
                                    int M12 = nm.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i30;
                                    f10 = f43;
                                    rect.set(M12, i10, y69.v(f43, i7, M11), ((int) dd2Var2.R0) + i10);
                                    RectF rectF7 = nm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = pd2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (dd2Var2.m() != null) {
                                                int[] b8 = tlh.b(dd2Var2.m(), yle.i1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = pd2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = pd2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = pd2Var.qa;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            pd2Var.qa = new Path();
                                        }
                                        pd2Var.qa.addRoundRect(rectF7, nm.M(4.0f), nm.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(pd2Var.qa);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((pd2Var.G2 - dd2Var2.Q0) - nm.M(f10)) - (wd2Var2 == null ? 0.0f : pd2Var.W5.c4() ? wd2Var2.h0 : -wd2Var2.i0)) / 2.0f;
                                }
                                if (pd2Var.D2 != 0) {
                                    float M13 = nm.M(f10) + i12;
                                    dd2Var2.O0 = oq1.x(this.r, dd2Var2.Q0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    dd2Var2.P0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, dd2Var2.w());
                                    yle.G2.setColor(so2.p(pd2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, nm.M(4.0f), nm.M(4.0f), yle.G2);
                                } else {
                                    dd2Var2.O0 = f26 + f5 + nm.M(f10);
                                    dd2Var2.P0 = i10;
                                }
                                if (pd2Var.B2 != 17) {
                                    if (wd2Var2 != null && wd2Var2.v1) {
                                        if (!pd2Var.A1 && pd2Var.P1 != 1) {
                                            dd2Var2.j0((int) nm.V1(wd2Var2.r1, M11, wd2Var2.N1));
                                        }
                                        dd2Var2.O0 = nm.V1(wd2Var2.t1, dd2Var2.q(), wd2Var2.N1) - (dd2Var2.Q0 / 2.0f);
                                        dd2Var2.P0 = nm.V1(wd2Var2.u1, dd2Var2.r(), wd2Var2.N1) - (dd2Var2.R0 / 2.0f);
                                    } else if (!pd2Var.A1 && pd2Var.P1 != 1) {
                                        dd2Var2.j0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(dd2Var2.O0, dd2Var2.P0, dd2Var2.v(), dd2Var2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        yle.G2.setShader(null);
                                        yle.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            yle.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = wf0.d(wf0.c(nm.u1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        yle.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            yle.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        bp7 bp7Var = new bp7(this.j, this.l, this.m, this.n);
                                        this.q = bp7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            dd2Var2.U(bp7Var.h);
                                        }
                                        if (!dd2Var2.C()) {
                                            bp7 bp7Var2 = this.q;
                                            bp7Var2.U = nm.M(4.0f);
                                            bp7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    bp7 bp7Var3 = this.q;
                                    if (bp7Var3 != null) {
                                        bp7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (pd2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(dd2Var2.O0, dd2Var2.P0, dd2Var2.v(), dd2Var2.w(), yle.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, nm.M(4.0f), nm.M(4.0f), yle.G2);
                                    }
                                    yle.G2.setShader(null);
                                    yle.G2.setAlpha(ex7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (pd2Var.R1 && pd2Var.x2 && pd2Var.B2 != 9) {
                                    if (pd2Var.B1) {
                                        int M14 = nm.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) oq1.x(dd2Var2.Q0, f45, 2.0f, dd2Var2.O0);
                                        pd2Var.Q3 = x3;
                                        int x4 = (int) oq1.x(dd2Var2.R0, f45, 2.0f, dd2Var2.P0);
                                        pd2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    id2 id2Var3 = pd2Var.Eb;
                                    if (id2Var3 != null && id2Var3.R1() != null && pd2Var.Eb.R1().g(pd2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        dd2Var2.setAlpha(f4);
                                        if (pd2Var.u()) {
                                            pd2Var.Xb = dd2Var2.g(canvas2);
                                        } else {
                                            pd2Var.Xb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (pd2Var.W5.E2()) {
                                            imageReceiver.setAlpha(f4);
                                            pd2Var.O0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        dd2Var2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (pd2Var.u()) {
                                            pd2Var.Xb = dd2Var2.g(canvas2);
                                        } else {
                                            pd2Var.Xb = true;
                                        }
                                        if (pd2Var.W5.E2()) {
                                            pd2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (wd2Var2 == null || !wd2Var2.h) {
                                    f13 = 6.0f;
                                    g = mob.g(dd2Var2.R0, nm.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    g = mob.g(wd2Var2.q0, nm.M(6.0f), f27, i19);
                                }
                                i10 = (int) g;
                                if (pd2Var.W5.c4()) {
                                    TextPaint textPaint = yle.S2;
                                    int i31 = yle.Qc;
                                    f14 = f11;
                                    int i32 = (int) (f4 * 255.0f);
                                    textPaint.setColor(so2.p(pd2Var.h2(i31), i32));
                                    yle.T2.setColor(so2.p(pd2Var.h2(i31), i32));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = yle.S2;
                                    int i33 = yle.Pc;
                                    int i34 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(so2.p(pd2Var.h2(i33), i34));
                                    yle.T2.setColor(so2.p(pd2Var.h2(i33), i34));
                                }
                                if (pd2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - nm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - nm.M(20.0f)) - this.f) - this.g : 0), (i10 - nm.M(3.0f)) + (!wd2Var2.u2 ? (-wd2Var2.k0) + wd2Var2.j0 : f12));
                                    TextPaint paint = pd2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    pd2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += pd2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - nm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - nm.M(20.0f)) - this.d) - this.e : 0), (i10 - nm.M(3.0f)) + (!wd2Var2.u2 ? (-wd2Var2.k0) + wd2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (pd2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    int i35 = i10;
                                    if (i11 == 0) {
                                        i11 = i35 - nm.M(1.0f);
                                    }
                                    pd2Var.b2 = i35 - nm.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(pd2Var.f2) > 1 ? ((i14 - nm.M(20.0f)) - pd2Var.e2) - pd2Var.f2 : 0), pd2Var.b2 + (!wd2Var2.u2 ? (-wd2Var2.k0) + wd2Var2.j0 : f12));
                                    if (pd2Var.B0 == -10 && pd2Var.A4.g(canvas2)) {
                                        pd2Var.invalidate();
                                    }
                                    pd2Var.q1(canvas2, -2);
                                    id2 id2Var4 = pd2Var.Eb;
                                    if (id2Var4 != null && id2Var4.k2() != null && pd2Var.getDelegate().k2().y(pd2Var.W5)) {
                                        pd2Var.Eb.k2().Y(pd2Var.W5.c4(), pd2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = pd2Var.s2.getPaint();
                                    if (z3 && (dc7Var = pd2Var.W5) != null && !dc7Var.c4() && (al9Var2 = pd2Var.w8) != null) {
                                        paint3.linkColor = al9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    pd2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = pd2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    wd2Var = wd2Var2;
                                    dd2Var = dd2Var2;
                                    nn.drawAnimatedEmojis(canvas2, staticLayout2, pd2Var.ob, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, pd2Var.R1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = pd2Var.h2(pd2Var.W5.c4() ? yle.Sc : yle.Rc);
                                    i10 = pd2Var.s2.getLineBottom(r2.getLineCount() - 1) + i35;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    wd2Var = wd2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    dd2Var = dd2Var2;
                                }
                                int i36 = i11;
                                if (pd2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    int M15 = i15 - nm.M(17.0f);
                                    if (pd2Var.A1) {
                                        dd2Var.O0 = ((i12 + i15) - dd2Var.Q0) - nm.M(f13);
                                        dd2Var.P0 = i36;
                                    } else {
                                        dd2Var.O0 = i12 + (pd2Var.X1 ? -nm.M(6.3f) : nm.M(f10));
                                        dd2Var.P0 = i10;
                                    }
                                    if (wd2Var != null && wd2Var.v1) {
                                        if (!pd2Var.A1 && pd2Var.P1 != 1) {
                                            dd2Var.j0((int) nm.V1(wd2Var.r1, M15, wd2Var.N1));
                                        }
                                        dd2Var.O0 = nm.V1(wd2Var.t1, dd2Var.q(), wd2Var.N1) - (dd2Var.Q0 / f14);
                                        dd2Var.P0 = nm.V1(wd2Var.u1, dd2Var.r(), wd2Var.N1) - (dd2Var.R0 / f14);
                                    } else if (!pd2Var.A1 && (b5 = pd2Var.P1) != 7 && b5 != 1) {
                                        dd2Var.j0(M15);
                                    }
                                    if (pd2Var.A1 || !pd2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = nm.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int x5 = (int) oq1.x(dd2Var.Q0, f46, f16, dd2Var.O0);
                                        pd2Var.Q3 = x5;
                                        int x6 = (int) oq1.x(dd2Var.R0, f46, f16, dd2Var.P0);
                                        pd2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (pd2Var.lc && MediaController.x().H(pd2Var.W5) && (ryVar = MediaController.x().P0) != null && ryVar.d && canvas2.isHardwareAccelerated()) {
                                        pd2Var.Xb = true;
                                        pd2Var.na = true;
                                    } else {
                                        id2 id2Var5 = pd2Var.Eb;
                                        if (id2Var5 == null || id2Var5.R1() == null || !pd2Var.Eb.R1().g(pd2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                dd2Var.setAlpha(f15);
                                                if (pd2Var.u()) {
                                                    pd2Var.Xb = dd2Var.g(canvas2);
                                                } else {
                                                    pd2Var.Xb = true;
                                                }
                                                if (pd2Var.W5.E2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    pd2Var.O0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                dd2Var.setAlpha(f24);
                                            } else {
                                                if (pd2Var.u()) {
                                                    pd2Var.Xb = dd2Var.g(canvas2);
                                                } else {
                                                    pd2Var.Xb = true;
                                                }
                                                if (pd2Var.W5.E2()) {
                                                    pd2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = pd2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    pd2Var.S3 = (int) (dd2Var.O0 + nm.M(8.0f));
                                    int M17 = (int) (dd2Var.P0 + nm.M(8.0f));
                                    pd2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = pd2Var.U0;
                                    int i37 = pd2Var.S3;
                                    radialProgress22.o(i37, M17, nm.M(24.0f) + i37, nm.M(24.0f) + pd2Var.T3);
                                }
                                Paint j2 = pd2Var.j2("paintChatTimeBackground");
                                if (this.h == null && dd2Var.U0) {
                                    int M18 = (int) (((dd2Var.O0 + dd2Var.Q0) - nm.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((dd2Var.P0 + dd2Var.R0) - nm.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - nm.M(f9), M19 - nm.M(1.5f), nm.M(f9) + this.c + M18, nm.M(14.5f) + M19);
                                    int alpha6 = j2.getAlpha();
                                    j2.setAlpha((int) (alpha6 * pd2Var.r4));
                                    yle.D2.setAlpha((int) (pd2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), j2);
                                    j2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    yle.D2.setAlpha(ex7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (pd2Var.t2 != null && ((!(z5 = pd2Var.R1) || dd2Var.U0) && pd2Var.D2 == 0)) {
                                    if (pd2Var.W1 && !pd2Var.X1 && pd2Var.P1 != 8) {
                                        i17 = (int) (((dd2Var.O0 + dd2Var.Q0) - nm.M(f17)) - pd2Var.c2);
                                        i10 = (int) ((dd2Var.P0 + dd2Var.R0) - nm.M(f19));
                                        rectF3.set(i17 - nm.M(f9), i10 - nm.M(f20), nm.M(f9) + pd2Var.c2 + i17, nm.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), pd2Var.j2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (dd2Var.O0 + nm.M(8.5f));
                                        i10 = (int) (dd2Var.P0 + nm.M(f13));
                                        rectF3.set(M20 - nm.M(f9), i10 - nm.M(f20), nm.M(f9) + pd2Var.c2 + M20, nm.M(pd2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), j2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (pd2Var.X1) {
                                        if (pd2Var.R1) {
                                            yle.F2.setColor(pd2Var.h2(yle.ud));
                                        } else if (pd2Var.W5.c4()) {
                                            yle.F2.setColor(pd2Var.h2(yle.Qc));
                                        } else {
                                            yle.F2.setColor(pd2Var.h2(yle.Pc));
                                        }
                                    }
                                    pd2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                pd2Var.G1(canvas2, pd2Var.w8.h());
                                int i38 = i12;
                                pd2Var.S.b(canvas2, pd2Var.Gb, i38, pd2Var.Dc);
                                pd2Var.T.b(canvas2, pd2Var.Gb, i38, pd2Var.Dc);
                                if (pd2Var.x2) {
                                    if (pd2Var.W5.c4()) {
                                        int h2 = pd2Var.h2(yle.Ib);
                                        if (pd2Var.u8 == null) {
                                            if (pd2Var.B2 == 27) {
                                                i22 = pd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                pd2Var.u8 = i22;
                                            } else {
                                                i22 = pd2Var.i2("drawableMsgOutInstant");
                                                pd2Var.u8 = i22;
                                            }
                                            pd2Var.t8 = h2;
                                            i22.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (pd2Var.t8 != h2) {
                                            Drawable drawable2 = pd2Var.u8;
                                            pd2Var.t8 = h2;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(h2, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = pd2Var.u8;
                                        yle.G2.setColor(h2);
                                        yle.W1.setColor(yle.q1(0.1f, h2));
                                        uh6 uh6Var2 = this.s;
                                        if (uh6Var2 != null) {
                                            uh6Var2.g(yle.q1(0.1f, h2), yle.q1(0.3f, h2), yle.q1(0.3f, h2), yle.q1(1.2f, h2));
                                        }
                                    } else {
                                        int h22 = pd2Var.h2(yle.vd);
                                        if (pd2Var.w8 != null && !pd2Var.W5.U4()) {
                                            h22 = pd2Var.w8.h();
                                        }
                                        if (pd2Var.u8 == null) {
                                            byte b9 = pd2Var.B2;
                                            if (b9 == 16) {
                                                mutate = pd2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                pd2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = pd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                pd2Var.u8 = mutate;
                                            } else {
                                                mutate = pd2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                pd2Var.u8 = mutate;
                                            }
                                            pd2Var.t8 = h22;
                                            mutate.setColorFilter(new PorterDuffColorFilter(h22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (pd2Var.t8 != h22) {
                                            Drawable drawable3 = pd2Var.u8;
                                            pd2Var.t8 = h22;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(h22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = pd2Var.u8;
                                        yle.G2.setColor(h22);
                                        yle.W1.setColor(yle.q1(0.1f, h22));
                                        uh6 uh6Var3 = this.s;
                                        if (uh6Var3 != null) {
                                            uh6Var3.g(yle.q1(0.1f, h22), yle.q1(0.3f, h22), yle.q1(0.3f, h22), yle.q1(1.2f, h22));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = nm.M(14.0f) + i13 + i26;
                                        int alpha7 = yle.G2.getAlpha();
                                        yle.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(nm.M(f10) + i38, nm.M(f18) + r3, (i38 + i15) - nm.M(7.0f), Math.max(1, nm.M(0.66f)) + nm.M(f18) + r3, yle.G2);
                                        canvas2 = canvas;
                                        yle.G2.setAlpha(alpha7);
                                        byte b10 = pd2Var.B2;
                                        float M22 = nm.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + pd2Var.v2;
                                        float x7 = oq1.x(i15, M22, f18, f5);
                                        byte b11 = pd2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = nm.M(1.0f) + M21;
                                            int M24 = nm.M(9.0f);
                                            int M25 = nm.M(13.0f);
                                            if (drawable4 != null) {
                                                int i39 = (int) x7;
                                                int i40 = (int) M23;
                                                drawable4.setBounds(i39, i40, M24 + i39, M25 + i40);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = nm.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i41 = (int) x7;
                                            int i42 = M21;
                                            drawable4.setBounds(i41, i42, drawable4.getIntrinsicWidth() + i41, drawable4.getIntrinsicHeight() + i42);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = nm.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                x7 -= nm.M(11.0f);
                                                float M26 = M22 + x7 + nm.M(f9);
                                                float M27 = M21 - nm.M(2.0f);
                                                int M28 = nm.M(18.0f);
                                                int M29 = nm.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i43 = (int) M26;
                                                    int i44 = (int) M27;
                                                    drawable4.setBounds(i43, i44, M28 + i43, M29 + i44);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (pd2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - pd2Var.w2, M21);
                                                pd2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (pd2Var.u2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i45 = i13 + i26;
                                        if (pd2Var.W5.U4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = nm.M(f10) + i45;
                                        uh6 uh6Var4 = this.s;
                                        if (uh6Var4 != null && !z2 && !uh6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        uh6 uh6Var5 = this.s;
                                        if (uh6Var5 == null) {
                                            if (z2) {
                                                uh6 uh6Var6 = new uh6();
                                                this.s = uh6Var6;
                                                uh6Var6.x.setStrokeWidth(nm.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (uh6Var5.c() || this.s.d())) {
                                            uh6 uh6Var7 = this.s;
                                            f22 = 9.0f;
                                            uh6Var7.b = -1L;
                                            uh6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, pd2Var.G2 + i38, nm.M(36.0f) + M30);
                                            float a3 = pd2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            pd2Var.O2[0] = 0;
                                            pd2Var.C0(0);
                                            pd2Var.M2[0].setBounds(i38, M30, pd2Var.G2 + i38, nm.M(36.0f) + M30);
                                            pd2Var.M2[0].draw(canvas2);
                                            uh6Var = this.s;
                                            if (uh6Var != null || uh6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                pd2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, nm.M(f23), nm.M(f23), yle.W1);
                                            b4 = pd2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((pd2Var.F2 + pd2Var.E2) + i38) - nm.M(15.0f);
                                                int M32 = nm.M(11.5f) + M30;
                                                int M33 = nm.M(f22);
                                                int M34 = nm.M(13.0f);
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
                                                this.u.setColor(yle.G2.getColor());
                                                this.u.setStrokeWidth(nm.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - nm.M(11.0f), rectF8.top + nm.M(f23));
                                                this.t.lineTo(rectF8.right - nm.M(f23), rectF8.top + nm.M(f23));
                                                this.t.lineTo(rectF8.right - nm.M(f23), rectF8.top + nm.M(11.0f));
                                                this.t.moveTo(rectF8.right - nm.O(11.66f), rectF8.top + nm.M(11.66f));
                                                this.t.lineTo(rectF8.right - nm.M(f23), rectF8.top + nm.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (pd2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(pd2Var.E2 + i38, nm.M(10.5f) + M30);
                                                pd2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, pd2Var.G2 + i38, nm.M(36.0f) + M30);
                                        float a32 = pd2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        pd2Var.O2[0] = 0;
                                        pd2Var.C0(0);
                                        pd2Var.M2[0].setBounds(i38, M30, pd2Var.G2 + i38, nm.M(36.0f) + M30);
                                        pd2Var.M2[0].draw(canvas2);
                                        uh6Var = this.s;
                                        if (uh6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, nm.M(f23), nm.M(f23), yle.W1);
                                        b4 = pd2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (pd2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (wd2Var2 != null && wd2Var2.v1) {
                                i10 = (int) sh4.z(f8, wd2Var2.N1, (i10 != i30 ? nm.M(2.0f) : i8) + wd2Var2.s1 + nm.M(6.0f), i10);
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
                        if (pd2Var.W5.c4()) {
                        }
                        if (pd2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (pd2Var.s2 != null) {
                        }
                        int i362 = i11;
                        if (pd2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = pd2Var.P1;
                        if (b3 != 4) {
                        }
                        pd2Var.S3 = (int) (dd2Var.O0 + nm.M(8.0f));
                        int M172 = (int) (dd2Var.P0 + nm.M(8.0f));
                        pd2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = pd2Var.U0;
                        int i372 = pd2Var.S3;
                        radialProgress222.o(i372, M172, nm.M(24.0f) + i372, nm.M(24.0f) + pd2Var.T3);
                        Paint j22 = pd2Var.j2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (pd2Var.t2 != null) {
                            if (pd2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (pd2Var.X1) {
                            }
                            pd2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        pd2Var.G1(canvas2, pd2Var.w8.h());
                        int i382 = i12;
                        pd2Var.S.b(canvas2, pd2Var.Gb, i382, pd2Var.Dc);
                        pd2Var.T.b(canvas2, pd2Var.Gb, i382, pd2Var.Dc);
                        if (pd2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    Y1 = pd2Var.t0 - nm.M(2.0f);
                    i2 = pd2Var.s0;
                    M3 = nm.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i252 = pd2Var.Z1;
            if (wd2Var2 == null) {
            }
            i4 = M2;
            int i262 = i252;
            al9Var = pd2Var.w8;
            if (al9Var == null) {
            }
            yle.S2.setColor(al9Var.a(pd2Var.W5, pd2Var.Va, pd2Var.Wa, pd2Var.Dc, 3));
            al9 al9Var32 = pd2Var.w8;
            byte b72 = pd2Var.B2;
            al9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (pd2Var.W5.E4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            id2 id2Var6 = pd2Var.Eb;
            if (id2Var6 == null) {
            }
            if (pd2Var.X1) {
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
            if (pd2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (pd2Var.j2 == null) {
            }
            if (!pd2Var.W1) {
            }
            i9 = y69.v(4.0f, pd2Var.W5.m6(wd2Var2), i9);
            i10 = y69.v(4.0f, pd2Var.W5.m6(wd2Var2), i10);
            int i302 = i9;
            if (pd2Var.R1) {
                if (pd2Var.A1) {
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
            if (pd2Var.W5.c4()) {
            }
            if (pd2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (pd2Var.s2 != null) {
            }
            int i3622 = i11;
            if (pd2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = pd2Var.P1;
            if (b3 != 4) {
            }
            pd2Var.S3 = (int) (dd2Var.O0 + nm.M(8.0f));
            int M1722 = (int) (dd2Var.P0 + nm.M(8.0f));
            pd2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = pd2Var.U0;
            int i3722 = pd2Var.S3;
            radialProgress2222.o(i3722, M1722, nm.M(24.0f) + i3722, nm.M(24.0f) + pd2Var.T3);
            Paint j222 = pd2Var.j2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (pd2Var.t2 != null) {
            }
            pd2Var.G1(canvas2, pd2Var.w8.h());
            int i3822 = i12;
            pd2Var.S.b(canvas2, pd2Var.Gb, i3822, pd2Var.Dc);
            pd2Var.T.b(canvas2, pd2Var.Gb, i3822, pd2Var.Dc);
            if (pd2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
