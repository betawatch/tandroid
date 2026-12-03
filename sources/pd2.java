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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pd2 {
    public final md2 a;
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
    public we6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public u51 w;
    public fg0 x;

    public pd2(md2 md2Var) {
        this.a = md2Var;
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
        td2 td2Var;
        int i15;
        RectF rectF2;
        int i16;
        vl vlVar;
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
        we6 we6Var;
        float f23;
        byte b4;
        int M4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        vx vxVar;
        u87 u87Var;
        kg9 kg9Var2;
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
        vx vxVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        md2 md2Var = this.a;
        RadialProgress2 radialProgress2 = md2Var.Q0;
        ImageReceiver imageReceiver4 = md2Var.V0;
        RectF rectF4 = md2Var.M2;
        RectF rectF5 = md2Var.f4;
        td2 td2Var2 = md2Var.yb;
        vl vlVar2 = md2Var.U0;
        if (md2Var.T5.r4() || md2Var.T5.G4() || md2Var.R1 || md2Var.T1 || md2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((md2Var.getBackgroundDrawableRight() + (td2Var2 != null ? td2Var2.i0 : 0.0f)) - pl.M(10 + ((!md2Var.T5.P3() || md2Var.F6 || md2Var.K) ? 0 : 6))) - md2Var.getExtraTextX();
            if (md2Var.T1) {
                W1 = pl.M(14.0f) + md2Var.kb;
                M2 = md2Var.p0 - pl.M(10.0f);
            } else {
                if (md2Var.U1) {
                    W1 = md2Var.kb + pl.M(14.0f);
                    i2 = md2Var.p0;
                    M3 = pl.M(1.0f);
                } else {
                    if (!md2Var.T5.r4()) {
                        if (md2Var.T5.P3()) {
                            i = md2Var.getExtraTextX() + pl.M(12.0f) + md2Var.Q6;
                            f2 = 1.0f;
                            if (md2Var.T5.D == 19) {
                                i -= Math.max(0, (pl.M(14.0f) + (Math.max(md2Var.a8, md2Var.c8) + i)) - pl.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = md2Var.F6;
                            int i22 = md2Var.Q6;
                            if (z6) {
                                M = pl.M(12.0f) + i22;
                                extraTextX = md2Var.getExtraTextX();
                            } else {
                                M = pl.M(md2Var.K ? 12.0f : 18.0f) + i22;
                                extraTextX = md2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + td2Var2.h0)) - pl.M(1.33f);
                        int i23 = md2Var.q0;
                        W1 = td2Var2.s2 ? pl.W1(td2Var2.L1, td2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = md2Var.W1;
                        if (td2Var2 == null && td2Var2.J1) {
                            i4 = M2;
                            i24 = pl.W1(td2Var2.L1, td2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        kg9Var = md2Var.r8;
                        if (kg9Var == null) {
                            kg9Var = new kg9(md2Var);
                            md2Var.r8 = kg9Var;
                        }
                        wtb.Y2.setColor(kg9Var.a(md2Var.T5, md2Var.za, md2Var.Aa, md2Var.gc, 3));
                        kg9 kg9Var3 = md2Var.r8;
                        byte b7 = md2Var.y2;
                        kg9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (md2Var.T5.r4() || md2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !md2Var.u2 || (b = md2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = md2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!md2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || md2Var.x1 || b == 26);
                        gd2 gd2Var = md2Var.ib;
                        z = gd2Var == null && gd2Var.k1(md2Var, 2);
                        if (!md2Var.U1 || md2Var.T5.w3() || md2Var.T5.G4()) {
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
                                this.w = new u51(md2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (md2Var.u2 ? pl.M(42.0f) : 0)) / f36) + W1);
                            RectF rectF6 = pl.P;
                            rectF6.set(f3, W1 - pl.M(6.0f), i4 + i3, W1 + i25 + (md2Var.u2 ? pl.M(42.0f) : 0));
                            md2Var.r8.o(z);
                            float floor = (float) Math.floor(mka.T0 / (md2Var.T5.r4() ? f36 : 3.0f));
                            kg9 kg9Var4 = md2Var.r8;
                            if (z8) {
                                boolean z10 = td2Var2.t1;
                                boolean z11 = md2Var.x1;
                                if (z10) {
                                    f34 = td2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = pl.M(18.0f) + vlVar2.O0;
                                StaticLayout staticLayout = md2Var.g2;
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
                            i6 = W1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            kg9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = md2Var.r8.x;
                            fg0 fg0Var = this.x;
                            if (fg0Var == null) {
                                md2Var.hb = i26;
                                fg0 Y = wtb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(md2Var);
                                wtb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(md2Var);
                            } else if (md2Var.hb != i26) {
                                md2Var.hb = i26;
                                wtb.F1(fg0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            md2Var.r8.f(canvas, rectF6, f);
                            b2 = 1;
                            md2Var.r8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (md2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - pl.M(17.0f);
                            if (md2Var.x1) {
                                vlVar2.L0 = ((i7 + i5) - vlVar2.N0) - pl.M(6.0f);
                                vlVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                vlVar2.L0 = (md2Var.U1 ? -pl.M(6.3f) : pl.M(f6)) + i7;
                                i9 = i6;
                                vlVar2.M0 = i9;
                            }
                            if (td2Var2 == null || !td2Var2.t1) {
                                f30 = 2.0f;
                                if (!md2Var.x1 && (b6 = md2Var.M1) != 7 && b6 != b2) {
                                    vlVar2.l0(M6);
                                }
                            } else {
                                if (!md2Var.x1 && md2Var.M1 != b2) {
                                    vlVar2.l0((int) pl.T1(td2Var2.p1, M6, td2Var2.L1));
                                }
                                vlVar2.L0 = pl.T1(td2Var2.r1, vlVar2.r(), td2Var2.L1) - (vlVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                vlVar2.M0 = pl.T1(td2Var2.s1, vlVar2.s(), td2Var2.L1) - (vlVar2.O0 / 2.0f);
                            }
                            if (!md2Var.x1 && md2Var.y1) {
                                int M7 = pl.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int z12 = (int) dq1.z(vlVar2.N0, f39, f40, vlVar2.L0);
                                md2Var.N3 = z12;
                                int z13 = (int) dq1.z(vlVar2.O0, f39, f40, vlVar2.M0);
                                md2Var.O3 = z13;
                                radialProgress2.p(z12, z13, z12 + M7, z13 + M7);
                            }
                            if (md2Var.Ob && MediaController.z().H(md2Var.T5) && (vxVar2 = MediaController.z().M0) != null && vxVar2.d && canvas2.isHardwareAccelerated()) {
                                md2Var.Ab = true;
                                md2Var.V9 = true;
                            } else {
                                gd2 gd2Var2 = md2Var.ib;
                                if (gd2Var2 == null || gd2Var2.J1() == null || !md2Var.ib.J1().g(md2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        vlVar2.setAlpha(f4);
                                        if (md2Var.v()) {
                                            md2Var.Ab = vlVar2.g(canvas2);
                                        } else {
                                            md2Var.Ab = true;
                                        }
                                        if (md2Var.T5.u2()) {
                                            imageReceiver4.setAlpha(f4);
                                            md2Var.N0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        vlVar2.setAlpha(1.0f);
                                    } else {
                                        if (md2Var.v()) {
                                            md2Var.Ab = vlVar2.g(canvas2);
                                        } else {
                                            md2Var.Ab = true;
                                        }
                                        if (md2Var.T5.u2()) {
                                            md2Var.N0(canvas2);
                                        }
                                    }
                                    i10 = (int) (vlVar2.O0 + pl.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (vlVar2.O0 + pl.M(6.0f) + i9);
                        }
                        if (md2Var.g2 == null) {
                            if (md2Var.h2 != null) {
                                i10 += pl.M(f7);
                            }
                            int M8 = i10 - pl.M(f7);
                            int alpha = wtb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                wtb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(md2Var.d2) > f8) {
                                f29 = ((i5 - pl.M(md2Var.U1 ? 0.0f : 20.0f)) - md2Var.f2) - md2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (md2Var.U1 ? i8 : pl.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - pl.M(f8));
                            fva.g(canvas2, md2Var.g2);
                            canvas2.restore();
                            if (md2Var.h2 != null) {
                                float M10 = M9 + md2Var.e2 + pl.M(12.0f);
                                md2Var.k2 = M10;
                                md2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - pl.M(6.0f), md2Var.l2 - pl.M(2.0f), md2Var.k2 + md2Var.i2 + pl.M(6.0f), md2Var.l2 + md2Var.j2 + pl.M(2.0f));
                                u51 u51Var = md2Var.n2;
                                if (u51Var == null) {
                                    u51Var = new u51(md2Var);
                                    md2Var.n2 = u51Var;
                                }
                                float a2 = u51Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                wtb.M2.setColor(wtb.Y2.getColor());
                                int alpha2 = wtb.M2.getAlpha();
                                wtb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), wtb.M2);
                                wtb.M2.setAlpha(alpha2);
                                wtb.c3.setColor(wtb.Y2.getColor());
                                wtb.c3.setAlpha(wtb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(md2Var.k2, md2Var.l2);
                                md2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = md2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            wtb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!md2Var.T1 || md2Var.U1) && md2Var.T5.X5(td2Var2) != 0) {
                            i9 = ep9.v(4.0f, md2Var.T5.X5(td2Var2), i9);
                            i10 = ep9.v(4.0f, md2Var.T5.X5(td2Var2), i10);
                        }
                        int i29 = i9;
                        if (md2Var.O1 && z8) {
                            if (md2Var.x1) {
                                float f42 = (td2Var2 == null || !td2Var2.t1) ? 1.0f : td2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((pl.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - pl.M(17.0f);
                                f9 = 4.0f;
                                if (md2Var.x1 || md2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = pl.Q;
                                    int M12 = pl.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, ep9.v(f43, i7, M11), ((int) vlVar2.O0) + i10);
                                    RectF rectF7 = pl.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = md2Var.h4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (vlVar2.n() != null) {
                                                int[] b8 = ype.b(vlVar2.n(), wtb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = md2Var.h4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = md2Var.h4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = md2Var.Y9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            md2Var.Y9 = new Path();
                                        }
                                        md2Var.Y9.addRoundRect(rectF7, pl.M(4.0f), pl.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(md2Var.Y9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((md2Var.D2 - vlVar2.N0) - pl.M(f10)) - (td2Var2 == null ? 0.0f : md2Var.T5.P3() ? td2Var2.h0 : -td2Var2.i0)) / 2.0f;
                                }
                                if (md2Var.A2 != 0) {
                                    float M13 = pl.M(f10) + i12;
                                    vlVar2.L0 = dq1.z(this.r, vlVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    vlVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, vlVar2.x());
                                    wtb.M2.setColor(mo2.o(md2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, pl.M(4.0f), pl.M(4.0f), wtb.M2);
                                } else {
                                    vlVar2.L0 = f26 + f5 + pl.M(f10);
                                    vlVar2.M0 = i10;
                                }
                                if (md2Var.y2 != 17) {
                                    if (td2Var2 != null && td2Var2.t1) {
                                        if (!md2Var.x1 && md2Var.M1 != 1) {
                                            vlVar2.l0((int) pl.T1(td2Var2.p1, M11, td2Var2.L1));
                                        }
                                        vlVar2.L0 = pl.T1(td2Var2.r1, vlVar2.r(), td2Var2.L1) - (vlVar2.N0 / 2.0f);
                                        vlVar2.M0 = pl.T1(td2Var2.s1, vlVar2.s(), td2Var2.L1) - (vlVar2.O0 / 2.0f);
                                    } else if (!md2Var.x1 && md2Var.M1 != 1) {
                                        vlVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(vlVar2.L0, vlVar2.M0, vlVar2.w(), vlVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        wtb.M2.setShader(null);
                                        wtb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            wtb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = we0.d(we0.c(pl.s1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        wtb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            wtb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        nl7 nl7Var = new nl7(this.j, this.l, this.m, this.n);
                                        this.q = nl7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            vlVar2.W(nl7Var.h);
                                        }
                                        if (!vlVar2.D()) {
                                            nl7 nl7Var2 = this.q;
                                            nl7Var2.U = pl.M(4.0f);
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
                                    } else if (md2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(vlVar2.L0, vlVar2.M0, vlVar2.w(), vlVar2.x(), wtb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, pl.M(4.0f), pl.M(4.0f), wtb.M2);
                                    }
                                    wtb.M2.setShader(null);
                                    wtb.M2.setAlpha(es7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (md2Var.O1 && md2Var.u2 && md2Var.y2 != 9) {
                                    if (md2Var.y1) {
                                        int M14 = pl.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int z14 = (int) dq1.z(vlVar2.N0, f45, 2.0f, vlVar2.L0);
                                        md2Var.N3 = z14;
                                        int z15 = (int) dq1.z(vlVar2.O0, f45, 2.0f, vlVar2.M0);
                                        md2Var.O3 = z15;
                                        radialProgress2.p(z14, z15, z14 + M14, M14 + z15);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    gd2 gd2Var3 = md2Var.ib;
                                    if (gd2Var3 != null && gd2Var3.J1() != null && md2Var.ib.J1().g(md2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        vlVar2.setAlpha(f4);
                                        if (md2Var.v()) {
                                            md2Var.Ab = vlVar2.g(canvas2);
                                        } else {
                                            md2Var.Ab = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (md2Var.T5.u2()) {
                                            imageReceiver.setAlpha(f4);
                                            md2Var.N0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        vlVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (md2Var.v()) {
                                            md2Var.Ab = vlVar2.g(canvas2);
                                        } else {
                                            md2Var.Ab = true;
                                        }
                                        if (md2Var.T5.u2()) {
                                            md2Var.N0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (td2Var2 == null || !td2Var2.h) {
                                    f13 = 6.0f;
                                    u = ep9.u(vlVar2.O0, pl.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    u = ep9.u(td2Var2.q0, pl.M(6.0f), f27, i19);
                                }
                                i10 = (int) u;
                                if (md2Var.T5.P3()) {
                                    TextPaint textPaint = wtb.Y2;
                                    int i30 = wtb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(mo2.o(md2Var.a2(i30), i31));
                                    wtb.Z2.setColor(mo2.o(md2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = wtb.Y2;
                                    int i32 = wtb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(mo2.o(md2Var.a2(i32), i33));
                                    wtb.Z2.setColor(mo2.o(md2Var.a2(i32), i33));
                                }
                                if (md2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += pl.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - pl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(pl.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - pl.M(20.0f)) - this.f) - this.g : 0), (i10 - pl.M(3.0f)) + (!td2Var2.s2 ? (-td2Var2.k0) + td2Var2.j0 : f12));
                                    TextPaint paint = md2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    fva.g(canvas2, md2Var.o2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += md2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += pl.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - pl.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(pl.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - pl.M(20.0f)) - this.d) - this.e : 0), (i10 - pl.M(3.0f)) + (!td2Var2.s2 ? (-td2Var2.k0) + td2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    fva.g(canvas2, this.i);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (md2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += pl.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - pl.M(1.0f);
                                    }
                                    md2Var.Y1 = i34 - pl.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(pl.M(f10) + i12 + (Math.abs(md2Var.c2) > 1 ? ((i14 - pl.M(20.0f)) - md2Var.b2) - md2Var.c2 : 0), md2Var.Y1 + (!td2Var2.s2 ? (-td2Var2.k0) + td2Var2.j0 : f12));
                                    if (md2Var.y0 == -10 && md2Var.x4.g(canvas2)) {
                                        md2Var.invalidate();
                                    }
                                    md2Var.o1(canvas2, -2);
                                    gd2 gd2Var4 = md2Var.ib;
                                    if (gd2Var4 != null && gd2Var4.l2() != null && md2Var.getDelegate().l2().y(md2Var.T5)) {
                                        md2Var.ib.l2().X(md2Var.T5.P3(), md2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = md2Var.p2.getPaint();
                                    if (z3 && (u87Var = md2Var.T5) != null && !u87Var.P3() && (kg9Var2 = md2Var.r8) != null) {
                                        paint3.linkColor = kg9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    fva.g(canvas2, md2Var.p2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = md2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    td2Var = td2Var2;
                                    vlVar = vlVar2;
                                    pm.drawAnimatedEmojis(canvas2, staticLayout2, md2Var.Sa, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, md2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = md2Var.a2(md2Var.T5.P3() ? wtb.Yc : wtb.Xc);
                                    i10 = md2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    td2Var = td2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    vlVar = vlVar2;
                                }
                                int i35 = i11;
                                if (md2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += pl.M(f14);
                                    }
                                    int M15 = i15 - pl.M(17.0f);
                                    if (md2Var.x1) {
                                        vlVar.L0 = ((i12 + i15) - vlVar.N0) - pl.M(f13);
                                        vlVar.M0 = i35;
                                    } else {
                                        vlVar.L0 = i12 + (md2Var.U1 ? -pl.M(6.3f) : pl.M(f10));
                                        vlVar.M0 = i10;
                                    }
                                    if (td2Var != null && td2Var.t1) {
                                        if (!md2Var.x1 && md2Var.M1 != 1) {
                                            vlVar.l0((int) pl.T1(td2Var.p1, M15, td2Var.L1));
                                        }
                                        vlVar.L0 = pl.T1(td2Var.r1, vlVar.r(), td2Var.L1) - (vlVar.N0 / f14);
                                        vlVar.M0 = pl.T1(td2Var.s1, vlVar.s(), td2Var.L1) - (vlVar.O0 / f14);
                                    } else if (!md2Var.x1 && (b5 = md2Var.M1) != 7 && b5 != 1) {
                                        vlVar.l0(M15);
                                    }
                                    if (md2Var.x1 || !md2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = pl.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int z16 = (int) dq1.z(vlVar.N0, f46, f16, vlVar.L0);
                                        md2Var.N3 = z16;
                                        int z17 = (int) dq1.z(vlVar.O0, f46, f16, vlVar.M0);
                                        md2Var.O3 = z17;
                                        radialProgress2.p(z16, z17, z16 + M16, M16 + z17);
                                    }
                                    if (md2Var.Ob && MediaController.z().H(md2Var.T5) && (vxVar = MediaController.z().M0) != null && vxVar.d && canvas2.isHardwareAccelerated()) {
                                        md2Var.Ab = true;
                                        md2Var.V9 = true;
                                    } else {
                                        gd2 gd2Var5 = md2Var.ib;
                                        if (gd2Var5 == null || gd2Var5.J1() == null || !md2Var.ib.J1().g(md2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                vlVar.setAlpha(f15);
                                                if (md2Var.v()) {
                                                    md2Var.Ab = vlVar.g(canvas2);
                                                } else {
                                                    md2Var.Ab = true;
                                                }
                                                if (md2Var.T5.u2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    md2Var.N0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                vlVar.setAlpha(f24);
                                            } else {
                                                if (md2Var.v()) {
                                                    md2Var.Ab = vlVar.g(canvas2);
                                                } else {
                                                    md2Var.Ab = true;
                                                }
                                                if (md2Var.T5.u2()) {
                                                    md2Var.N0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = md2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    md2Var.P3 = (int) (vlVar.L0 + pl.M(8.0f));
                                    int M17 = (int) (vlVar.M0 + pl.M(8.0f));
                                    md2Var.Q3 = M17;
                                    RadialProgress2 radialProgress22 = md2Var.R0;
                                    int i36 = md2Var.P3;
                                    radialProgress22.p(i36, M17, pl.M(24.0f) + i36, pl.M(24.0f) + md2Var.Q3);
                                }
                                Paint c2 = md2Var.c2("paintChatTimeBackground");
                                if (this.h == null && vlVar.R0) {
                                    int M18 = (int) (((vlVar.L0 + vlVar.N0) - pl.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((vlVar.M0 + vlVar.O0) - pl.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - pl.M(f9), M19 - pl.M(1.5f), pl.M(f9) + this.c + M18, pl.M(14.5f) + M19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * md2Var.o4));
                                    wtb.J2.setAlpha((int) (md2Var.o4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, pl.M(f9), pl.M(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    wtb.J2.setAlpha(es7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (md2Var.q2 != null && ((!(z5 = md2Var.O1) || vlVar.R0) && md2Var.A2 == 0)) {
                                    if (md2Var.T1 && !md2Var.U1 && md2Var.M1 != 8) {
                                        i17 = (int) (((vlVar.L0 + vlVar.N0) - pl.M(f17)) - md2Var.Z1);
                                        i10 = (int) ((vlVar.M0 + vlVar.O0) - pl.M(f19));
                                        rectF3.set(i17 - pl.M(f9), i10 - pl.M(f20), pl.M(f9) + md2Var.Z1 + i17, pl.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, pl.M(f9), pl.M(f9), md2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (vlVar.L0 + pl.M(8.5f));
                                        i10 = (int) (vlVar.M0 + pl.M(f13));
                                        rectF3.set(M20 - pl.M(f9), i10 - pl.M(f20), pl.M(f9) + md2Var.Z1 + M20, pl.M(md2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, pl.M(f9), pl.M(f9), c2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (md2Var.U1) {
                                        if (md2Var.O1) {
                                            wtb.L2.setColor(md2Var.a2(wtb.Ad));
                                        } else if (md2Var.T5.P3()) {
                                            wtb.L2.setColor(md2Var.a2(wtb.Wc));
                                        } else {
                                            wtb.L2.setColor(md2Var.a2(wtb.Vc));
                                        }
                                    }
                                    md2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                md2Var.C1(canvas2, md2Var.r8.h());
                                int i37 = i12;
                                md2Var.P.b(canvas2, md2Var.kb, i37, md2Var.gc);
                                md2Var.Q.b(canvas2, md2Var.kb, i37, md2Var.gc);
                                if (md2Var.u2) {
                                    if (md2Var.T5.P3()) {
                                        int a22 = md2Var.a2(wtb.Ob);
                                        if (md2Var.p8 == null) {
                                            if (md2Var.y2 == 27) {
                                                b22 = md2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                md2Var.p8 = b22;
                                            } else {
                                                b22 = md2Var.b2("drawableMsgOutInstant");
                                                md2Var.p8 = b22;
                                            }
                                            md2Var.o8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (md2Var.o8 != a22) {
                                            Drawable drawable2 = md2Var.p8;
                                            md2Var.o8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = md2Var.p8;
                                        wtb.M2.setColor(a22);
                                        wtb.Y1.setColor(wtb.p1(0.1f, a22));
                                        we6 we6Var2 = this.s;
                                        if (we6Var2 != null) {
                                            we6Var2.g(wtb.p1(0.1f, a22), wtb.p1(0.3f, a22), wtb.p1(0.3f, a22), wtb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = md2Var.a2(wtb.Bd);
                                        if (md2Var.r8 != null && !md2Var.T5.G4()) {
                                            a23 = md2Var.r8.h();
                                        }
                                        if (md2Var.p8 == null) {
                                            byte b9 = md2Var.y2;
                                            if (b9 == 16) {
                                                mutate = md2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                md2Var.p8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = md2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                md2Var.p8 = mutate;
                                            } else {
                                                mutate = md2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                md2Var.p8 = mutate;
                                            }
                                            md2Var.o8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (md2Var.o8 != a23) {
                                            Drawable drawable3 = md2Var.p8;
                                            md2Var.o8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = md2Var.p8;
                                        wtb.M2.setColor(a23);
                                        wtb.Y1.setColor(wtb.p1(0.1f, a23));
                                        we6 we6Var3 = this.s;
                                        if (we6Var3 != null) {
                                            we6Var3.g(wtb.p1(0.1f, a23), wtb.p1(0.3f, a23), wtb.p1(0.3f, a23), wtb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = pl.M(14.0f) + i13 + i25;
                                        int alpha7 = wtb.M2.getAlpha();
                                        wtb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(pl.M(f10) + i37, pl.M(f18) + r3, (i37 + i15) - pl.M(7.0f), Math.max(1, pl.M(0.66f)) + pl.M(f18) + r3, wtb.M2);
                                        canvas2 = canvas;
                                        wtb.M2.setAlpha(alpha7);
                                        byte b10 = md2Var.y2;
                                        float M22 = pl.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + md2Var.s2;
                                        float z18 = dq1.z(i15, M22, f18, f5);
                                        byte b11 = md2Var.y2;
                                        if (b11 == 0) {
                                            float M23 = pl.M(1.0f) + M21;
                                            int M24 = pl.M(9.0f);
                                            int M25 = pl.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) z18;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = pl.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) z18;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = pl.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                z18 -= pl.M(11.0f);
                                                float M26 = M22 + z18 + pl.M(f9);
                                                float M27 = M21 - pl.M(2.0f);
                                                int M28 = pl.M(18.0f);
                                                int M29 = pl.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (md2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(z18 - md2Var.t2, M21);
                                                fva.g(canvas2, md2Var.r2);
                                                canvas2.restore();
                                            }
                                        }
                                        z18 += M4;
                                        if (md2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (md2Var.T5.G4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = pl.M(f10) + i44;
                                        we6 we6Var4 = this.s;
                                        if (we6Var4 != null && !z2 && !we6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        we6 we6Var5 = this.s;
                                        if (we6Var5 == null) {
                                            if (z2) {
                                                we6 we6Var6 = new we6();
                                                this.s = we6Var6;
                                                we6Var6.x.setStrokeWidth(pl.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (we6Var5.c() || this.s.d())) {
                                            we6 we6Var7 = this.s;
                                            f22 = 9.0f;
                                            we6Var7.b = -1L;
                                            we6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, md2Var.D2 + i37, pl.M(36.0f) + M30);
                                            float a3 = md2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            md2Var.L2[0] = 0;
                                            md2Var.B0(0);
                                            md2Var.J2[0].setBounds(i37, M30, md2Var.D2 + i37, pl.M(36.0f) + M30);
                                            md2Var.J2[0].draw(canvas2);
                                            we6Var = this.s;
                                            if (we6Var != null || we6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                md2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, pl.M(f23), pl.M(f23), wtb.Y1);
                                            b4 = md2Var.y2;
                                            if (b4 != 0) {
                                                int M31 = ((md2Var.C2 + md2Var.B2) + i37) - pl.M(15.0f);
                                                int M32 = pl.M(11.5f) + M30;
                                                int M33 = pl.M(f22);
                                                int M34 = pl.M(13.0f);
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
                                                this.u.setColor(wtb.M2.getColor());
                                                this.u.setStrokeWidth(pl.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - pl.M(11.0f), rectF8.top + pl.M(f23));
                                                this.t.lineTo(rectF8.right - pl.M(f23), rectF8.top + pl.M(f23));
                                                this.t.lineTo(rectF8.right - pl.M(f23), rectF8.top + pl.M(11.0f));
                                                this.t.moveTo(rectF8.right - pl.O(11.66f), rectF8.top + pl.M(11.66f));
                                                this.t.lineTo(rectF8.right - pl.M(f23), rectF8.top + pl.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (md2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(md2Var.B2 + i37, pl.M(10.5f) + M30);
                                                fva.g(canvas2, md2Var.r2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, md2Var.D2 + i37, pl.M(36.0f) + M30);
                                        float a32 = md2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        md2Var.L2[0] = 0;
                                        md2Var.B0(0);
                                        md2Var.J2[0].setBounds(i37, M30, md2Var.D2 + i37, pl.M(36.0f) + M30);
                                        md2Var.J2[0].draw(canvas2);
                                        we6Var = this.s;
                                        if (we6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, pl.M(f23), pl.M(f23), wtb.Y1);
                                        b4 = md2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (md2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (td2Var2 != null && td2Var2.t1) {
                                i10 = (int) en4.z(f8, td2Var2.L1, (i10 != i29 ? pl.M(2.0f) : i8) + td2Var2.q1 + pl.M(6.0f), i10);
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
                        if (md2Var.T5.P3()) {
                        }
                        if (md2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (md2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (md2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = md2Var.M1;
                        if (b3 != 4) {
                        }
                        md2Var.P3 = (int) (vlVar.L0 + pl.M(8.0f));
                        int M172 = (int) (vlVar.M0 + pl.M(8.0f));
                        md2Var.Q3 = M172;
                        RadialProgress2 radialProgress222 = md2Var.R0;
                        int i362 = md2Var.P3;
                        radialProgress222.p(i362, M172, pl.M(24.0f) + i362, pl.M(24.0f) + md2Var.Q3);
                        Paint c22 = md2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (md2Var.q2 != null) {
                            if (md2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (md2Var.U1) {
                            }
                            md2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        md2Var.C1(canvas2, md2Var.r8.h());
                        int i372 = i12;
                        md2Var.P.b(canvas2, md2Var.kb, i372, md2Var.gc);
                        md2Var.Q.b(canvas2, md2Var.kb, i372, md2Var.gc);
                        if (md2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    W1 = md2Var.q0 - pl.M(2.0f);
                    i2 = md2Var.p0;
                    M3 = pl.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = md2Var.W1;
            if (td2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            kg9Var = md2Var.r8;
            if (kg9Var == null) {
            }
            wtb.Y2.setColor(kg9Var.a(md2Var.T5, md2Var.za, md2Var.Aa, md2Var.gc, 3));
            kg9 kg9Var32 = md2Var.r8;
            byte b72 = md2Var.y2;
            kg9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (md2Var.T5.r4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            gd2 gd2Var6 = md2Var.ib;
            if (gd2Var6 == null) {
            }
            if (md2Var.U1) {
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
            if (md2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (md2Var.g2 == null) {
            }
            if (!md2Var.T1) {
            }
            i9 = ep9.v(4.0f, md2Var.T5.X5(td2Var2), i9);
            i10 = ep9.v(4.0f, md2Var.T5.X5(td2Var2), i10);
            int i292 = i9;
            if (md2Var.O1) {
                if (md2Var.x1) {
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
            if (md2Var.T5.P3()) {
            }
            if (md2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (md2Var.p2 != null) {
            }
            int i3522 = i11;
            if (md2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = md2Var.M1;
            if (b3 != 4) {
            }
            md2Var.P3 = (int) (vlVar.L0 + pl.M(8.0f));
            int M1722 = (int) (vlVar.M0 + pl.M(8.0f));
            md2Var.Q3 = M1722;
            RadialProgress2 radialProgress2222 = md2Var.R0;
            int i3622 = md2Var.P3;
            radialProgress2222.p(i3622, M1722, pl.M(24.0f) + i3622, pl.M(24.0f) + md2Var.Q3);
            Paint c222 = md2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (md2Var.q2 != null) {
            }
            md2Var.C1(canvas2, md2Var.r8.h());
            int i3722 = i12;
            md2Var.P.b(canvas2, md2Var.kb, i3722, md2Var.gc);
            md2Var.Q.b(canvas2, md2Var.kb, i3722, md2Var.gc);
            if (md2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
