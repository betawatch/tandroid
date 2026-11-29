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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ed2 {
    public final bd2 a;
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
    public lj7 q;
    public int r;
    public uc6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public v51 w;
    public hg0 x;

    public ed2(bd2 bd2Var) {
        this.a = bd2Var;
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
        int L;
        int extraTextX;
        int i;
        int L2;
        int U1;
        int i2;
        int L3;
        float f3;
        int i3;
        int i4;
        td9 td9Var;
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
        id2 id2Var;
        int i15;
        RectF rectF2;
        int i16;
        nm nmVar;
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
        uc6 uc6Var;
        float f23;
        byte b4;
        int L4;
        Drawable b22;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        jy jyVar;
        s67 s67Var;
        td9 td9Var2;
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
        jy jyVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        bd2 bd2Var = this.a;
        RadialProgress2 radialProgress2 = bd2Var.Q0;
        ImageReceiver imageReceiver4 = bd2Var.V0;
        RectF rectF4 = bd2Var.M2;
        RectF rectF5 = bd2Var.c4;
        id2 id2Var2 = bd2Var.vb;
        nm nmVar2 = bd2Var.U0;
        if (bd2Var.Q5.q4() || bd2Var.Q5.F4() || bd2Var.R1 || bd2Var.T1 || bd2Var.U1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((bd2Var.getBackgroundDrawableRight() + (id2Var2 != null ? id2Var2.i0 : 0.0f)) - hm.L(10 + ((!bd2Var.Q5.O3() || bd2Var.C6 || bd2Var.K) ? 0 : 6))) - bd2Var.getExtraTextX();
            if (bd2Var.T1) {
                U1 = hm.L(14.0f) + bd2Var.hb;
                L2 = bd2Var.p0 - hm.L(10.0f);
            } else {
                if (bd2Var.U1) {
                    U1 = bd2Var.hb + hm.L(14.0f);
                    i2 = bd2Var.p0;
                    L3 = hm.L(1.0f);
                } else {
                    if (!bd2Var.Q5.q4()) {
                        if (bd2Var.Q5.O3()) {
                            i = bd2Var.getExtraTextX() + hm.L(12.0f) + bd2Var.N6;
                            f2 = 1.0f;
                            if (bd2Var.Q5.D == 19) {
                                i -= Math.max(0, (hm.L(14.0f) + (Math.max(bd2Var.X7, bd2Var.Z7) + i)) - hm.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = bd2Var.C6;
                            int i22 = bd2Var.N6;
                            if (z6) {
                                L = hm.L(12.0f) + i22;
                                extraTextX = bd2Var.getExtraTextX();
                            } else {
                                L = hm.L(bd2Var.K ? 12.0f : 18.0f) + i22;
                                extraTextX = bd2Var.getExtraTextX();
                            }
                            i = L + extraTextX;
                        }
                        L2 = ((int) (i + id2Var2.h0)) - hm.L(1.33f);
                        int i23 = bd2Var.q0;
                        U1 = id2Var2.s2 ? hm.U1(id2Var2.L1, id2Var2.r2, i23) : i23;
                        f3 = L2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = bd2Var.W1;
                        if (id2Var2 == null && id2Var2.J1) {
                            i4 = L2;
                            i24 = hm.U1(id2Var2.L1, id2Var2.I1, i24);
                        } else {
                            i4 = L2;
                        }
                        int i25 = i24;
                        td9Var = bd2Var.o8;
                        if (td9Var == null) {
                            td9Var = new td9(bd2Var);
                            bd2Var.o8 = td9Var;
                        }
                        brb.Y2.setColor(td9Var.a(bd2Var.Q5, bd2Var.wa, bd2Var.xa, bd2Var.dc, 3));
                        td9 td9Var3 = bd2Var.o8;
                        byte b7 = bd2Var.y2;
                        td9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (bd2Var.Q5.q4() || bd2Var.x1) ? false : true;
                        boolean z8 = !(!z7 || !bd2Var.u2 || (b = bd2Var.y2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = bd2Var.y2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!bd2Var.u2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || bd2Var.x1 || b == 26);
                        vc2 vc2Var = bd2Var.fb;
                        z = vc2Var == null && vc2Var.k1(bd2Var, 2);
                        if (!bd2Var.U1 || bd2Var.Q5.v3() || bd2Var.Q5.F4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = U1;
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
                                this.w = new v51(bd2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (bd2Var.u2 ? hm.L(42.0f) : 0)) / f36) + U1);
                            RectF rectF6 = hm.P;
                            rectF6.set(f3, U1 - hm.L(6.0f), i4 + i3, U1 + i25 + (bd2Var.u2 ? hm.L(42.0f) : 0));
                            bd2Var.o8.o(z);
                            float floor = (float) Math.floor(rha.U0 / (bd2Var.Q5.q4() ? f36 : 3.0f));
                            td9 td9Var4 = bd2Var.o8;
                            if (z8) {
                                boolean z10 = id2Var2.t1;
                                boolean z11 = bd2Var.x1;
                                if (z10) {
                                    f34 = id2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float L5 = hm.L(18.0f) + nmVar2.O0;
                                StaticLayout staticLayout = bd2Var.g2;
                                if (staticLayout != null) {
                                    f35 = f37;
                                    i21 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                                } else {
                                    f35 = f37;
                                    i21 = 0;
                                }
                                f33 = (L5 + i21) * f35;
                            } else {
                                f32 = floor;
                                f33 = 0.0f;
                            }
                            td9Var4.j(f33);
                            i6 = U1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            td9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = bd2Var.o8.x;
                            hg0 hg0Var = this.x;
                            if (hg0Var == null) {
                                bd2Var.eb = i26;
                                hg0 Y = brb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(bd2Var);
                                brb.D1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(bd2Var);
                            } else if (bd2Var.eb != i26) {
                                bd2Var.eb = i26;
                                brb.F1(hg0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            bd2Var.o8.f(canvas, rectF6, f);
                            b2 = 1;
                            bd2Var.o8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (bd2Var.O1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int L6 = i5 - hm.L(17.0f);
                            if (bd2Var.x1) {
                                nmVar2.L0 = ((i7 + i5) - nmVar2.N0) - hm.L(6.0f);
                                nmVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                nmVar2.L0 = (bd2Var.U1 ? -hm.L(6.3f) : hm.L(f6)) + i7;
                                i9 = i6;
                                nmVar2.M0 = i9;
                            }
                            if (id2Var2 == null || !id2Var2.t1) {
                                f30 = 2.0f;
                                if (!bd2Var.x1 && (b6 = bd2Var.M1) != 7 && b6 != b2) {
                                    nmVar2.l0(L6);
                                }
                            } else {
                                if (!bd2Var.x1 && bd2Var.M1 != b2) {
                                    nmVar2.l0((int) hm.R1(id2Var2.p1, L6, id2Var2.L1));
                                }
                                nmVar2.L0 = hm.R1(id2Var2.r1, nmVar2.r(), id2Var2.L1) - (nmVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                nmVar2.M0 = hm.R1(id2Var2.s1, nmVar2.s(), id2Var2.L1) - (nmVar2.O0 / 2.0f);
                            }
                            if (!bd2Var.x1 && bd2Var.y1) {
                                int L7 = hm.L(48.0f);
                                float f39 = L7;
                                float f40 = f30;
                                int z12 = (int) bq1.z(nmVar2.N0, f39, f40, nmVar2.L0);
                                bd2Var.K3 = z12;
                                int z13 = (int) bq1.z(nmVar2.O0, f39, f40, nmVar2.M0);
                                bd2Var.L3 = z13;
                                radialProgress2.p(z12, z13, z12 + L7, z13 + L7);
                            }
                            if (bd2Var.Lb && MediaController.z().H(bd2Var.Q5) && (jyVar2 = MediaController.z().M0) != null && jyVar2.d && canvas2.isHardwareAccelerated()) {
                                bd2Var.xb = true;
                                bd2Var.S9 = true;
                            } else {
                                vc2 vc2Var2 = bd2Var.fb;
                                if (vc2Var2 == null || vc2Var2.J1() == null || !bd2Var.fb.J1().g(bd2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        nmVar2.setAlpha(f4);
                                        if (bd2Var.x()) {
                                            bd2Var.xb = nmVar2.g(canvas2);
                                        } else {
                                            bd2Var.xb = true;
                                        }
                                        if (bd2Var.Q5.t2()) {
                                            imageReceiver4.setAlpha(f4);
                                            bd2Var.N0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        nmVar2.setAlpha(1.0f);
                                    } else {
                                        if (bd2Var.x()) {
                                            bd2Var.xb = nmVar2.g(canvas2);
                                        } else {
                                            bd2Var.xb = true;
                                        }
                                        if (bd2Var.Q5.t2()) {
                                            bd2Var.N0(canvas2);
                                        }
                                    }
                                    i10 = (int) (nmVar2.O0 + hm.L(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (nmVar2.O0 + hm.L(6.0f) + i9);
                        }
                        if (bd2Var.g2 == null) {
                            if (bd2Var.h2 != null) {
                                i10 += hm.L(f7);
                            }
                            int L8 = i10 - hm.L(f7);
                            int alpha = brb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                brb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(bd2Var.d2) > f8) {
                                f29 = ((i5 - hm.L(bd2Var.U1 ? 0.0f : 20.0f)) - bd2Var.f2) - bd2Var.d2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float L9 = f29 + (bd2Var.U1 ? i8 : hm.L(f6)) + f41;
                            i11 = L8;
                            canvas2.translate(L9, i10 - hm.L(f8));
                            isa.f(canvas2, bd2Var.g2);
                            canvas2.restore();
                            if (bd2Var.h2 != null) {
                                float L10 = L9 + bd2Var.e2 + hm.L(12.0f);
                                bd2Var.k2 = L10;
                                bd2Var.l2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(L10 - hm.L(6.0f), bd2Var.l2 - hm.L(2.0f), bd2Var.k2 + bd2Var.i2 + hm.L(6.0f), bd2Var.l2 + bd2Var.j2 + hm.L(2.0f));
                                v51 v51Var = bd2Var.n2;
                                if (v51Var == null) {
                                    v51Var = new v51(bd2Var);
                                    bd2Var.n2 = v51Var;
                                }
                                float a2 = v51Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                brb.M2.setColor(brb.Y2.getColor());
                                int alpha2 = brb.M2.getAlpha();
                                brb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), brb.M2);
                                brb.M2.setAlpha(alpha2);
                                brb.c3.setColor(brb.Y2.getColor());
                                brb.c3.setAlpha(brb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(bd2Var.k2, bd2Var.l2);
                                bd2Var.h2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = bd2Var.g2.getLineBottom(r2.getLineCount() - 1) + i20;
                            brb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!bd2Var.T1 || bd2Var.U1) && bd2Var.Q5.V5(id2Var2) != 0) {
                            i9 = mk9.w(4.0f, bd2Var.Q5.V5(id2Var2), i9);
                            i10 = mk9.w(4.0f, bd2Var.Q5.V5(id2Var2), i10);
                        }
                        int i29 = i9;
                        if (bd2Var.O1 && z8) {
                            if (bd2Var.x1) {
                                float f42 = (id2Var2 == null || !id2Var2.t1) ? 1.0f : id2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((hm.L(2.0f) * f42) + i10);
                                }
                                int L11 = i5 - hm.L(17.0f);
                                f9 = 4.0f;
                                if (bd2Var.x1 || bd2Var.y2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = hm.Q;
                                    int L12 = hm.L(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(L12, i10, mk9.w(f43, i7, L11), ((int) nmVar2.O0) + i10);
                                    RectF rectF7 = hm.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = bd2Var.e4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (nmVar2.n() != null) {
                                                int[] b8 = lme.b(nmVar2.n(), brb.h1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = bd2Var.e4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = bd2Var.e4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = bd2Var.V9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            bd2Var.V9 = new Path();
                                        }
                                        bd2Var.V9.addRoundRect(rectF7, hm.L(4.0f), hm.L(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(bd2Var.V9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((bd2Var.D2 - nmVar2.N0) - hm.L(f10)) - (id2Var2 == null ? 0.0f : bd2Var.Q5.O3() ? id2Var2.h0 : -id2Var2.i0)) / 2.0f;
                                }
                                if (bd2Var.A2 != 0) {
                                    float L13 = hm.L(f10) + i12;
                                    nmVar2.L0 = bq1.z(this.r, nmVar2.N0, 2.0f, f26 + L13);
                                    float f44 = i10;
                                    nmVar2.M0 = f44;
                                    rectF5.set(L13, f44, r5 + r10, nmVar2.x());
                                    brb.M2.setColor(co2.p(bd2Var.A2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, hm.L(4.0f), hm.L(4.0f), brb.M2);
                                } else {
                                    nmVar2.L0 = f26 + f5 + hm.L(f10);
                                    nmVar2.M0 = i10;
                                }
                                if (bd2Var.y2 != 17) {
                                    if (id2Var2 != null && id2Var2.t1) {
                                        if (!bd2Var.x1 && bd2Var.M1 != 1) {
                                            nmVar2.l0((int) hm.R1(id2Var2.p1, L11, id2Var2.L1));
                                        }
                                        nmVar2.L0 = hm.R1(id2Var2.r1, nmVar2.r(), id2Var2.L1) - (nmVar2.N0 / 2.0f);
                                        nmVar2.M0 = hm.R1(id2Var2.s1, nmVar2.s(), id2Var2.L1) - (nmVar2.O0 / 2.0f);
                                    } else if (!bd2Var.x1 && bd2Var.M1 != 1) {
                                        nmVar2.l0(L11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(nmVar2.L0, nmVar2.M0, nmVar2.w(), nmVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        brb.M2.setShader(null);
                                        brb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            brb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = ye0.d(ye0.c(hm.q1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        brb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            brb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        lj7 lj7Var = new lj7(true, this.j, this.l, this.m, this.n);
                                        this.q = lj7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            nmVar2.W(lj7Var.k);
                                        }
                                        if (!nmVar2.D()) {
                                            this.q.u(hm.L(4.0f));
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    lj7 lj7Var2 = this.q;
                                    if (lj7Var2 != null) {
                                        lj7Var2.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (bd2Var.A2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(nmVar2.L0, nmVar2.M0, nmVar2.w(), nmVar2.x(), brb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, hm.L(4.0f), hm.L(4.0f), brb.M2);
                                    }
                                    brb.M2.setShader(null);
                                    brb.M2.setAlpha(op7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (bd2Var.O1 && bd2Var.u2 && bd2Var.y2 != 9) {
                                    if (bd2Var.y1) {
                                        int L14 = hm.L(48.0f);
                                        float f45 = L14;
                                        f11 = 2.0f;
                                        int z14 = (int) bq1.z(nmVar2.N0, f45, 2.0f, nmVar2.L0);
                                        bd2Var.K3 = z14;
                                        int z15 = (int) bq1.z(nmVar2.O0, f45, 2.0f, nmVar2.M0);
                                        bd2Var.L3 = z15;
                                        radialProgress2.p(z14, z15, z14 + L14, L14 + z15);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    vc2 vc2Var3 = bd2Var.fb;
                                    if (vc2Var3 != null && vc2Var3.J1() != null && bd2Var.fb.J1().g(bd2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        nmVar2.setAlpha(f4);
                                        if (bd2Var.x()) {
                                            bd2Var.xb = nmVar2.g(canvas2);
                                        } else {
                                            bd2Var.xb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (bd2Var.Q5.t2()) {
                                            imageReceiver.setAlpha(f4);
                                            bd2Var.N0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        nmVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (bd2Var.x()) {
                                            bd2Var.xb = nmVar2.g(canvas2);
                                        } else {
                                            bd2Var.xb = true;
                                        }
                                        if (bd2Var.Q5.t2()) {
                                            bd2Var.N0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (id2Var2 == null || !id2Var2.h) {
                                    f13 = 6.0f;
                                    v = mk9.v(nmVar2.O0, hm.L(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    v = mk9.v(id2Var2.q0, hm.L(6.0f), f27, i19);
                                }
                                i10 = (int) v;
                                if (bd2Var.Q5.O3()) {
                                    TextPaint textPaint = brb.Y2;
                                    int i30 = brb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(co2.p(bd2Var.a2(i30), i31));
                                    brb.Z2.setColor(co2.p(bd2Var.a2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = brb.Y2;
                                    int i32 = brb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(co2.p(bd2Var.a2(i32), i33));
                                    brb.Z2.setColor(co2.p(bd2Var.a2(i32), i33));
                                }
                                if (bd2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += hm.L(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - hm.L(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(hm.L(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - hm.L(20.0f)) - this.f) - this.g : 0), (i10 - hm.L(3.0f)) + (!id2Var2.s2 ? (-id2Var2.k0) + id2Var2.j0 : f12));
                                    TextPaint paint = bd2Var.o2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    isa.f(canvas2, bd2Var.o2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += bd2Var.o2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += hm.L(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - hm.L(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(hm.L(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - hm.L(20.0f)) - this.d) - this.e : 0), (i10 - hm.L(3.0f)) + (!id2Var2.s2 ? (-id2Var2.k0) + id2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    isa.f(canvas2, this.i);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (bd2Var.p2 != null) {
                                    if (i10 != i13) {
                                        i10 += hm.L(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - hm.L(1.0f);
                                    }
                                    bd2Var.Y1 = i34 - hm.L(3.0f);
                                    canvas2.save();
                                    canvas2.translate(hm.L(f10) + i12 + (Math.abs(bd2Var.c2) > 1 ? ((i14 - hm.L(20.0f)) - bd2Var.b2) - bd2Var.c2 : 0), bd2Var.Y1 + (!id2Var2.s2 ? (-id2Var2.k0) + id2Var2.j0 : f12));
                                    if (bd2Var.y0 == -10 && bd2Var.u4.g(canvas2)) {
                                        bd2Var.invalidate();
                                    }
                                    bd2Var.o1(canvas2, -2);
                                    vc2 vc2Var4 = bd2Var.fb;
                                    if (vc2Var4 != null && vc2Var4.l2() != null && bd2Var.getDelegate().l2().y(bd2Var.Q5)) {
                                        bd2Var.fb.l2().X(bd2Var.Q5.O3(), bd2Var.p2, canvas2);
                                    }
                                    TextPaint paint3 = bd2Var.p2.getPaint();
                                    if (z3 && (s67Var = bd2Var.Q5) != null && !s67Var.O3() && (td9Var2 = bd2Var.o8) != null) {
                                        paint3.linkColor = td9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    isa.f(canvas2, bd2Var.p2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = bd2Var.p2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    id2Var = id2Var2;
                                    nmVar = nmVar2;
                                    hn.drawAnimatedEmojis(canvas2, staticLayout2, bd2Var.Pa, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, bd2Var.L1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = bd2Var.a2(bd2Var.Q5.O3() ? brb.Yc : brb.Xc);
                                    i10 = bd2Var.p2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    id2Var = id2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    nmVar = nmVar2;
                                }
                                int i35 = i11;
                                if (bd2Var.O1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += hm.L(f14);
                                    }
                                    int L15 = i15 - hm.L(17.0f);
                                    if (bd2Var.x1) {
                                        nmVar.L0 = ((i12 + i15) - nmVar.N0) - hm.L(f13);
                                        nmVar.M0 = i35;
                                    } else {
                                        nmVar.L0 = i12 + (bd2Var.U1 ? -hm.L(6.3f) : hm.L(f10));
                                        nmVar.M0 = i10;
                                    }
                                    if (id2Var != null && id2Var.t1) {
                                        if (!bd2Var.x1 && bd2Var.M1 != 1) {
                                            nmVar.l0((int) hm.R1(id2Var.p1, L15, id2Var.L1));
                                        }
                                        nmVar.L0 = hm.R1(id2Var.r1, nmVar.r(), id2Var.L1) - (nmVar.N0 / f14);
                                        nmVar.M0 = hm.R1(id2Var.s1, nmVar.s(), id2Var.L1) - (nmVar.O0 / f14);
                                    } else if (!bd2Var.x1 && (b5 = bd2Var.M1) != 7 && b5 != 1) {
                                        nmVar.l0(L15);
                                    }
                                    if (bd2Var.x1 || !bd2Var.y1) {
                                        f16 = f14;
                                    } else {
                                        int L16 = hm.L(48.0f);
                                        float f46 = L16;
                                        f16 = f14;
                                        int z16 = (int) bq1.z(nmVar.N0, f46, f16, nmVar.L0);
                                        bd2Var.K3 = z16;
                                        int z17 = (int) bq1.z(nmVar.O0, f46, f16, nmVar.M0);
                                        bd2Var.L3 = z17;
                                        radialProgress2.p(z16, z17, z16 + L16, L16 + z17);
                                    }
                                    if (bd2Var.Lb && MediaController.z().H(bd2Var.Q5) && (jyVar = MediaController.z().M0) != null && jyVar.d && canvas2.isHardwareAccelerated()) {
                                        bd2Var.xb = true;
                                        bd2Var.S9 = true;
                                    } else {
                                        vc2 vc2Var5 = bd2Var.fb;
                                        if (vc2Var5 == null || vc2Var5.J1() == null || !bd2Var.fb.J1().g(bd2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                nmVar.setAlpha(f15);
                                                if (bd2Var.x()) {
                                                    bd2Var.xb = nmVar.g(canvas2);
                                                } else {
                                                    bd2Var.xb = true;
                                                }
                                                if (bd2Var.Q5.t2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    bd2Var.N0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                nmVar.setAlpha(f24);
                                            } else {
                                                if (bd2Var.x()) {
                                                    bd2Var.xb = nmVar.g(canvas2);
                                                } else {
                                                    bd2Var.xb = true;
                                                }
                                                if (bd2Var.Q5.t2()) {
                                                    bd2Var.N0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = bd2Var.M1;
                                if (b3 != 4 || b3 == 2) {
                                    bd2Var.M3 = (int) (nmVar.L0 + hm.L(8.0f));
                                    int L17 = (int) (nmVar.M0 + hm.L(8.0f));
                                    bd2Var.N3 = L17;
                                    RadialProgress2 radialProgress22 = bd2Var.R0;
                                    int i36 = bd2Var.M3;
                                    radialProgress22.p(i36, L17, hm.L(24.0f) + i36, hm.L(24.0f) + bd2Var.N3);
                                }
                                Paint c2 = bd2Var.c2("paintChatTimeBackground");
                                if (this.h == null && nmVar.R0) {
                                    int L18 = (int) (((nmVar.L0 + nmVar.N0) - hm.L(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int L19 = (int) ((nmVar.M0 + nmVar.O0) - hm.L(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(L18 - hm.L(f9), L19 - hm.L(1.5f), hm.L(f9) + this.c + L18, hm.L(14.5f) + L19);
                                    int alpha6 = c2.getAlpha();
                                    c2.setAlpha((int) (alpha6 * bd2Var.l4));
                                    brb.J2.setAlpha((int) (bd2Var.l4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, hm.L(f9), hm.L(f9), c2);
                                    c2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(L18, L19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    brb.J2.setAlpha(op7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (bd2Var.q2 != null && ((!(z5 = bd2Var.O1) || nmVar.R0) && bd2Var.A2 == 0)) {
                                    if (bd2Var.T1 && !bd2Var.U1 && bd2Var.M1 != 8) {
                                        i17 = (int) (((nmVar.L0 + nmVar.N0) - hm.L(f17)) - bd2Var.Z1);
                                        i10 = (int) ((nmVar.M0 + nmVar.O0) - hm.L(f19));
                                        rectF3.set(i17 - hm.L(f9), i10 - hm.L(f20), hm.L(f9) + bd2Var.Z1 + i17, hm.L(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, hm.L(f9), hm.L(f9), bd2Var.c2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int L20 = (int) (nmVar.L0 + hm.L(8.5f));
                                        i10 = (int) (nmVar.M0 + hm.L(f13));
                                        rectF3.set(L20 - hm.L(f9), i10 - hm.L(f20), hm.L(f9) + bd2Var.Z1 + L20, hm.L(bd2Var.M1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, hm.L(f9), hm.L(f9), c2);
                                        i17 = L20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (bd2Var.U1) {
                                        if (bd2Var.O1) {
                                            brb.L2.setColor(bd2Var.a2(brb.Ad));
                                        } else if (bd2Var.Q5.O3()) {
                                            brb.L2.setColor(bd2Var.a2(brb.Wc));
                                        } else {
                                            brb.L2.setColor(bd2Var.a2(brb.Vc));
                                        }
                                    }
                                    bd2Var.q2.draw(canvas2);
                                    canvas2.restore();
                                }
                                bd2Var.C1(canvas2, bd2Var.o8.h());
                                int i37 = i12;
                                bd2Var.P.b(canvas2, bd2Var.hb, i37, bd2Var.dc);
                                bd2Var.Q.b(canvas2, bd2Var.hb, i37, bd2Var.dc);
                                if (bd2Var.u2) {
                                    if (bd2Var.Q5.O3()) {
                                        int a22 = bd2Var.a2(brb.Ob);
                                        if (bd2Var.m8 == null) {
                                            if (bd2Var.y2 == 27) {
                                                b22 = bd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                bd2Var.m8 = b22;
                                            } else {
                                                b22 = bd2Var.b2("drawableMsgOutInstant");
                                                bd2Var.m8 = b22;
                                            }
                                            bd2Var.l8 = a22;
                                            b22.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (bd2Var.l8 != a22) {
                                            Drawable drawable2 = bd2Var.m8;
                                            bd2Var.l8 = a22;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(a22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = bd2Var.m8;
                                        brb.M2.setColor(a22);
                                        brb.Y1.setColor(brb.p1(0.1f, a22));
                                        uc6 uc6Var2 = this.s;
                                        if (uc6Var2 != null) {
                                            uc6Var2.g(brb.p1(0.1f, a22), brb.p1(0.3f, a22), brb.p1(0.3f, a22), brb.p1(1.2f, a22));
                                        }
                                    } else {
                                        int a23 = bd2Var.a2(brb.Bd);
                                        if (bd2Var.o8 != null && !bd2Var.Q5.F4()) {
                                            a23 = bd2Var.o8.h();
                                        }
                                        if (bd2Var.m8 == null) {
                                            byte b9 = bd2Var.y2;
                                            if (b9 == 16) {
                                                mutate = bd2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                bd2Var.m8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = bd2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                bd2Var.m8 = mutate;
                                            } else {
                                                mutate = bd2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                bd2Var.m8 = mutate;
                                            }
                                            bd2Var.l8 = a23;
                                            mutate.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (bd2Var.l8 != a23) {
                                            Drawable drawable3 = bd2Var.m8;
                                            bd2Var.l8 = a23;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(a23, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = bd2Var.m8;
                                        brb.M2.setColor(a23);
                                        brb.Y1.setColor(brb.p1(0.1f, a23));
                                        uc6 uc6Var3 = this.s;
                                        if (uc6Var3 != null) {
                                            uc6Var3.g(brb.p1(0.1f, a23), brb.p1(0.3f, a23), brb.p1(0.3f, a23), brb.p1(1.2f, a23));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int L21 = hm.L(14.0f) + i13 + i25;
                                        int alpha7 = brb.M2.getAlpha();
                                        brb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(hm.L(f10) + i37, hm.L(f18) + r3, (i37 + i15) - hm.L(7.0f), Math.max(1, hm.L(0.66f)) + hm.L(f18) + r3, brb.M2);
                                        canvas2 = canvas;
                                        brb.M2.setAlpha(alpha7);
                                        byte b10 = bd2Var.y2;
                                        float L22 = hm.L(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + bd2Var.s2;
                                        float z18 = bq1.z(i15, L22, f18, f5);
                                        byte b11 = bd2Var.y2;
                                        if (b11 == 0) {
                                            float L23 = hm.L(1.0f) + L21;
                                            int L24 = hm.L(9.0f);
                                            int L25 = hm.L(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) z18;
                                                int i39 = (int) L23;
                                                drawable4.setBounds(i38, i39, L24 + i38, L25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            L4 = hm.L(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) z18;
                                            int i41 = L21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            L4 = hm.L(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                z18 -= hm.L(11.0f);
                                                float L26 = L22 + z18 + hm.L(f9);
                                                float L27 = L21 - hm.L(2.0f);
                                                int L28 = hm.L(18.0f);
                                                int L29 = hm.L(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) L26;
                                                    int i43 = (int) L27;
                                                    drawable4.setBounds(i42, i43, L28 + i42, L29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (bd2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(z18 - bd2Var.t2, L21);
                                                isa.f(canvas2, bd2Var.r2);
                                                canvas2.restore();
                                            }
                                        }
                                        z18 += L4;
                                        if (bd2Var.r2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (bd2Var.Q5.F4()) {
                                            f10 = -5.0f;
                                        }
                                        int L30 = hm.L(f10) + i44;
                                        uc6 uc6Var4 = this.s;
                                        if (uc6Var4 != null && !z2 && !uc6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        uc6 uc6Var5 = this.s;
                                        if (uc6Var5 == null) {
                                            if (z2) {
                                                uc6 uc6Var6 = new uc6();
                                                this.s = uc6Var6;
                                                uc6Var6.x.setStrokeWidth(hm.L(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (uc6Var5.c() || this.s.d())) {
                                            uc6 uc6Var7 = this.s;
                                            f22 = 9.0f;
                                            uc6Var7.b = -1L;
                                            uc6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, L30, bd2Var.D2 + i37, hm.L(36.0f) + L30);
                                            float a3 = bd2Var.H2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            bd2Var.L2[0] = 0;
                                            bd2Var.B0(0);
                                            bd2Var.J2[0].setBounds(i37, L30, bd2Var.D2 + i37, hm.L(36.0f) + L30);
                                            bd2Var.J2[0].draw(canvas2);
                                            uc6Var = this.s;
                                            if (uc6Var != null || uc6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                bd2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, hm.L(f23), hm.L(f23), brb.Y1);
                                            b4 = bd2Var.y2;
                                            if (b4 != 0) {
                                                int L31 = ((bd2Var.C2 + bd2Var.B2) + i37) - hm.L(15.0f);
                                                int L32 = hm.L(11.5f) + L30;
                                                int L33 = hm.L(f22);
                                                int L34 = hm.L(13.0f);
                                                if (drawable4 != null) {
                                                    drawable4.setBounds(L31, L32, L33 + L31, L34 + L32);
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
                                                this.u.setColor(brb.M2.getColor());
                                                this.u.setStrokeWidth(hm.N(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - hm.L(11.0f), rectF8.top + hm.L(f23));
                                                this.t.lineTo(rectF8.right - hm.L(f23), rectF8.top + hm.L(f23));
                                                this.t.lineTo(rectF8.right - hm.L(f23), rectF8.top + hm.L(11.0f));
                                                this.t.moveTo(rectF8.right - hm.N(11.66f), rectF8.top + hm.L(11.66f));
                                                this.t.lineTo(rectF8.right - hm.L(f23), rectF8.top + hm.L(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (bd2Var.r2 != null) {
                                                canvas2.save();
                                                canvas2.translate(bd2Var.B2 + i37, hm.L(10.5f) + L30);
                                                isa.f(canvas2, bd2Var.r2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, L30, bd2Var.D2 + i37, hm.L(36.0f) + L30);
                                        float a32 = bd2Var.H2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        bd2Var.L2[0] = 0;
                                        bd2Var.B0(0);
                                        bd2Var.J2[0].setBounds(i37, L30, bd2Var.D2 + i37, hm.L(36.0f) + L30);
                                        bd2Var.J2[0].draw(canvas2);
                                        uc6Var = this.s;
                                        if (uc6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, hm.L(f23), hm.L(f23), brb.Y1);
                                        b4 = bd2Var.y2;
                                        if (b4 != 0) {
                                        }
                                        if (bd2Var.r2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (id2Var2 != null && id2Var2.t1) {
                                i10 = (int) te4.A(f8, id2Var2.L1, (i10 != i29 ? hm.L(2.0f) : i8) + id2Var2.q1 + hm.L(6.0f), i10);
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
                        if (bd2Var.Q5.O3()) {
                        }
                        if (bd2Var.o2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (bd2Var.p2 != null) {
                        }
                        int i352 = i11;
                        if (bd2Var.O1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = bd2Var.M1;
                        if (b3 != 4) {
                        }
                        bd2Var.M3 = (int) (nmVar.L0 + hm.L(8.0f));
                        int L172 = (int) (nmVar.M0 + hm.L(8.0f));
                        bd2Var.N3 = L172;
                        RadialProgress2 radialProgress222 = bd2Var.R0;
                        int i362 = bd2Var.M3;
                        radialProgress222.p(i362, L172, hm.L(24.0f) + i362, hm.L(24.0f) + bd2Var.N3);
                        Paint c22 = bd2Var.c2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (bd2Var.q2 != null) {
                            if (bd2Var.T1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (bd2Var.U1) {
                            }
                            bd2Var.q2.draw(canvas2);
                            canvas2.restore();
                        }
                        bd2Var.C1(canvas2, bd2Var.o8.h());
                        int i372 = i12;
                        bd2Var.P.b(canvas2, bd2Var.hb, i372, bd2Var.dc);
                        bd2Var.Q.b(canvas2, bd2Var.hb, i372, bd2Var.dc);
                        if (bd2Var.u2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    U1 = bd2Var.q0 - hm.L(2.0f);
                    i2 = bd2Var.p0;
                    L3 = hm.L(1.0f);
                }
                L2 = L3 + i2;
            }
            f2 = 1.0f;
            f3 = L2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = bd2Var.W1;
            if (id2Var2 == null) {
            }
            i4 = L2;
            int i252 = i242;
            td9Var = bd2Var.o8;
            if (td9Var == null) {
            }
            brb.Y2.setColor(td9Var.a(bd2Var.Q5, bd2Var.wa, bd2Var.xa, bd2Var.dc, 3));
            td9 td9Var32 = bd2Var.o8;
            byte b72 = bd2Var.y2;
            td9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (bd2Var.Q5.q4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            vc2 vc2Var6 = bd2Var.fb;
            if (vc2Var6 == null) {
            }
            if (bd2Var.U1) {
            }
            f4 = f;
            i5 = i3;
            i6 = U1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (bd2Var.O1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (bd2Var.g2 == null) {
            }
            if (!bd2Var.T1) {
            }
            i9 = mk9.w(4.0f, bd2Var.Q5.V5(id2Var2), i9);
            i10 = mk9.w(4.0f, bd2Var.Q5.V5(id2Var2), i10);
            int i292 = i9;
            if (bd2Var.O1) {
                if (bd2Var.x1) {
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
            if (bd2Var.Q5.O3()) {
            }
            if (bd2Var.o2 != null) {
            }
            if (this.i != null) {
            }
            if (bd2Var.p2 != null) {
            }
            int i3522 = i11;
            if (bd2Var.O1) {
            }
            f15 = f;
            f16 = f14;
            b3 = bd2Var.M1;
            if (b3 != 4) {
            }
            bd2Var.M3 = (int) (nmVar.L0 + hm.L(8.0f));
            int L1722 = (int) (nmVar.M0 + hm.L(8.0f));
            bd2Var.N3 = L1722;
            RadialProgress2 radialProgress2222 = bd2Var.R0;
            int i3622 = bd2Var.M3;
            radialProgress2222.p(i3622, L1722, hm.L(24.0f) + i3622, hm.L(24.0f) + bd2Var.N3);
            Paint c222 = bd2Var.c2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (bd2Var.q2 != null) {
            }
            bd2Var.C1(canvas2, bd2Var.o8.h());
            int i3722 = i12;
            bd2Var.P.b(canvas2, bd2Var.hb, i3722, bd2Var.dc);
            bd2Var.Q.b(canvas2, bd2Var.hb, i3722, bd2Var.dc);
            if (bd2Var.u2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
