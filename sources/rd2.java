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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rd2 {
    public final od2 a;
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
    public wn7 q;
    public int r;
    public qh6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public l61 w;
    public wu9 x;

    public rd2(od2 od2Var) {
        this.a = od2Var;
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
        ij9 ij9Var;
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
        vd2 vd2Var;
        int i15;
        RectF rectF2;
        int i16;
        cd2 cd2Var;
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
        qh6 qh6Var;
        float f23;
        byte b4;
        int M4;
        Drawable g2;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        ry ryVar;
        xa7 xa7Var;
        ij9 ij9Var2;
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
        od2 od2Var = this.a;
        RadialProgress2 radialProgress2 = od2Var.T0;
        ImageReceiver imageReceiver4 = od2Var.Y0;
        RectF rectF4 = od2Var.P2;
        RectF rectF5 = od2Var.i4;
        vd2 vd2Var2 = od2Var.Hb;
        cd2 cd2Var2 = od2Var.X0;
        if (od2Var.W5.D4() || od2Var.W5.T4() || od2Var.U1 || od2Var.W1 || od2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((od2Var.getBackgroundDrawableRight() + (vd2Var2 != null ? vd2Var2.i0 : 0.0f)) - nm.M(10 + ((!od2Var.W5.b4() || od2Var.I6 || od2Var.M) ? 0 : 6))) - od2Var.getExtraTextX();
            if (od2Var.W1) {
                Y1 = nm.M(14.0f) + od2Var.tb;
                M2 = od2Var.s0 - nm.M(10.0f);
            } else {
                if (od2Var.X1) {
                    Y1 = od2Var.tb + nm.M(14.0f);
                    i2 = od2Var.s0;
                    M3 = nm.M(1.0f);
                } else {
                    if (!od2Var.W5.D4()) {
                        if (od2Var.W5.b4()) {
                            i = od2Var.getExtraTextX() + nm.M(12.0f) + od2Var.V6;
                            f2 = 1.0f;
                            if (od2Var.W5.D == 19) {
                                i -= Math.max(0, (nm.M(14.0f) + (Math.max(od2Var.f8, od2Var.h8) + i)) - nm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = od2Var.I6;
                            int i22 = od2Var.V6;
                            if (z6) {
                                M = nm.M(12.0f) + i22;
                                extraTextX = od2Var.getExtraTextX();
                            } else {
                                M = nm.M(od2Var.M ? 12.0f : 18.0f) + i22;
                                extraTextX = od2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + vd2Var2.h0)) - nm.M(1.33f);
                        int i23 = od2Var.t0;
                        Y1 = vd2Var2.u2 ? nm.Y1(vd2Var2.N1, vd2Var2.t2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = od2Var.Z1;
                        if (vd2Var2 == null && vd2Var2.L1) {
                            i4 = M2;
                            i24 = nm.Y1(vd2Var2.N1, vd2Var2.K1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        ij9Var = od2Var.w8;
                        if (ij9Var == null) {
                            ij9Var = new ij9(od2Var);
                            od2Var.w8 = ij9Var;
                        }
                        aje.S2.setColor(ij9Var.a(od2Var.W5, od2Var.Ia, od2Var.Ja, od2Var.pc, 3));
                        ij9 ij9Var3 = od2Var.w8;
                        byte b7 = od2Var.B2;
                        ij9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (od2Var.W5.D4() || od2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !od2Var.x2 || (b = od2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = od2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!od2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || od2Var.A1 || b == 26);
                        hd2 hd2Var = od2Var.rb;
                        z = hd2Var == null && hd2Var.p1(od2Var, 2);
                        if (!od2Var.X1 || od2Var.W5.I3() || od2Var.W5.T4()) {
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
                                this.w = new l61(od2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (od2Var.x2 ? nm.M(42.0f) : 0)) / f36) + Y1);
                            RectF rectF6 = nm.P;
                            rectF6.set(f3, Y1 - nm.M(6.0f), i4 + i3, Y1 + i25 + (od2Var.x2 ? nm.M(42.0f) : 0));
                            od2Var.w8.o(z);
                            float floor = (float) Math.floor(fna.U0 / (od2Var.W5.D4() ? f36 : 3.0f));
                            ij9 ij9Var4 = od2Var.w8;
                            if (z8) {
                                boolean z10 = vd2Var2.v1;
                                boolean z11 = od2Var.A1;
                                if (z10) {
                                    f34 = vd2Var2.N1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = nm.M(18.0f) + cd2Var2.R0;
                                StaticLayout staticLayout = od2Var.j2;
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
                            ij9Var4.j(f33);
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            ij9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = od2Var.w8.x;
                            wu9 wu9Var = this.x;
                            if (wu9Var == null) {
                                od2Var.qb = i26;
                                wu9 W = aje.W(i26, 0, 0);
                                this.x = W;
                                W.setCallback(od2Var);
                                aje.E1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(od2Var);
                            } else if (od2Var.qb != i26) {
                                od2Var.qb = i26;
                                aje.G1(wu9Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            od2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            od2Var.w8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (od2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - nm.M(17.0f);
                            if (od2Var.A1) {
                                cd2Var2.O0 = ((i7 + i5) - cd2Var2.Q0) - nm.M(6.0f);
                                cd2Var2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                cd2Var2.O0 = (od2Var.X1 ? -nm.M(6.3f) : nm.M(f6)) + i7;
                                i9 = i6;
                                cd2Var2.P0 = i9;
                            }
                            if (vd2Var2 == null || !vd2Var2.v1) {
                                f30 = 2.0f;
                                if (!od2Var.A1 && (b6 = od2Var.P1) != 7 && b6 != b2) {
                                    cd2Var2.j0(M6);
                                }
                            } else {
                                if (!od2Var.A1 && od2Var.P1 != b2) {
                                    cd2Var2.j0((int) nm.V1(vd2Var2.r1, M6, vd2Var2.N1));
                                }
                                cd2Var2.O0 = nm.V1(vd2Var2.t1, cd2Var2.q(), vd2Var2.N1) - (cd2Var2.Q0 / 2.0f);
                                f30 = 2.0f;
                                cd2Var2.P0 = nm.V1(vd2Var2.u1, cd2Var2.r(), vd2Var2.N1) - (cd2Var2.R0 / 2.0f);
                            }
                            if (!od2Var.A1 && od2Var.B1) {
                                int M7 = nm.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int x = (int) mq1.x(cd2Var2.Q0, f39, f40, cd2Var2.O0);
                                od2Var.Q3 = x;
                                int x2 = (int) mq1.x(cd2Var2.R0, f39, f40, cd2Var2.P0);
                                od2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (od2Var.Xb && MediaController.x().H(od2Var.W5) && (ryVar2 = MediaController.x().P0) != null && ryVar2.d && canvas2.isHardwareAccelerated()) {
                                od2Var.Jb = true;
                                od2Var.aa = true;
                            } else {
                                hd2 hd2Var2 = od2Var.rb;
                                if (hd2Var2 == null || hd2Var2.Q1() == null || !od2Var.rb.Q1().g(od2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        cd2Var2.setAlpha(f4);
                                        if (od2Var.u()) {
                                            od2Var.Jb = cd2Var2.g(canvas2);
                                        } else {
                                            od2Var.Jb = true;
                                        }
                                        if (od2Var.W5.D2()) {
                                            imageReceiver4.setAlpha(f4);
                                            od2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        cd2Var2.setAlpha(1.0f);
                                    } else {
                                        if (od2Var.u()) {
                                            od2Var.Jb = cd2Var2.g(canvas2);
                                        } else {
                                            od2Var.Jb = true;
                                        }
                                        if (od2Var.W5.D2()) {
                                            od2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (cd2Var2.R0 + nm.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (cd2Var2.R0 + nm.M(6.0f) + i9);
                        }
                        if (od2Var.j2 == null) {
                            if (od2Var.k2 != null) {
                                i10 += nm.M(f7);
                            }
                            int M8 = i10 - nm.M(f7);
                            int alpha = aje.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                aje.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(od2Var.g2) > f8) {
                                f29 = ((i5 - nm.M(od2Var.X1 ? 0.0f : 20.0f)) - od2Var.i2) - od2Var.g2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (od2Var.X1 ? i8 : nm.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - nm.M(f8));
                            od2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (od2Var.k2 != null) {
                                float M10 = M9 + od2Var.h2 + nm.M(12.0f);
                                od2Var.n2 = M10;
                                od2Var.o2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - nm.M(6.0f), od2Var.o2 - nm.M(2.0f), od2Var.n2 + od2Var.l2 + nm.M(6.0f), od2Var.o2 + od2Var.m2 + nm.M(2.0f));
                                l61 l61Var = od2Var.q2;
                                if (l61Var == null) {
                                    l61Var = new l61(od2Var);
                                    od2Var.q2 = l61Var;
                                }
                                float a2 = l61Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                aje.G2.setColor(aje.S2.getColor());
                                int alpha2 = aje.G2.getAlpha();
                                aje.G2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), aje.G2);
                                aje.G2.setAlpha(alpha2);
                                aje.W2.setColor(aje.S2.getColor());
                                aje.W2.setAlpha(aje.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(od2Var.n2, od2Var.o2);
                                od2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = od2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            aje.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!od2Var.W1 || od2Var.X1) && od2Var.W5.l6(vd2Var2) != 0) {
                            i9 = g59.v(4.0f, od2Var.W5.l6(vd2Var2), i9);
                            i10 = g59.v(4.0f, od2Var.W5.l6(vd2Var2), i10);
                        }
                        int i29 = i9;
                        if (od2Var.R1 && z8) {
                            if (od2Var.A1) {
                                float f42 = (vd2Var2 == null || !vd2Var2.v1) ? 1.0f : vd2Var2.N1;
                                if (i10 != i29) {
                                    i10 = (int) ((nm.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - nm.M(17.0f);
                                f9 = 4.0f;
                                if (od2Var.A1 || od2Var.B2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = nm.Q;
                                    int M12 = nm.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, g59.v(f43, i7, M11), ((int) cd2Var2.R0) + i10);
                                    RectF rectF7 = nm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = od2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (cd2Var2.m() != null) {
                                                int[] b8 = aih.b(cd2Var2.m(), aje.i1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = od2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = od2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = od2Var.da;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            od2Var.da = new Path();
                                        }
                                        od2Var.da.addRoundRect(rectF7, nm.M(4.0f), nm.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(od2Var.da);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((od2Var.G2 - cd2Var2.Q0) - nm.M(f10)) - (vd2Var2 == null ? 0.0f : od2Var.W5.b4() ? vd2Var2.h0 : -vd2Var2.i0)) / 2.0f;
                                }
                                if (od2Var.D2 != 0) {
                                    float M13 = nm.M(f10) + i12;
                                    cd2Var2.O0 = mq1.x(this.r, cd2Var2.Q0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    cd2Var2.P0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, cd2Var2.w());
                                    aje.G2.setColor(ro2.p(od2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, nm.M(4.0f), nm.M(4.0f), aje.G2);
                                } else {
                                    cd2Var2.O0 = f26 + f5 + nm.M(f10);
                                    cd2Var2.P0 = i10;
                                }
                                if (od2Var.B2 != 17) {
                                    if (vd2Var2 != null && vd2Var2.v1) {
                                        if (!od2Var.A1 && od2Var.P1 != 1) {
                                            cd2Var2.j0((int) nm.V1(vd2Var2.r1, M11, vd2Var2.N1));
                                        }
                                        cd2Var2.O0 = nm.V1(vd2Var2.t1, cd2Var2.q(), vd2Var2.N1) - (cd2Var2.Q0 / 2.0f);
                                        cd2Var2.P0 = nm.V1(vd2Var2.u1, cd2Var2.r(), vd2Var2.N1) - (cd2Var2.R0 / 2.0f);
                                    } else if (!od2Var.A1 && od2Var.P1 != 1) {
                                        cd2Var2.j0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(cd2Var2.O0, cd2Var2.P0, cd2Var2.v(), cd2Var2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        aje.G2.setShader(null);
                                        aje.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            aje.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = wf0.d(wf0.c(nm.u1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        aje.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            aje.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        wn7 wn7Var = new wn7(this.j, this.l, this.m, this.n);
                                        this.q = wn7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            cd2Var2.U(wn7Var.h);
                                        }
                                        if (!cd2Var2.C()) {
                                            wn7 wn7Var2 = this.q;
                                            wn7Var2.U = nm.M(4.0f);
                                            wn7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    wn7 wn7Var3 = this.q;
                                    if (wn7Var3 != null) {
                                        wn7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (od2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(cd2Var2.O0, cd2Var2.P0, cd2Var2.v(), cd2Var2.w(), aje.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, nm.M(4.0f), nm.M(4.0f), aje.G2);
                                    }
                                    aje.G2.setShader(null);
                                    aje.G2.setAlpha(yv7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (od2Var.R1 && od2Var.x2 && od2Var.B2 != 9) {
                                    if (od2Var.B1) {
                                        int M14 = nm.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) mq1.x(cd2Var2.Q0, f45, 2.0f, cd2Var2.O0);
                                        od2Var.Q3 = x3;
                                        int x4 = (int) mq1.x(cd2Var2.R0, f45, 2.0f, cd2Var2.P0);
                                        od2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    hd2 hd2Var3 = od2Var.rb;
                                    if (hd2Var3 != null && hd2Var3.Q1() != null && od2Var.rb.Q1().g(od2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        cd2Var2.setAlpha(f4);
                                        if (od2Var.u()) {
                                            od2Var.Jb = cd2Var2.g(canvas2);
                                        } else {
                                            od2Var.Jb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (od2Var.W5.D2()) {
                                            imageReceiver.setAlpha(f4);
                                            od2Var.O0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        cd2Var2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (od2Var.u()) {
                                            od2Var.Jb = cd2Var2.g(canvas2);
                                        } else {
                                            od2Var.Jb = true;
                                        }
                                        if (od2Var.W5.D2()) {
                                            od2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (vd2Var2 == null || !vd2Var2.h) {
                                    f13 = 6.0f;
                                    g = emb.g(cd2Var2.R0, nm.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    g = emb.g(vd2Var2.q0, nm.M(6.0f), f27, i19);
                                }
                                i10 = (int) g;
                                if (od2Var.W5.b4()) {
                                    TextPaint textPaint = aje.S2;
                                    int i30 = aje.Qc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(ro2.p(od2Var.f2(i30), i31));
                                    aje.T2.setColor(ro2.p(od2Var.f2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = aje.S2;
                                    int i32 = aje.Pc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(ro2.p(od2Var.f2(i32), i33));
                                    aje.T2.setColor(ro2.p(od2Var.f2(i32), i33));
                                }
                                if (od2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - nm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - nm.M(20.0f)) - this.f) - this.g : 0), (i10 - nm.M(3.0f)) + (!vd2Var2.u2 ? (-vd2Var2.k0) + vd2Var2.j0 : f12));
                                    TextPaint paint = od2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    od2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += od2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - nm.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - nm.M(20.0f)) - this.d) - this.e : 0), (i10 - nm.M(3.0f)) + (!vd2Var2.u2 ? (-vd2Var2.k0) + vd2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (od2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - nm.M(1.0f);
                                    }
                                    od2Var.b2 = i34 - nm.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(nm.M(f10) + i12 + (Math.abs(od2Var.f2) > 1 ? ((i14 - nm.M(20.0f)) - od2Var.e2) - od2Var.f2 : 0), od2Var.b2 + (!vd2Var2.u2 ? (-vd2Var2.k0) + vd2Var2.j0 : f12));
                                    if (od2Var.B0 == -10 && od2Var.A4.g(canvas2)) {
                                        od2Var.invalidate();
                                    }
                                    od2Var.q1(canvas2, -2);
                                    hd2 hd2Var4 = od2Var.rb;
                                    if (hd2Var4 != null && hd2Var4.k2() != null && od2Var.getDelegate().k2().y(od2Var.W5)) {
                                        od2Var.rb.k2().X(od2Var.W5.b4(), od2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = od2Var.s2.getPaint();
                                    if (z3 && (xa7Var = od2Var.W5) != null && !xa7Var.b4() && (ij9Var2 = od2Var.w8) != null) {
                                        paint3.linkColor = ij9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    od2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = od2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    vd2Var = vd2Var2;
                                    cd2Var = cd2Var2;
                                    nn.drawAnimatedEmojis(canvas2, staticLayout2, od2Var.bb, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, od2Var.P1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = od2Var.f2(od2Var.W5.b4() ? aje.Sc : aje.Rc);
                                    i10 = od2Var.s2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    vd2Var = vd2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    cd2Var = cd2Var2;
                                }
                                int i35 = i11;
                                if (od2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += nm.M(f14);
                                    }
                                    int M15 = i15 - nm.M(17.0f);
                                    if (od2Var.A1) {
                                        cd2Var.O0 = ((i12 + i15) - cd2Var.Q0) - nm.M(f13);
                                        cd2Var.P0 = i35;
                                    } else {
                                        cd2Var.O0 = i12 + (od2Var.X1 ? -nm.M(6.3f) : nm.M(f10));
                                        cd2Var.P0 = i10;
                                    }
                                    if (vd2Var != null && vd2Var.v1) {
                                        if (!od2Var.A1 && od2Var.P1 != 1) {
                                            cd2Var.j0((int) nm.V1(vd2Var.r1, M15, vd2Var.N1));
                                        }
                                        cd2Var.O0 = nm.V1(vd2Var.t1, cd2Var.q(), vd2Var.N1) - (cd2Var.Q0 / f14);
                                        cd2Var.P0 = nm.V1(vd2Var.u1, cd2Var.r(), vd2Var.N1) - (cd2Var.R0 / f14);
                                    } else if (!od2Var.A1 && (b5 = od2Var.P1) != 7 && b5 != 1) {
                                        cd2Var.j0(M15);
                                    }
                                    if (od2Var.A1 || !od2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = nm.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int x5 = (int) mq1.x(cd2Var.Q0, f46, f16, cd2Var.O0);
                                        od2Var.Q3 = x5;
                                        int x6 = (int) mq1.x(cd2Var.R0, f46, f16, cd2Var.P0);
                                        od2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (od2Var.Xb && MediaController.x().H(od2Var.W5) && (ryVar = MediaController.x().P0) != null && ryVar.d && canvas2.isHardwareAccelerated()) {
                                        od2Var.Jb = true;
                                        od2Var.aa = true;
                                    } else {
                                        hd2 hd2Var5 = od2Var.rb;
                                        if (hd2Var5 == null || hd2Var5.Q1() == null || !od2Var.rb.Q1().g(od2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                cd2Var.setAlpha(f15);
                                                if (od2Var.u()) {
                                                    od2Var.Jb = cd2Var.g(canvas2);
                                                } else {
                                                    od2Var.Jb = true;
                                                }
                                                if (od2Var.W5.D2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    od2Var.O0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                cd2Var.setAlpha(f24);
                                            } else {
                                                if (od2Var.u()) {
                                                    od2Var.Jb = cd2Var.g(canvas2);
                                                } else {
                                                    od2Var.Jb = true;
                                                }
                                                if (od2Var.W5.D2()) {
                                                    od2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = od2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    od2Var.S3 = (int) (cd2Var.O0 + nm.M(8.0f));
                                    int M17 = (int) (cd2Var.P0 + nm.M(8.0f));
                                    od2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = od2Var.U0;
                                    int i36 = od2Var.S3;
                                    radialProgress22.o(i36, M17, nm.M(24.0f) + i36, nm.M(24.0f) + od2Var.T3);
                                }
                                Paint h2 = od2Var.h2("paintChatTimeBackground");
                                if (this.h == null && cd2Var.U0) {
                                    int M18 = (int) (((cd2Var.O0 + cd2Var.Q0) - nm.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((cd2Var.P0 + cd2Var.R0) - nm.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - nm.M(f9), M19 - nm.M(1.5f), nm.M(f9) + this.c + M18, nm.M(14.5f) + M19);
                                    int alpha6 = h2.getAlpha();
                                    h2.setAlpha((int) (alpha6 * od2Var.r4));
                                    aje.D2.setAlpha((int) (od2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), h2);
                                    h2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    aje.D2.setAlpha(yv7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (od2Var.t2 != null && ((!(z5 = od2Var.R1) || cd2Var.U0) && od2Var.D2 == 0)) {
                                    if (od2Var.W1 && !od2Var.X1 && od2Var.P1 != 8) {
                                        i17 = (int) (((cd2Var.O0 + cd2Var.Q0) - nm.M(f17)) - od2Var.c2);
                                        i10 = (int) ((cd2Var.P0 + cd2Var.R0) - nm.M(f19));
                                        rectF3.set(i17 - nm.M(f9), i10 - nm.M(f20), nm.M(f9) + od2Var.c2 + i17, nm.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), od2Var.h2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (cd2Var.O0 + nm.M(8.5f));
                                        i10 = (int) (cd2Var.P0 + nm.M(f13));
                                        rectF3.set(M20 - nm.M(f9), i10 - nm.M(f20), nm.M(f9) + od2Var.c2 + M20, nm.M(od2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, nm.M(f9), nm.M(f9), h2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (od2Var.X1) {
                                        if (od2Var.R1) {
                                            aje.F2.setColor(od2Var.f2(aje.ud));
                                        } else if (od2Var.W5.b4()) {
                                            aje.F2.setColor(od2Var.f2(aje.Qc));
                                        } else {
                                            aje.F2.setColor(od2Var.f2(aje.Pc));
                                        }
                                    }
                                    od2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                od2Var.F1(canvas2, od2Var.w8.h());
                                int i37 = i12;
                                od2Var.S.b(canvas2, od2Var.tb, i37, od2Var.pc);
                                od2Var.T.b(canvas2, od2Var.tb, i37, od2Var.pc);
                                if (od2Var.x2) {
                                    if (od2Var.W5.b4()) {
                                        int f210 = od2Var.f2(aje.Ib);
                                        if (od2Var.u8 == null) {
                                            if (od2Var.B2 == 27) {
                                                g2 = od2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                od2Var.u8 = g2;
                                            } else {
                                                g2 = od2Var.g2("drawableMsgOutInstant");
                                                od2Var.u8 = g2;
                                            }
                                            od2Var.t8 = f210;
                                            g2.setColorFilter(new PorterDuffColorFilter(f210, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (od2Var.t8 != f210) {
                                            Drawable drawable2 = od2Var.u8;
                                            od2Var.t8 = f210;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(f210, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = od2Var.u8;
                                        aje.G2.setColor(f210);
                                        aje.W1.setColor(aje.q1(0.1f, f210));
                                        qh6 qh6Var2 = this.s;
                                        if (qh6Var2 != null) {
                                            qh6Var2.h(aje.q1(0.1f, f210), aje.q1(0.3f, f210), aje.q1(0.3f, f210), aje.q1(1.2f, f210));
                                        }
                                    } else {
                                        int f211 = od2Var.f2(aje.vd);
                                        if (od2Var.w8 != null && !od2Var.W5.T4()) {
                                            f211 = od2Var.w8.h();
                                        }
                                        if (od2Var.u8 == null) {
                                            byte b9 = od2Var.B2;
                                            if (b9 == 16) {
                                                mutate = od2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                od2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = od2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                od2Var.u8 = mutate;
                                            } else {
                                                mutate = od2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                od2Var.u8 = mutate;
                                            }
                                            od2Var.t8 = f211;
                                            mutate.setColorFilter(new PorterDuffColorFilter(f211, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (od2Var.t8 != f211) {
                                            Drawable drawable3 = od2Var.u8;
                                            od2Var.t8 = f211;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(f211, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = od2Var.u8;
                                        aje.G2.setColor(f211);
                                        aje.W1.setColor(aje.q1(0.1f, f211));
                                        qh6 qh6Var3 = this.s;
                                        if (qh6Var3 != null) {
                                            qh6Var3.h(aje.q1(0.1f, f211), aje.q1(0.3f, f211), aje.q1(0.3f, f211), aje.q1(1.2f, f211));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = nm.M(14.0f) + i13 + i25;
                                        int alpha7 = aje.G2.getAlpha();
                                        aje.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(nm.M(f10) + i37, nm.M(f18) + r3, (i37 + i15) - nm.M(7.0f), Math.max(1, nm.M(0.66f)) + nm.M(f18) + r3, aje.G2);
                                        canvas2 = canvas;
                                        aje.G2.setAlpha(alpha7);
                                        byte b10 = od2Var.B2;
                                        float M22 = nm.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + od2Var.v2;
                                        float x7 = mq1.x(i15, M22, f18, f5);
                                        byte b11 = od2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = nm.M(1.0f) + M21;
                                            int M24 = nm.M(9.0f);
                                            int M25 = nm.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) x7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = nm.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) x7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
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
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (od2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - od2Var.w2, M21);
                                                od2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (od2Var.u2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (od2Var.W5.T4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = nm.M(f10) + i44;
                                        qh6 qh6Var4 = this.s;
                                        if (qh6Var4 != null && !z2 && !qh6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        qh6 qh6Var5 = this.s;
                                        if (qh6Var5 == null) {
                                            if (z2) {
                                                qh6 qh6Var6 = new qh6();
                                                this.s = qh6Var6;
                                                qh6Var6.x.setStrokeWidth(nm.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (qh6Var5.c() || this.s.d())) {
                                            qh6 qh6Var7 = this.s;
                                            f22 = 9.0f;
                                            qh6Var7.b = -1L;
                                            qh6Var7.e();
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, od2Var.G2 + i37, nm.M(36.0f) + M30);
                                            float a3 = od2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            od2Var.O2[0] = 0;
                                            od2Var.C0(0);
                                            od2Var.M2[0].setBounds(i37, M30, od2Var.G2 + i37, nm.M(36.0f) + M30);
                                            od2Var.M2[0].draw(canvas2);
                                            qh6Var = this.s;
                                            if (qh6Var != null || qh6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.f(rectF8);
                                                f23 = f13;
                                                this.s.k(f23);
                                                this.s.draw(canvas2);
                                                od2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, nm.M(f23), nm.M(f23), aje.W1);
                                            b4 = od2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((od2Var.F2 + od2Var.E2) + i37) - nm.M(15.0f);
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
                                                this.u.setColor(aje.G2.getColor());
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
                                            if (od2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(od2Var.E2 + i37, nm.M(10.5f) + M30);
                                                od2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, od2Var.G2 + i37, nm.M(36.0f) + M30);
                                        float a32 = od2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        od2Var.O2[0] = 0;
                                        od2Var.C0(0);
                                        od2Var.M2[0].setBounds(i37, M30, od2Var.G2 + i37, nm.M(36.0f) + M30);
                                        od2Var.M2[0].draw(canvas2);
                                        qh6Var = this.s;
                                        if (qh6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, nm.M(f23), nm.M(f23), aje.W1);
                                        b4 = od2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (od2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (vd2Var2 != null && vd2Var2.v1) {
                                i10 = (int) rh4.z(f8, vd2Var2.N1, (i10 != i29 ? nm.M(2.0f) : i8) + vd2Var2.s1 + nm.M(6.0f), i10);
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
                        if (od2Var.W5.b4()) {
                        }
                        if (od2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (od2Var.s2 != null) {
                        }
                        int i352 = i11;
                        if (od2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = od2Var.P1;
                        if (b3 != 4) {
                        }
                        od2Var.S3 = (int) (cd2Var.O0 + nm.M(8.0f));
                        int M172 = (int) (cd2Var.P0 + nm.M(8.0f));
                        od2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = od2Var.U0;
                        int i362 = od2Var.S3;
                        radialProgress222.o(i362, M172, nm.M(24.0f) + i362, nm.M(24.0f) + od2Var.T3);
                        Paint h22 = od2Var.h2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (od2Var.t2 != null) {
                            if (od2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (od2Var.X1) {
                            }
                            od2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        od2Var.F1(canvas2, od2Var.w8.h());
                        int i372 = i12;
                        od2Var.S.b(canvas2, od2Var.tb, i372, od2Var.pc);
                        od2Var.T.b(canvas2, od2Var.tb, i372, od2Var.pc);
                        if (od2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    Y1 = od2Var.t0 - nm.M(2.0f);
                    i2 = od2Var.s0;
                    M3 = nm.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = od2Var.Z1;
            if (vd2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            ij9Var = od2Var.w8;
            if (ij9Var == null) {
            }
            aje.S2.setColor(ij9Var.a(od2Var.W5, od2Var.Ia, od2Var.Ja, od2Var.pc, 3));
            ij9 ij9Var32 = od2Var.w8;
            byte b72 = od2Var.B2;
            ij9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (od2Var.W5.D4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            hd2 hd2Var6 = od2Var.rb;
            if (hd2Var6 == null) {
            }
            if (od2Var.X1) {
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
            if (od2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (od2Var.j2 == null) {
            }
            if (!od2Var.W1) {
            }
            i9 = g59.v(4.0f, od2Var.W5.l6(vd2Var2), i9);
            i10 = g59.v(4.0f, od2Var.W5.l6(vd2Var2), i10);
            int i292 = i9;
            if (od2Var.R1) {
                if (od2Var.A1) {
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
            if (od2Var.W5.b4()) {
            }
            if (od2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (od2Var.s2 != null) {
            }
            int i3522 = i11;
            if (od2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = od2Var.P1;
            if (b3 != 4) {
            }
            od2Var.S3 = (int) (cd2Var.O0 + nm.M(8.0f));
            int M1722 = (int) (cd2Var.P0 + nm.M(8.0f));
            od2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = od2Var.U0;
            int i3622 = od2Var.S3;
            radialProgress2222.o(i3622, M1722, nm.M(24.0f) + i3622, nm.M(24.0f) + od2Var.T3);
            Paint h222 = od2Var.h2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (od2Var.t2 != null) {
            }
            od2Var.F1(canvas2, od2Var.w8.h());
            int i3722 = i12;
            od2Var.S.b(canvas2, od2Var.tb, i3722, od2Var.pc);
            od2Var.T.b(canvas2, od2Var.tb, i3722, od2Var.pc);
            if (od2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
