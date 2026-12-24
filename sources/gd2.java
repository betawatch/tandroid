// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gd2 {
    public final yd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public gd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        fc7 fc7Var;
        yd2 yd2Var = this.a;
        md2 md2Var = yd2Var.G4;
        fe2 fe2Var = yd2Var.Ab;
        RadialProgress2 radialProgress2 = yd2Var.Q0;
        if (yd2Var.T5.Y3()) {
            p0c.I2.setColor(p0c.u0(p0c.ec, yd2Var.ic));
            p0c.J2.setColor(p0c.u0(yd2Var.J2() ? p0c.Xb : p0c.Wb, yd2Var.ic));
            p0c.H2.setColor(p0c.u0(yd2Var.J2() ? p0c.gc : p0c.fc, yd2Var.ic));
            radialProgress2.d = p0c.u0((yd2Var.J2() || yd2Var.S3) ? p0c.cc : p0c.bc, yd2Var.ic);
        } else {
            yl9 yl9Var = yd2Var.t8;
            if (yl9Var == null || !yd2Var.R1) {
                p0c.I2.setColor(p0c.u0(p0c.ce, yd2Var.ic));
                p0c.J2.setColor(p0c.u0(yd2Var.J2() ? p0c.be : p0c.ae, yd2Var.ic));
                p0c.H2.setColor(p0c.u0(yd2Var.J2() ? p0c.ee : p0c.de, yd2Var.ic));
                radialProgress2.d = p0c.u0((yd2Var.J2() || yd2Var.S3) ? p0c.Ud : p0c.Td, yd2Var.ic);
            } else {
                p0c.I2.setColor(yl9Var.h());
                p0c.J2.setColor(p0c.b(p0c.u0(yd2Var.J2() ? p0c.be : p0c.ae, yd2Var.ic), yd2Var.t8.h()));
                p0c.H2.setColor(p0c.b(p0c.u0(yd2Var.J2() ? p0c.ee : p0c.de, yd2Var.ic), yd2Var.t8.h()));
                radialProgress2.d = p0c.b(p0c.u0((yd2Var.J2() || yd2Var.S3) ? p0c.Ud : p0c.Td, yd2Var.ic), yd2Var.t8.h());
                md2 md2Var2 = yd2Var.G4;
                int b = p0c.b(p0c.u0(p0c.fe, yd2Var.ic), yd2Var.t8.h());
                int b2 = p0c.b(p0c.u0(p0c.ge, yd2Var.ic), yd2Var.t8.h());
                int i = p0c.ie;
                md2Var2.f(b, b2, p0c.b(p0c.u0(i, yd2Var.ic), yd2Var.t8.h()), p0c.b(p0c.u0(i, yd2Var.ic), yd2Var.t8.h()), p0c.b(p0c.u0(p0c.he, yd2Var.ic), yd2Var.t8.h()));
            }
        }
        float f3 = fe2Var.x0 ? fe2Var.h0 : 0.0f;
        eb7 eb7Var = yd2Var.J2() ? yd2Var.R6 : yd2Var.Q6;
        radialProgress2.i.B = eb7Var;
        radialProgress2.j.B = eb7Var;
        radialProgress2.I = 1.0f;
        if (yd2Var.O1 && (fc7Var = yd2Var.T5) != null && fc7Var.y2() && yd2Var.T5.y4()) {
            if (yd2Var.T5.O0) {
                float f4 = yd2Var.ea;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= yd2Var.ea;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(yd2Var.R4 + f3 + this.e, yd2Var.getMediaOffsetY() + bm.M(13.0f) + yd2Var.mb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.y().H(yd2Var.T5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                yd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            yd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = yd2Var.K4;
            if (fe2Var.x0) {
                f9 += fe2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = yd2Var.J4 + f3;
                canvas.saveLayerAlpha(f10, f9, (md2Var.f - n9a.E) + f10 + bm.M(24.0f), bm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(yd2Var.J4 + f3, f9);
            md2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = yd2Var.R4 + f3 + this.g;
            float mediaOffsetY = yd2Var.getMediaOffsetY() + bm.M(35.0f) + yd2Var.mb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = ho4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + yd2Var.R4, yd2Var.getMediaOffsetY() + bm.M(57.0f) + yd2Var.mb);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        if (yd2Var.W3()) {
            if (yd2Var.T5.Y3()) {
                drawable = yd2Var.f2(yd2Var.J2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = yd2Var.J2() ? p0c.X3 : p0c.W3;
            }
            int M = ((((int) f) + yd2Var.g7) - bm.M(yd2Var.T5.D == 0 ? 58.0f : 48.0f)) - bm.M(yd2Var.R1 ? 18.0f : 0.0f);
            yd2Var.V3 = M;
            int M2 = ((int) f2) - bm.M(2.0f);
            yd2Var.W3 = M2;
            rg0.r(M, M2, drawable);
            float f13 = fe2Var.L1;
            if (f13 != 1.0f && fe2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (fe2Var.L1 == 1.0f || !fe2Var.i2) {
                return;
            }
            drawable.setAlpha(xw7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        int min = Math.min(yd2Var.j2(i), bm.M(yd2Var.F ? 6.0f : 0.0f) + (yd2Var.getCurrentBackgroundRight() - yd2Var.getCurrentBackgroundLeft())) - bm.M((yd2Var.R1 ? 10 : 0) + 128);
        if (yd2Var.M4 == null) {
            fd2 fd2Var = new fd2(this, yd2Var, yd2Var.H4);
            yd2Var.M4 = fd2Var;
            fc7 fc7Var = yd2Var.T5;
            TLRPC.Message message = fc7Var.k;
            fd2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && tfc.p(fc7Var), false);
            yd2Var.M4.w(tfc.o(yd2Var.T5), false);
            yd2Var.M4.x(tfc.A(yd2Var.T5), false);
        }
        if (yd2Var.W8 != 0) {
            this.b = bm.V1(nu9.w(21.0f, i, min), yd2Var.i9, 1.0f - yd2Var.getVideoTranscriptionProgress());
            V1 = bm.V1(bm.M(3.0f) + yd2Var.K4, yd2Var.j9 - bm.M(40.0f), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float w = nu9.w(21.0f, i, min);
            fc7 fc7Var2 = yd2Var.T5;
            this.b = bm.V1(w, (fc7Var2 == null || !fc7Var2.Y3()) ? yd2Var.B2() ? Math.min(yd2Var.getPhotoImage().v() + bm.M(8.0f), yd2Var.getCompactRight() - bm.M(32.0f)) : (bm.M(8.0f) + yd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2) : (bm.M(28.0f) * f2) + (yd2Var.getCurrentBackgroundLeft() - bm.M(40.0f)), 1.0f - yd2Var.getVideoTranscriptionProgress());
            float M = (yd2Var.j7 + fe2Var.j0) - bm.M(28 - (yd2Var.J ? 2 : 0));
            wf9 wf9Var = yd2Var.O;
            if (!wf9Var.p) {
                M -= wf9Var.i(fe2Var.L1);
            }
            V1 = bm.V1(bm.M(3.0f) + yd2Var.K4, ((bm.V1(M, (yd2Var.getMediaOffsetY() + (bm.M(44.0f) + yd2Var.mb)) - bm.M(1.7f), yd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f)) - bm.M(12.0f)) - (yd2Var.T5.Y3() ? 0.0f : bm.M(28.0f) * f2), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        fd2 fd2Var2 = yd2Var.M4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int Y12 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int Y13 = bm.Y1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = fd2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            fd2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            fd2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        fd2Var2.F = min2;
        fd2Var2.G = min2 << 1;
        fd2 fd2Var3 = yd2Var.M4;
        if (yd2Var.C2()) {
            f5 = (yd2Var.T5.Y3() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        fd2Var3.B = f5;
        fd2 fd2Var4 = yd2Var.M4;
        int f9 = fp2.f(yd2Var.M1 == 3 ? f4 : yd2Var.getVideoTranscriptionProgress(), p0c.u0(yd2Var.B2() ? p0c.Na : p0c.Tc, yd2Var.ic), p0c.u0(yd2Var.T5.Y3() ? p0c.Dc : p0c.lk, yd2Var.ic));
        p0c.u0(p0c.s6, yd2Var.ic);
        yd2Var.T5.X3();
        float videoTranscriptionProgress = yd2Var.M1 == 3 ? 0.0f : f4 - yd2Var.getVideoTranscriptionProgress();
        cd9 cd9Var = fd2Var4.p;
        cd9 cd9Var2 = fd2Var4.n;
        boolean z = fd2Var4.b != f9;
        fd2Var4.b = f9;
        fd2Var4.c = f9;
        int p = fp2.p(f9, (int) (Color.alpha(f9) * fd2Var4.B));
        fd2Var4.a = p;
        fd2Var4.e = videoTranscriptionProgress;
        fd2Var4.d = p0c.s(p, fp2.p(f9, (int) (Color.alpha(f9) * (p0c.I.o() ? 0.3f : 0.2f))));
        Paint paint = fd2Var4.f;
        if (paint == null) {
            paint = new Paint();
            fd2Var4.f = paint;
        }
        paint.setColor(fd2Var4.a);
        fd2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || fd2Var4.q == null) {
            int M2 = bm.M(f3);
            int i4 = fd2Var4.d;
            tx9 h0 = p0c.h0(M2, M2, M2, M2, 0, i4, i4);
            fd2Var4.q = h0;
            h0.setCallback(fd2Var4.r);
        }
        if (z) {
            cd9Var2.a0 = true;
            cd9Var2.M(fd2Var4.c, "Artboard Outlines");
            cd9Var2.j();
            cd9Var2.F(true);
            cd9Var2.R(0L);
            int alpha = Color.alpha(f9);
            fd2Var4.m = alpha;
            cd9Var2.setAlpha(alpha);
            cd9Var.a0 = true;
            cd9Var.M(fd2Var4.c, "Artboard Outlines");
            cd9Var.j();
            cd9Var.F(true);
            cd9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            fd2Var4.o = alpha2;
            cd9Var.setAlpha(alpha2);
        }
        if (fd2Var4.g == null) {
            Paint paint2 = new Paint(1);
            fd2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            fd2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        fd2Var4.g.setColor(f9);
        yd2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = bm.M(44.0f);
        yd2 yd2Var = this.a;
        canvas.translate(i, yd2Var.getMediaOffsetY() + M + yd2Var.mb + f);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        fc7 fc7Var = yd2Var.T5;
        if (fc7Var.D == 0 || !fc7Var.k.media_unread) {
            return;
        }
        p0c.Q1.setColor(p0c.u0(fc7Var.Y3() ? p0c.nc : p0c.le, yd2Var.ic));
        canvas.drawCircle(bm.M(6.0f) + i + yd2Var.Q4, yd2Var.getMediaOffsetY() + bm.M(51.0f) + yd2Var.mb, bm.M(3.0f), p0c.Q1);
    }

    public final void d(fc7 fc7Var, boolean z) {
        xb7 xb7Var;
        int M;
        ac7 ac7Var;
        yd2 yd2Var = this.a;
        wf9 wf9Var = yd2Var.O;
        boolean z2 = false;
        yd2Var.K9 = (yd2Var.x6 || fc7Var.k.fwd_from == null) ? false : true;
        if ((yd2Var.k6 && !fc7Var.Y3() && (fc7Var.T1() < 0 || fc7Var.T1() == 2666000)) || (((fc7Var.y3() && fc7Var.J4()) || (fc7Var.I3() && fc7Var.k.fwd_from.from_id == null)) && ((xb7Var = yd2Var.L) == null || (xb7Var.l & 4) != 0))) {
            z2 = true;
        }
        yd2Var.A9 = z2;
        int i = 52;
        if (bm.S1()) {
            int S0 = bm.S0();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            M = S0 - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        }
        if (yd2Var.L != null) {
            yd2Var.g7 = M;
        }
        int w0 = yd2Var.w0(M, fc7Var);
        yd2Var.setMessageObjectInternal(fc7Var);
        yd2Var.v0 = bm.M(82.0f) + yd2Var.mb;
        if (bm.M(76.0f) + w0 >= (yd2Var.g7 - yd2Var.S9) - bm.M(12.0f)) {
            yd2Var.v0 = bm.M(14.0f) + yd2Var.v0;
        }
        if (yd2Var.L != null && (ac7Var = yd2Var.K) != null && ac7Var.d.size() > 1) {
            if ((yd2Var.L.l & 4) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
                yd2Var.X1 -= bm.M(6.0f);
            }
            if ((yd2Var.L.l & 8) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
            }
        }
        if (yd2Var.I) {
            yd2Var.mb -= bm.M(1.0f);
        }
        wf9Var.getClass();
        wf9Var.o(M - bm.M(24.0f), 3);
        if (wf9Var.p) {
            return;
        }
        wf9Var.n = bm.M(12.0f) + wf9Var.m;
        yd2Var.j3(fc7Var);
        int i2 = wf9Var.o;
        if (i2 > yd2Var.g7) {
            yd2Var.g7 = i2;
        }
        if (bm.M(24.0f) + wf9Var.r + yd2Var.S9 > yd2Var.g7) {
            wf9Var.n = bm.M(12.0f) + wf9Var.n;
            wf9Var.k -= bm.M(12.0f);
        }
        if (!fc7Var.G0 && fc7Var.z != null) {
            wf9Var.k = bm.M(14.0f) + wf9Var.k;
        }
        yd2Var.v0 += wf9Var.n;
    }

    public final void e(fc7 fc7Var, boolean z) {
        int min;
        yd2 yd2Var = this.a;
        wf9 wf9Var = yd2Var.O;
        boolean z2 = true;
        yd2Var.K9 = !yd2Var.x6;
        if ((!yd2Var.k6 || fc7Var.Y3() || (fc7Var.T1() >= 0 && fc7Var.T1() != 2666000)) && ((!fc7Var.y3() || !fc7Var.J4()) && ((!fc7Var.I3() || fc7Var.k.fwd_from.from_id != null) && (!yd2Var.d7 || fc7Var.Y3() || (!yd2Var.o6 && (!yd2Var.p6 || !yd2Var.b7)))))) {
            z2 = false;
        }
        yd2Var.A9 = z2;
        int i = 52;
        if (bm.S1()) {
            int S0 = bm.S0();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (!z) {
                i = yd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        }
        yd2Var.w0(min, fc7Var);
        yd2Var.setMessageObjectInternal(fc7Var);
        int M = bm.M(70.0f);
        int i2 = yd2Var.mb;
        yd2Var.v0 = M + i2;
        if (yd2Var.I) {
            yd2Var.mb = i2 - bm.M(1.0f);
        }
        wf9Var.getClass();
        wf9Var.o(min - bm.M(fc7Var.Y3() ? 32.0f : 24.0f), 3);
        if (wf9Var.p) {
            return;
        }
        wf9Var.n = wf9Var.m;
        if (TextUtils.isEmpty(fc7Var.z)) {
            wf9Var.n = bm.M(12.0f) + wf9Var.n;
        } else {
            wf9Var.n = bm.M(8.0f) + wf9Var.n;
        }
        int i3 = wf9Var.o;
        if (i3 > yd2Var.g7) {
            yd2Var.g7 = i3;
        }
        int M2 = bm.M(6.0f) + yd2Var.S9;
        if (fc7.k4(fc7Var.k) && !fc7Var.w4()) {
            M2 -= bm.M(3.0f);
        } else if (fc7Var.Y3()) {
            M2 += bm.M(20.5f);
        }
        int extraTimeX = yd2Var.getExtraTimeX() + M2;
        if (!yd2Var.G2() && wf9Var.r + extraTimeX >= yd2Var.g7) {
            wf9Var.n = bm.M(12.0f) + wf9Var.n;
            wf9Var.k -= bm.M(12.0f);
        }
        yd2Var.v0 += wf9Var.n;
    }
}
