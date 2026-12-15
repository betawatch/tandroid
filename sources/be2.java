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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class be2 {
    public final yd2 a;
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
    public xn7 q;
    public int r;
    public nh6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public e61 w;
    public wv9 x;

    public be2(yd2 yd2Var) {
        this.a = yd2Var;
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
        zj9 zj9Var;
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
        fe2 fe2Var;
        int i15;
        RectF rectF2;
        int i16;
        hm hmVar;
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
        nh6 nh6Var;
        float f23;
        byte b4;
        int M4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        gy gyVar;
        ab7 ab7Var;
        zj9 zj9Var2;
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
        gy gyVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        yd2 yd2Var = this.a;
        RadialProgress2 radialProgress2 = yd2Var.Q0;
        ImageReceiver imageReceiver4 = yd2Var.V0;
        RectF rectF4 = yd2Var.M2;
        RectF rectF5 = yd2Var.f4;
        fe2 fe2Var2 = yd2Var.Ab;
        hm hmVar2 = yd2Var.U0;
        if (yd2Var.T5.s4() || yd2Var.T5.I4() || yd2Var.R1 || yd2Var.T1 || yd2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((yd2Var.getBackgroundDrawableRight() + (fe2Var2 != null ? fe2Var2.i0 : 0.0f)) - bm.M(10 + ((!yd2Var.T5.Q3() || yd2Var.F6 || yd2Var.J) ? 0 : 6))) - yd2Var.getExtraTextX();
            if (yd2Var.T1) {
                X1 = bm.M(14.0f) + yd2Var.mb;
                M2 = yd2Var.p0 - bm.M(10.0f);
            } else {
                if (yd2Var.U1) {
                    X1 = yd2Var.mb + bm.M(14.0f);
                    i2 = yd2Var.p0;
                    M3 = bm.M(1.0f);
                } else {
                    if (!yd2Var.T5.s4()) {
                        if (yd2Var.T5.Q3()) {
                            i = yd2Var.getExtraTextX() + bm.M(12.0f) + yd2Var.S6;
                            f2 = 1.0f;
                            if (yd2Var.T5.D == 19) {
                                i -= Math.max(0, (bm.M(14.0f) + (Math.max(yd2Var.c8, yd2Var.e8) + i)) - bm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = yd2Var.F6;
                            int i22 = yd2Var.S6;
                            if (z6) {
                                M = bm.M(12.0f) + i22;
                                extraTextX = yd2Var.getExtraTextX();
                            } else {
                                M = bm.M(yd2Var.J ? 12.0f : 18.0f) + i22;
                                extraTextX = yd2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + fe2Var2.h0)) - bm.M(1.33f);
                        int i23 = yd2Var.q0;
                        X1 = fe2Var2.s2 ? bm.X1(fe2Var2.L1, fe2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = yd2Var.W1;
                        if (fe2Var2 == null && fe2Var2.J1) {
                            i4 = M2;
                            i24 = bm.X1(fe2Var2.L1, fe2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        zj9Var = yd2Var.t8;
                        if (zj9Var == null) {
                            zj9Var = new zj9(yd2Var);
                            yd2Var.t8 = zj9Var;
                        }
                        cyb.S2.setColor(zj9Var.a(yd2Var.T5, yd2Var.Ba, yd2Var.Ca, yd2Var.ic, 3));
                        zj9 zj9Var3 = yd2Var.t8;
                        byte b7 = yd2Var.y2;
                        zj9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (yd2Var.T5.s4() || yd2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !yd2Var.u2 || (b = yd2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = yd2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!yd2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || yd2Var.x1 || b == 26);
                        sd2 sd2Var = yd2Var.kb;
                        z = sd2Var == null && sd2Var.B1(yd2Var, 2);
                        if (!yd2Var.U1 || yd2Var.T5.x3() || yd2Var.T5.I4()) {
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
                                this.w = new e61(yd2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (yd2Var.u2 ? bm.M(42.0f) : 0)) / f36) + X1);
                            RectF rectF6 = bm.P;
                            rectF6.set(f3, X1 - bm.M(6.0f), i4 + i3, X1 + i25 + (yd2Var.u2 ? bm.M(42.0f) : 0));
                            yd2Var.t8.o(z);
                            float floor = (float) Math.floor(goa.U0 / (yd2Var.T5.s4() ? f36 : 3.0f));
                            zj9 zj9Var4 = yd2Var.t8;
                            if (z8) {
                                boolean z10 = fe2Var2.t1;
                                boolean z11 = yd2Var.x1;
                                if (z10) {
                                    f34 = fe2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = bm.M(18.0f) + hmVar2.O0;
                                StaticLayout staticLayout = yd2Var.g2;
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
                            zj9Var4.j(f33);
                            i6 = X1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            zj9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = yd2Var.t8.x;
                            wv9 wv9Var = this.x;
                            if (wv9Var == null) {
                                yd2Var.jb = i26;
                                wv9 V = cyb.V(i26, 0, 0);
                                this.x = V;
                                V.setCallback(yd2Var);
                                cyb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(yd2Var);
                            } else if (yd2Var.jb != i26) {
                                yd2Var.jb = i26;
                                cyb.F1(wv9Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            yd2Var.t8.f(canvas, rectF6, f);
                            b2 = 1;
                            yd2Var.t8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (yd2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - bm.M(17.0f);
                            if (yd2Var.x1) {
                                hmVar2.L0 = ((i7 + i5) - hmVar2.N0) - bm.M(6.0f);
                                hmVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                hmVar2.L0 = (yd2Var.U1 ? -bm.M(6.3f) : bm.M(f6)) + i7;
                                i9 = i6;
                                hmVar2.M0 = i9;
                            }
                            if (fe2Var2 == null || !fe2Var2.t1) {
                                f30 = 2.0f;
                                if (!yd2Var.x1 && (b6 = yd2Var.M1) != 7 && b6 != b2) {
                                    hmVar2.l0(M6);
                                }
                            } else {
                                if (!yd2Var.x1 && yd2Var.M1 != b2) {
                                    hmVar2.l0((int) bm.U1(fe2Var2.p1, M6, fe2Var2.L1));
                                }
                                hmVar2.L0 = bm.U1(fe2Var2.r1, hmVar2.r(), fe2Var2.L1) - (hmVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                hmVar2.M0 = bm.U1(fe2Var2.s1, hmVar2.s(), fe2Var2.L1) - (hmVar2.O0 / 2.0f);
                            }
                            if (!yd2Var.x1 && yd2Var.y1) {
                                int M7 = bm.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int y = (int) ds1.y(hmVar2.N0, f39, f40, hmVar2.L0);
                                yd2Var.N3 = y;
                                int y2 = (int) ds1.y(hmVar2.O0, f39, f40, hmVar2.M0);
                                yd2Var.O3 = y2;
                                radialProgress2.o(y, y2, y + M7, y2 + M7);
                            }
                            if (yd2Var.Qb && MediaController.y().H(yd2Var.T5) && (gyVar2 = MediaController.y().M0) != null && gyVar2.d && canvas2.isHardwareAccelerated()) {
                                yd2Var.Cb = true;
                                yd2Var.X9 = true;
                            } else {
                                sd2 sd2Var2 = yd2Var.kb;
                                if (sd2Var2 == null || sd2Var2.Y1() == null || !yd2Var.kb.Y1().g(yd2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        hmVar2.setAlpha(f4);
                                        if (yd2Var.w()) {
                                            yd2Var.Cb = hmVar2.g(canvas2);
                                        } else {
                                            yd2Var.Cb = true;
                                        }
                                        if (yd2Var.T5.u2()) {
                                            imageReceiver4.setAlpha(f4);
                                            yd2Var.M0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        hmVar2.setAlpha(1.0f);
                                    } else {
                                        if (yd2Var.w()) {
                                            yd2Var.Cb = hmVar2.g(canvas2);
                                        } else {
                                            yd2Var.Cb = true;
                                        }
                                        if (yd2Var.T5.u2()) {
                                            yd2Var.M0(canvas2);
                                        }
                                    }
                                    i10 = (int) (hmVar2.O0 + bm.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (hmVar2.O0 + bm.M(6.0f) + i9);
                        }
                        if (yd2Var.g2 == null) {
                            if (yd2Var.h2 != null) {
                                i10 += bm.M(f7);
                            }
                            int M8 = i10 - bm.M(f7);
                            int alpha = cyb.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                cyb.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(yd2Var.d2) > f8) {
                                f29 = ((i5 - bm.M(yd2Var.U1 ? 0.0f : 20.0f)) - yd2Var.f2) - yd2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (yd2Var.U1 ? i8 : bm.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - bm.M(f8));
                            yd2Var.g2.draw(canvas2);
                            canvas2.restore();
                            if (yd2Var.h2 != null) {
                                float M10 = M9 + yd2Var.e2 + bm.M(12.0f);
                                yd2Var.k2 = M10;
                                yd2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - bm.M(6.0f), yd2Var.l2 - bm.M(2.0f), yd2Var.k2 + yd2Var.i2 + bm.M(6.0f), yd2Var.l2 + yd2Var.j2 + bm.M(2.0f));
                                e61 e61Var = yd2Var.n2;
                                if (e61Var == null) {
                                    e61Var = new e61(yd2Var);
                                    yd2Var.n2 = e61Var;
                                }
                                float a2 = e61Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                cyb.G2.setColor(cyb.S2.getColor());
                                int alpha2 = cyb.G2.getAlpha();
                                cyb.G2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), cyb.G2);
                                cyb.G2.setAlpha(alpha2);
                                cyb.W2.setColor(cyb.S2.getColor());
                                cyb.W2.setAlpha(cyb.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(yd2Var.k2, yd2Var.l2);
                                yd2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = yd2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            cyb.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!yd2Var.T1 || yd2Var.U1) && yd2Var.T5.a6(fe2Var2) != 0) {
                            i9 = ps9.v(4.0f, yd2Var.T5.a6(fe2Var2), i9);
                            i10 = ps9.v(4.0f, yd2Var.T5.a6(fe2Var2), i10);
                        }
                        int i29 = i9;
                        if (yd2Var.O1 && z8) {
                            if (yd2Var.x1) {
                                float f42 = (fe2Var2 == null || !fe2Var2.t1) ? 1.0f : fe2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((bm.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - bm.M(17.0f);
                                f9 = 4.0f;
                                if (yd2Var.x1 || yd2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = bm.Q;
                                    int M12 = bm.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, ps9.v(f43, i7, M11), ((int) hmVar2.O0) + i10);
                                    RectF rectF7 = bm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = yd2Var.h4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (hmVar2.n() != null) {
                                                int[] b8 = lue.b(hmVar2.n(), cyb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = yd2Var.h4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = yd2Var.h4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = yd2Var.aa;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            yd2Var.aa = new Path();
                                        }
                                        yd2Var.aa.addRoundRect(rectF7, bm.M(4.0f), bm.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(yd2Var.aa);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((yd2Var.D2 - hmVar2.N0) - bm.M(f10)) - (fe2Var2 == null ? 0.0f : yd2Var.T5.Q3() ? fe2Var2.h0 : -fe2Var2.i0)) / 2.0f;
                                }
                                if (yd2Var.A2 != 0) {
                                    float M13 = bm.M(f10) + i12;
                                    hmVar2.L0 = ds1.y(this.r, hmVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    hmVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, hmVar2.x());
                                    cyb.G2.setColor(hp2.o(yd2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, bm.M(4.0f), bm.M(4.0f), cyb.G2);
                                } else {
                                    hmVar2.L0 = f26 + f5 + bm.M(f10);
                                    hmVar2.M0 = i10;
                                }
                                if (yd2Var.y2 != 17) {
                                    if (fe2Var2 != null && fe2Var2.t1) {
                                        if (!yd2Var.x1 && yd2Var.M1 != 1) {
                                            hmVar2.l0((int) bm.U1(fe2Var2.p1, M11, fe2Var2.L1));
                                        }
                                        hmVar2.L0 = bm.U1(fe2Var2.r1, hmVar2.r(), fe2Var2.L1) - (hmVar2.N0 / 2.0f);
                                        hmVar2.M0 = bm.U1(fe2Var2.s1, hmVar2.s(), fe2Var2.L1) - (hmVar2.O0 / 2.0f);
                                    } else if (!yd2Var.x1 && yd2Var.M1 != 1) {
                                        hmVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(hmVar2.L0, hmVar2.M0, hmVar2.w(), hmVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        cyb.G2.setShader(null);
                                        cyb.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            cyb.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = hf0.d(hf0.c(bm.t1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        cyb.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            cyb.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        xn7 xn7Var = new xn7(this.j, this.l, this.m, this.n);
                                        this.q = xn7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            hmVar2.W(xn7Var.h);
                                        }
                                        if (!hmVar2.D()) {
                                            xn7 xn7Var2 = this.q;
                                            xn7Var2.U = bm.M(4.0f);
                                            xn7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    xn7 xn7Var3 = this.q;
                                    if (xn7Var3 != null) {
                                        xn7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (yd2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(hmVar2.L0, hmVar2.M0, hmVar2.w(), hmVar2.x(), cyb.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, bm.M(4.0f), bm.M(4.0f), cyb.G2);
                                    }
                                    cyb.G2.setShader(null);
                                    cyb.G2.setAlpha(rv7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (yd2Var.O1 && yd2Var.u2 && yd2Var.y2 != 9) {
                                    if (yd2Var.y1) {
                                        int M14 = bm.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int y3 = (int) ds1.y(hmVar2.N0, f45, 2.0f, hmVar2.L0);
                                        yd2Var.N3 = y3;
                                        int y4 = (int) ds1.y(hmVar2.O0, f45, 2.0f, hmVar2.M0);
                                        yd2Var.O3 = y4;
                                        radialProgress2.o(y3, y4, y3 + M14, M14 + y4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    sd2 sd2Var3 = yd2Var.kb;
                                    if (sd2Var3 != null && sd2Var3.Y1() != null && yd2Var.kb.Y1().g(yd2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        hmVar2.setAlpha(f4);
                                        if (yd2Var.w()) {
                                            yd2Var.Cb = hmVar2.g(canvas2);
                                        } else {
                                            yd2Var.Cb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (yd2Var.T5.u2()) {
                                            imageReceiver.setAlpha(f4);
                                            yd2Var.M0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        hmVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (yd2Var.w()) {
                                            yd2Var.Cb = hmVar2.g(canvas2);
                                        } else {
                                            yd2Var.Cb = true;
                                        }
                                        if (yd2Var.T5.u2()) {
                                            yd2Var.M0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (fe2Var2 == null || !fe2Var2.h) {
                                    f13 = 6.0f;
                                    u = ps9.u(hmVar2.O0, bm.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    u = ps9.u(fe2Var2.q0, bm.M(6.0f), f27, i19);
                                }
                                i10 = (int) u;
                                if (yd2Var.T5.Q3()) {
                                    TextPaint textPaint = cyb.S2;
                                    int i30 = cyb.Qc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(hp2.o(yd2Var.a2(i30), i31));
                                    cyb.T2.setColor(hp2.o(yd2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = cyb.S2;
                                    int i32 = cyb.Pc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(hp2.o(yd2Var.a2(i32), i33));
                                    cyb.T2.setColor(hp2.o(yd2Var.a2(i32), i33));
                                }
                                if (yd2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += bm.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - bm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(bm.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - bm.M(20.0f)) - this.f) - this.g : 0), (i10 - bm.M(3.0f)) + (!fe2Var2.s2 ? (-fe2Var2.k0) + fe2Var2.j0 : f12));
                                    TextPaint paint = yd2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    yd2Var.o2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += yd2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += bm.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - bm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(bm.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - bm.M(20.0f)) - this.d) - this.e : 0), (i10 - bm.M(3.0f)) + (!fe2Var2.s2 ? (-fe2Var2.k0) + fe2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (yd2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += bm.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - bm.M(1.0f);
                                    }
                                    yd2Var.Y1 = i34 - bm.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(bm.M(f10) + i12 + (Math.abs(yd2Var.c2) > 1 ? ((i14 - bm.M(20.0f)) - yd2Var.b2) - yd2Var.c2 : 0), yd2Var.Y1 + (!fe2Var2.s2 ? (-fe2Var2.k0) + fe2Var2.j0 : f12));
                                    if (yd2Var.y0 == -10 && yd2Var.x4.g(canvas2)) {
                                        yd2Var.invalidate();
                                    }
                                    yd2Var.n1(canvas2, -2);
                                    sd2 sd2Var4 = yd2Var.kb;
                                    if (sd2Var4 != null && sd2Var4.B2() != null && yd2Var.getDelegate().B2().y(yd2Var.T5)) {
                                        yd2Var.kb.B2().X(yd2Var.T5.Q3(), yd2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = yd2Var.p2.getPaint();
                                    if (z3 && (ab7Var = yd2Var.T5) != null && !ab7Var.Q3() && (zj9Var2 = yd2Var.t8) != null) {
                                        paint3.linkColor = zj9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    yd2Var.p2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = yd2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    fe2Var = fe2Var2;
                                    hmVar = hmVar2;
                                    bn.drawAnimatedEmojis(canvas2, staticLayout2, yd2Var.Ua, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, yd2Var.K1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = yd2Var.a2(yd2Var.T5.Q3() ? cyb.Sc : cyb.Rc);
                                    i10 = yd2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    fe2Var = fe2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    hmVar = hmVar2;
                                }
                                int i35 = i11;
                                if (yd2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += bm.M(f14);
                                    }
                                    int M15 = i15 - bm.M(17.0f);
                                    if (yd2Var.x1) {
                                        hmVar.L0 = ((i12 + i15) - hmVar.N0) - bm.M(f13);
                                        hmVar.M0 = i35;
                                    } else {
                                        hmVar.L0 = i12 + (yd2Var.U1 ? -bm.M(6.3f) : bm.M(f10));
                                        hmVar.M0 = i10;
                                    }
                                    if (fe2Var != null && fe2Var.t1) {
                                        if (!yd2Var.x1 && yd2Var.M1 != 1) {
                                            hmVar.l0((int) bm.U1(fe2Var.p1, M15, fe2Var.L1));
                                        }
                                        hmVar.L0 = bm.U1(fe2Var.r1, hmVar.r(), fe2Var.L1) - (hmVar.N0 / f14);
                                        hmVar.M0 = bm.U1(fe2Var.s1, hmVar.s(), fe2Var.L1) - (hmVar.O0 / f14);
                                    } else if (!yd2Var.x1 && (b5 = yd2Var.M1) != 7 && b5 != 1) {
                                        hmVar.l0(M15);
                                    }
                                    if (yd2Var.x1 || !yd2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = bm.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int y5 = (int) ds1.y(hmVar.N0, f46, f16, hmVar.L0);
                                        yd2Var.N3 = y5;
                                        int y6 = (int) ds1.y(hmVar.O0, f46, f16, hmVar.M0);
                                        yd2Var.O3 = y6;
                                        radialProgress2.o(y5, y6, y5 + M16, M16 + y6);
                                    }
                                    if (yd2Var.Qb && MediaController.y().H(yd2Var.T5) && (gyVar = MediaController.y().M0) != null && gyVar.d && canvas2.isHardwareAccelerated()) {
                                        yd2Var.Cb = true;
                                        yd2Var.X9 = true;
                                    } else {
                                        sd2 sd2Var5 = yd2Var.kb;
                                        if (sd2Var5 == null || sd2Var5.Y1() == null || !yd2Var.kb.Y1().g(yd2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                hmVar.setAlpha(f15);
                                                if (yd2Var.w()) {
                                                    yd2Var.Cb = hmVar.g(canvas2);
                                                } else {
                                                    yd2Var.Cb = true;
                                                }
                                                if (yd2Var.T5.u2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    yd2Var.M0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                hmVar.setAlpha(f24);
                                            } else {
                                                if (yd2Var.w()) {
                                                    yd2Var.Cb = hmVar.g(canvas2);
                                                } else {
                                                    yd2Var.Cb = true;
                                                }
                                                if (yd2Var.T5.u2()) {
                                                    yd2Var.M0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = yd2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    yd2Var.P3 = (int) (hmVar.L0 + bm.M(8.0f));
                                    int M17 = (int) (hmVar.M0 + bm.M(8.0f));
                                    yd2Var.Q3 = M17;
                                    RadialProgress2 radialProgress22 = yd2Var.R0;
                                    int i36 = yd2Var.P3;
                                    radialProgress22.o(i36, M17, bm.M(24.0f) + i36, bm.M(24.0f) + yd2Var.Q3);
                                }
                                Paint c2 = yd2Var.c2("paintChatTimeBackground");
                                if (this.h == null && hmVar.R0) {
                                    int M18 = (int) (((hmVar.L0 + hmVar.N0) - bm.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((hmVar.M0 + hmVar.O0) - bm.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - bm.M(f9), M19 - bm.M(1.5f), bm.M(f9) + this.c + M18, bm.M(14.5f) + M19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * yd2Var.o4));
                                    cyb.D2.setAlpha((int) (yd2Var.o4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, bm.M(f9), bm.M(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    cyb.D2.setAlpha(rv7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (yd2Var.q2 != null && ((!(z5 = yd2Var.O1) || hmVar.R0) && yd2Var.A2 == 0)) {
                                    if (yd2Var.T1 && !yd2Var.U1 && yd2Var.M1 != 8) {
                                        i17 = (int) (((hmVar.L0 + hmVar.N0) - bm.M(f17)) - yd2Var.Z1);
                                        i10 = (int) ((hmVar.M0 + hmVar.O0) - bm.M(f19));
                                        rectF3.set(i17 - bm.M(f9), i10 - bm.M(f20), bm.M(f9) + yd2Var.Z1 + i17, bm.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, bm.M(f9), bm.M(f9), yd2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (hmVar.L0 + bm.M(8.5f));
                                        i10 = (int) (hmVar.M0 + bm.M(f13));
                                        rectF3.set(M20 - bm.M(f9), i10 - bm.M(f20), bm.M(f9) + yd2Var.Z1 + M20, bm.M(yd2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, bm.M(f9), bm.M(f9), c2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (yd2Var.U1) {
                                        if (yd2Var.O1) {
                                            cyb.F2.setColor(yd2Var.a2(cyb.ud));
                                        } else if (yd2Var.T5.Q3()) {
                                            cyb.F2.setColor(yd2Var.a2(cyb.Qc));
                                        } else {
                                            cyb.F2.setColor(yd2Var.a2(cyb.Pc));
                                        }
                                    }
                                    yd2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                yd2Var.A1(canvas2, yd2Var.t8.h());
                                int i37 = i12;
                                yd2Var.P.b(canvas2, yd2Var.mb, i37, yd2Var.ic);
                                yd2Var.Q.b(canvas2, yd2Var.mb, i37, yd2Var.ic);
                                if (yd2Var.u2) {
                                    if (yd2Var.T5.Q3()) {
                                        int a22 = yd2Var.a2(cyb.Ib);
                                        if (yd2Var.r8 == null) {
                                            if (yd2Var.y2 == 27) {
                                                b22 = yd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                yd2Var.r8 = b22;
                                            } else {
                                                b22 = yd2Var.b2("drawableMsgOutInstant");
                                                yd2Var.r8 = b22;
                                            }
                                            yd2Var.q8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (yd2Var.q8 != a22) {
                                            Drawable drawable2 = yd2Var.r8;
                                            yd2Var.q8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = yd2Var.r8;
                                        cyb.G2.setColor(a22);
                                        cyb.W1.setColor(cyb.p1(0.1f, a22));
                                        nh6 nh6Var2 = this.s;
                                        if (nh6Var2 != null) {
                                            nh6Var2.h(cyb.p1(0.1f, a22), cyb.p1(0.3f, a22), cyb.p1(0.3f, a22), cyb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = yd2Var.a2(cyb.vd);
                                        if (yd2Var.t8 != null && !yd2Var.T5.I4()) {
                                            a23 = yd2Var.t8.h();
                                        }
                                        if (yd2Var.r8 == null) {
                                            byte b9 = yd2Var.y2;
                                            if (b9 == 16) {
                                                mutate = yd2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                yd2Var.r8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = yd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                yd2Var.r8 = mutate;
                                            } else {
                                                mutate = yd2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                yd2Var.r8 = mutate;
                                            }
                                            yd2Var.q8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (yd2Var.q8 != a23) {
                                            Drawable drawable3 = yd2Var.r8;
                                            yd2Var.q8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = yd2Var.r8;
                                        cyb.G2.setColor(a23);
                                        cyb.W1.setColor(cyb.p1(0.1f, a23));
                                        nh6 nh6Var3 = this.s;
                                        if (nh6Var3 != null) {
                                            nh6Var3.h(cyb.p1(0.1f, a23), cyb.p1(0.3f, a23), cyb.p1(0.3f, a23), cyb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = bm.M(14.0f) + i13 + i25;
                                        int alpha7 = cyb.G2.getAlpha();
                                        cyb.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(bm.M(f10) + i37, bm.M(f18) + r3, (i37 + i15) - bm.M(7.0f), Math.max(1, bm.M(0.66f)) + bm.M(f18) + r3, cyb.G2);
                                        canvas2 = canvas;
                                        cyb.G2.setAlpha(alpha7);
                                        byte b10 = yd2Var.y2;
                                        float M22 = bm.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + yd2Var.s2;
                                        float y7 = ds1.y(i15, M22, f18, f5);
                                        byte b11 = yd2Var.y2;
                                        if (b11 == 0) {
                                            float M23 = bm.M(1.0f) + M21;
                                            int M24 = bm.M(9.0f);
                                            int M25 = bm.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) y7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = bm.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) y7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = bm.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                y7 -= bm.M(11.0f);
                                                float M26 = M22 + y7 + bm.M(f9);
                                                float M27 = M21 - bm.M(2.0f);
                                                int M28 = bm.M(18.0f);
                                                int M29 = bm.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (yd2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(y7 - yd2Var.t2, M21);
                                                yd2Var.r2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        y7 += M4;
                                        if (yd2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (yd2Var.T5.I4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = bm.M(f10) + i44;
                                        nh6 nh6Var4 = this.s;
                                        if (nh6Var4 != null && !z2 && !nh6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        nh6 nh6Var5 = this.s;
                                        if (nh6Var5 == null) {
                                            if (z2) {
                                                nh6 nh6Var6 = new nh6();
                                                this.s = nh6Var6;
                                                nh6Var6.x.setStrokeWidth(bm.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (nh6Var5.c() || this.s.d())) {
                                            nh6 nh6Var7 = this.s;
                                            f22 = 9.0f;
                                            nh6Var7.b = -1L;
                                            nh6Var7.e();
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, yd2Var.D2 + i37, bm.M(36.0f) + M30);
                                            float a3 = yd2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            yd2Var.L2[0] = 0;
                                            yd2Var.A0(0);
                                            yd2Var.J2[0].setBounds(i37, M30, yd2Var.D2 + i37, bm.M(36.0f) + M30);
                                            yd2Var.J2[0].draw(canvas2);
                                            nh6Var = this.s;
                                            if (nh6Var != null || nh6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.f(rectF8);
                                                f23 = f13;
                                                this.s.k(f23);
                                                this.s.draw(canvas2);
                                                yd2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, bm.M(f23), bm.M(f23), cyb.W1);
                                            b4 = yd2Var.y2;
                                            if (b4 != 0) {
                                                int M31 = ((yd2Var.C2 + yd2Var.B2) + i37) - bm.M(15.0f);
                                                int M32 = bm.M(11.5f) + M30;
                                                int M33 = bm.M(f22);
                                                int M34 = bm.M(13.0f);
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
                                                this.u.setColor(cyb.G2.getColor());
                                                this.u.setStrokeWidth(bm.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - bm.M(11.0f), rectF8.top + bm.M(f23));
                                                this.t.lineTo(rectF8.right - bm.M(f23), rectF8.top + bm.M(f23));
                                                this.t.lineTo(rectF8.right - bm.M(f23), rectF8.top + bm.M(11.0f));
                                                this.t.moveTo(rectF8.right - bm.O(11.66f), rectF8.top + bm.M(11.66f));
                                                this.t.lineTo(rectF8.right - bm.M(f23), rectF8.top + bm.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (yd2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(yd2Var.B2 + i37, bm.M(10.5f) + M30);
                                                yd2Var.r2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, yd2Var.D2 + i37, bm.M(36.0f) + M30);
                                        float a32 = yd2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        yd2Var.L2[0] = 0;
                                        yd2Var.A0(0);
                                        yd2Var.J2[0].setBounds(i37, M30, yd2Var.D2 + i37, bm.M(36.0f) + M30);
                                        yd2Var.J2[0].draw(canvas2);
                                        nh6Var = this.s;
                                        if (nh6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, bm.M(f23), bm.M(f23), cyb.W1);
                                        b4 = yd2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (yd2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (fe2Var2 != null && fe2Var2.t1) {
                                i10 = (int) io4.z(f8, fe2Var2.L1, (i10 != i29 ? bm.M(2.0f) : i8) + fe2Var2.q1 + bm.M(6.0f), i10);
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
                        if (yd2Var.T5.Q3()) {
                        }
                        if (yd2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (yd2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (yd2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = yd2Var.M1;
                        if (b3 != 4) {
                        }
                        yd2Var.P3 = (int) (hmVar.L0 + bm.M(8.0f));
                        int M172 = (int) (hmVar.M0 + bm.M(8.0f));
                        yd2Var.Q3 = M172;
                        RadialProgress2 radialProgress222 = yd2Var.R0;
                        int i362 = yd2Var.P3;
                        radialProgress222.o(i362, M172, bm.M(24.0f) + i362, bm.M(24.0f) + yd2Var.Q3);
                        Paint c22 = yd2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (yd2Var.q2 != null) {
                            if (yd2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (yd2Var.U1) {
                            }
                            yd2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        yd2Var.A1(canvas2, yd2Var.t8.h());
                        int i372 = i12;
                        yd2Var.P.b(canvas2, yd2Var.mb, i372, yd2Var.ic);
                        yd2Var.Q.b(canvas2, yd2Var.mb, i372, yd2Var.ic);
                        if (yd2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    X1 = yd2Var.q0 - bm.M(2.0f);
                    i2 = yd2Var.p0;
                    M3 = bm.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = yd2Var.W1;
            if (fe2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            zj9Var = yd2Var.t8;
            if (zj9Var == null) {
            }
            cyb.S2.setColor(zj9Var.a(yd2Var.T5, yd2Var.Ba, yd2Var.Ca, yd2Var.ic, 3));
            zj9 zj9Var32 = yd2Var.t8;
            byte b72 = yd2Var.y2;
            zj9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (yd2Var.T5.s4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            sd2 sd2Var6 = yd2Var.kb;
            if (sd2Var6 == null) {
            }
            if (yd2Var.U1) {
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
            if (yd2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (yd2Var.g2 == null) {
            }
            if (!yd2Var.T1) {
            }
            i9 = ps9.v(4.0f, yd2Var.T5.a6(fe2Var2), i9);
            i10 = ps9.v(4.0f, yd2Var.T5.a6(fe2Var2), i10);
            int i292 = i9;
            if (yd2Var.O1) {
                if (yd2Var.x1) {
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
            if (yd2Var.T5.Q3()) {
            }
            if (yd2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (yd2Var.p2 != null) {
            }
            int i3522 = i11;
            if (yd2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = yd2Var.M1;
            if (b3 != 4) {
            }
            yd2Var.P3 = (int) (hmVar.L0 + bm.M(8.0f));
            int M1722 = (int) (hmVar.M0 + bm.M(8.0f));
            yd2Var.Q3 = M1722;
            RadialProgress2 radialProgress2222 = yd2Var.R0;
            int i3622 = yd2Var.P3;
            radialProgress2222.o(i3622, M1722, bm.M(24.0f) + i3622, bm.M(24.0f) + yd2Var.Q3);
            Paint c222 = yd2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (yd2Var.q2 != null) {
            }
            yd2Var.A1(canvas2, yd2Var.t8.h());
            int i3722 = i12;
            yd2Var.P.b(canvas2, yd2Var.mb, i3722, yd2Var.ic);
            yd2Var.Q.b(canvas2, yd2Var.mb, i3722, yd2Var.ic);
            if (yd2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
