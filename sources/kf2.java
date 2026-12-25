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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kf2 {
    public final dg2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public kf2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        qh7 qh7Var;
        dg2 dg2Var = this.a;
        sf2 sf2Var = dg2Var.J4;
        kg2 kg2Var = dg2Var.Hb;
        RadialProgress2 radialProgress2 = dg2Var.T0;
        if (dg2Var.W5.a4()) {
            d7c.I2.setColor(d7c.u0(d7c.ec, dg2Var.pc));
            d7c.J2.setColor(d7c.u0(dg2Var.J2() ? d7c.Xb : d7c.Wb, dg2Var.pc));
            d7c.H2.setColor(d7c.u0(dg2Var.J2() ? d7c.gc : d7c.fc, dg2Var.pc));
            radialProgress2.d = d7c.u0((dg2Var.J2() || dg2Var.V3) ? d7c.cc : d7c.bc, dg2Var.pc);
        } else {
            sr9 sr9Var = dg2Var.w8;
            if (sr9Var == null || !dg2Var.U1) {
                d7c.I2.setColor(d7c.u0(d7c.ce, dg2Var.pc));
                d7c.J2.setColor(d7c.u0(dg2Var.J2() ? d7c.be : d7c.ae, dg2Var.pc));
                d7c.H2.setColor(d7c.u0(dg2Var.J2() ? d7c.ee : d7c.de, dg2Var.pc));
                radialProgress2.d = d7c.u0((dg2Var.J2() || dg2Var.V3) ? d7c.Ud : d7c.Td, dg2Var.pc);
            } else {
                d7c.I2.setColor(sr9Var.h());
                d7c.J2.setColor(d7c.b(d7c.u0(dg2Var.J2() ? d7c.be : d7c.ae, dg2Var.pc), dg2Var.w8.h()));
                d7c.H2.setColor(d7c.b(d7c.u0(dg2Var.J2() ? d7c.ee : d7c.de, dg2Var.pc), dg2Var.w8.h()));
                radialProgress2.d = d7c.b(d7c.u0((dg2Var.J2() || dg2Var.V3) ? d7c.Ud : d7c.Td, dg2Var.pc), dg2Var.w8.h());
                sf2 sf2Var2 = dg2Var.J4;
                int b = d7c.b(d7c.u0(d7c.fe, dg2Var.pc), dg2Var.w8.h());
                int b2 = d7c.b(d7c.u0(d7c.ge, dg2Var.pc), dg2Var.w8.h());
                int i = d7c.ie;
                sf2Var2.f(b, b2, d7c.b(d7c.u0(i, dg2Var.pc), dg2Var.w8.h()), d7c.b(d7c.u0(i, dg2Var.pc), dg2Var.w8.h()), d7c.b(d7c.u0(d7c.he, dg2Var.pc), dg2Var.w8.h()));
            }
        }
        float f3 = kg2Var.x0 ? kg2Var.h0 : 0.0f;
        qg7 qg7Var = dg2Var.J2() ? dg2Var.U6 : dg2Var.T6;
        radialProgress2.i.B = qg7Var;
        radialProgress2.j.B = qg7Var;
        radialProgress2.I = 1.0f;
        if (dg2Var.R1 && (qh7Var = dg2Var.W5) != null && qh7Var.C2() && dg2Var.W5.A4()) {
            if (dg2Var.W5.O0) {
                float f4 = dg2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= dg2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(dg2Var.U4 + f3 + this.e, dg2Var.getMediaOffsetY() + cn.M(13.0f) + dg2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(dg2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                dg2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            dg2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = dg2Var.N4;
            if (kg2Var.x0) {
                f9 += kg2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = dg2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (sf2Var.f - aga.E) + f10 + cn.M(24.0f), cn.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(dg2Var.M4 + f3, f9);
            sf2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = dg2Var.U4 + f3 + this.g;
            float mediaOffsetY = dg2Var.getMediaOffsetY() + cn.M(35.0f) + dg2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = pl4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + dg2Var.U4, dg2Var.getMediaOffsetY() + cn.M(57.0f) + dg2Var.tb);
        dg2Var.R4.draw(canvas);
        canvas.restore();
        if (dg2Var.X3()) {
            if (dg2Var.W5.a4()) {
                drawable = dg2Var.f2(dg2Var.J2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = dg2Var.J2() ? d7c.X3 : d7c.W3;
            }
            int M = ((((int) f) + dg2Var.j7) - cn.M(dg2Var.W5.D == 0 ? 58.0f : 48.0f)) - cn.M(dg2Var.U1 ? 18.0f : 0.0f);
            dg2Var.Y3 = M;
            int M2 = ((int) f2) - cn.M(2.0f);
            dg2Var.Z3 = M2;
            di0.o(M, M2, drawable);
            float f13 = kg2Var.N1;
            if (f13 != 1.0f && kg2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (kg2Var.N1 == 1.0f || !kg2Var.k2) {
                return;
            }
            drawable.setAlpha(v28.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        dg2 dg2Var = this.a;
        kg2 kg2Var = dg2Var.Hb;
        int min = Math.min(dg2Var.j2(i), cn.M(dg2Var.I ? 6.0f : 0.0f) + (dg2Var.getCurrentBackgroundRight() - dg2Var.getCurrentBackgroundLeft())) - cn.M((dg2Var.U1 ? 10 : 0) + 128);
        if (dg2Var.P4 == null) {
            jf2 jf2Var = new jf2(this, dg2Var, dg2Var.K4);
            dg2Var.P4 = jf2Var;
            qh7 qh7Var = dg2Var.W5;
            TLRPC.Message message = qh7Var.k;
            jf2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && jmc.p(qh7Var), false);
            dg2Var.P4.w(jmc.o(dg2Var.W5), false);
            dg2Var.P4.x(jmc.A(dg2Var.W5), false);
        }
        if (dg2Var.Z8 != 0) {
            this.b = cn.V1(hd9.v(21.0f, i, min), dg2Var.l9, 1.0f - dg2Var.getVideoTranscriptionProgress());
            V1 = cn.V1(cn.M(3.0f) + dg2Var.N4, dg2Var.m9 - cn.M(40.0f), 1.0f - dg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = hd9.v(21.0f, i, min);
            qh7 qh7Var2 = dg2Var.W5;
            this.b = cn.V1(v, (qh7Var2 == null || !qh7Var2.a4()) ? dg2Var.B2() ? Math.min(dg2Var.getPhotoImage().v() + cn.M(8.0f), dg2Var.getCompactRight() - cn.M(32.0f)) : (cn.M(8.0f) + dg2Var.getCurrentBackgroundRight()) - (cn.M(40.0f) * f2) : (cn.M(28.0f) * f2) + (dg2Var.getCurrentBackgroundLeft() - cn.M(40.0f)), 1.0f - dg2Var.getVideoTranscriptionProgress());
            float M = (dg2Var.m7 + kg2Var.j0) - cn.M(28 - (dg2Var.M ? 2 : 0));
            ql9 ql9Var = dg2Var.R;
            if (!ql9Var.p) {
                M -= ql9Var.i(kg2Var.N1);
            }
            V1 = cn.V1(cn.M(3.0f) + dg2Var.N4, ((cn.V1(M, (dg2Var.getMediaOffsetY() + (cn.M(44.0f) + dg2Var.tb)) - cn.M(1.7f), dg2Var.getVideoTranscriptionProgress()) + cn.M(1.7f)) - cn.M(12.0f)) - (dg2Var.W5.a4() ? 0.0f : cn.M(28.0f) * f2), 1.0f - dg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        jf2 jf2Var2 = dg2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(30.0f), cn.M(32.0f));
        int Y12 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(24.0f), cn.M(32.0f));
        int Y13 = cn.Y1(1.0f - dg2Var.getVideoTranscriptionProgress(), cn.M(8.0f), cn.M(16.0f));
        Rect rect = jf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            jf2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            jf2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        jf2Var2.F = min2;
        jf2Var2.G = min2 << 1;
        jf2 jf2Var3 = dg2Var.P4;
        if (dg2Var.C2()) {
            f5 = (dg2Var.W5.a4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        jf2Var3.B = f5;
        jf2 jf2Var4 = dg2Var.P4;
        int f9 = mr2.f(dg2Var.P1 == 3 ? f4 : dg2Var.getVideoTranscriptionProgress(), d7c.u0(dg2Var.B2() ? d7c.Na : d7c.Tc, dg2Var.pc), d7c.u0(dg2Var.W5.a4() ? d7c.Dc : d7c.lk, dg2Var.pc));
        d7c.u0(d7c.s6, dg2Var.pc);
        dg2Var.W5.Z3();
        float videoTranscriptionProgress = dg2Var.P1 == 3 ? 0.0f : f4 - dg2Var.getVideoTranscriptionProgress();
        vi9 vi9Var = jf2Var4.p;
        vi9 vi9Var2 = jf2Var4.n;
        boolean z = jf2Var4.b != f9;
        jf2Var4.b = f9;
        jf2Var4.c = f9;
        int p = mr2.p(f9, (int) (Color.alpha(f9) * jf2Var4.B));
        jf2Var4.a = p;
        jf2Var4.e = videoTranscriptionProgress;
        jf2Var4.d = d7c.s(p, mr2.p(f9, (int) (Color.alpha(f9) * (d7c.I.o() ? 0.3f : 0.2f))));
        Paint paint = jf2Var4.f;
        if (paint == null) {
            paint = new Paint();
            jf2Var4.f = paint;
        }
        paint.setColor(jf2Var4.a);
        jf2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || jf2Var4.q == null) {
            int M2 = cn.M(f3);
            int i4 = jf2Var4.d;
            k3a h0 = d7c.h0(M2, M2, M2, M2, 0, i4, i4);
            jf2Var4.q = h0;
            h0.setCallback(jf2Var4.r);
        }
        if (z) {
            vi9Var2.d0 = true;
            vi9Var2.M(jf2Var4.c, "Artboard Outlines");
            vi9Var2.j();
            vi9Var2.F(true);
            vi9Var2.R(0L);
            int alpha = Color.alpha(f9);
            jf2Var4.m = alpha;
            vi9Var2.setAlpha(alpha);
            vi9Var.d0 = true;
            vi9Var.M(jf2Var4.c, "Artboard Outlines");
            vi9Var.j();
            vi9Var.F(true);
            vi9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            jf2Var4.o = alpha2;
            vi9Var.setAlpha(alpha2);
        }
        if (jf2Var4.g == null) {
            Paint paint2 = new Paint(1);
            jf2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            jf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        jf2Var4.g.setColor(f9);
        dg2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = cn.M(44.0f);
        dg2 dg2Var = this.a;
        canvas.translate(i, dg2Var.getMediaOffsetY() + M + dg2Var.tb + f);
        dg2Var.R4.draw(canvas);
        canvas.restore();
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var.D == 0 || !qh7Var.k.media_unread) {
            return;
        }
        d7c.Q1.setColor(d7c.u0(qh7Var.a4() ? d7c.nc : d7c.le, dg2Var.pc));
        canvas.drawCircle(cn.M(6.0f) + i + dg2Var.T4, dg2Var.getMediaOffsetY() + cn.M(51.0f) + dg2Var.tb, cn.M(3.0f), d7c.Q1);
    }

    public final void d(qh7 qh7Var, boolean z) {
        ih7 ih7Var;
        int M;
        lh7 lh7Var;
        dg2 dg2Var = this.a;
        ql9 ql9Var = dg2Var.R;
        boolean z2 = false;
        dg2Var.N9 = (dg2Var.A6 || qh7Var.k.fwd_from == null) ? false : true;
        if ((dg2Var.n6 && !qh7Var.a4() && (qh7Var.W1() < 0 || qh7Var.W1() == 2666000)) || (((qh7Var.A3() && qh7Var.L4()) || (qh7Var.K3() && qh7Var.k.fwd_from.from_id == null)) && ((ih7Var = dg2Var.O) == null || (ih7Var.l & 4) != 0))) {
            z2 = true;
        }
        dg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            M = S0 - cn.M(i + 50);
            dg2Var.j7 = Math.min(cn.M(270.0f), M);
        } else {
            int parentWidth = dg2Var.getParentWidth();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - cn.M(i + 50);
            dg2Var.j7 = Math.min(cn.M(270.0f), M);
        }
        if (dg2Var.O != null) {
            dg2Var.j7 = M;
        }
        int w0 = dg2Var.w0(M, qh7Var);
        dg2Var.setMessageObjectInternal(qh7Var);
        dg2Var.y0 = cn.M(82.0f) + dg2Var.tb;
        if (cn.M(76.0f) + w0 >= (dg2Var.j7 - dg2Var.V9) - cn.M(12.0f)) {
            dg2Var.y0 = cn.M(14.0f) + dg2Var.y0;
        }
        if (dg2Var.O != null && (lh7Var = dg2Var.N) != null && lh7Var.d.size() > 1) {
            if ((dg2Var.O.l & 4) == 0) {
                dg2Var.y0 -= cn.M(6.0f);
                dg2Var.a2 -= cn.M(6.0f);
            }
            if ((dg2Var.O.l & 8) == 0) {
                dg2Var.y0 -= cn.M(6.0f);
            }
        }
        if (dg2Var.L) {
            dg2Var.tb -= cn.M(1.0f);
        }
        ql9Var.getClass();
        ql9Var.o(M - cn.M(24.0f), 3);
        if (ql9Var.p) {
            return;
        }
        ql9Var.n = cn.M(12.0f) + ql9Var.m;
        dg2Var.k3(qh7Var);
        int i2 = ql9Var.o;
        if (i2 > dg2Var.j7) {
            dg2Var.j7 = i2;
        }
        if (cn.M(24.0f) + ql9Var.r + dg2Var.V9 > dg2Var.j7) {
            ql9Var.n = cn.M(12.0f) + ql9Var.n;
            ql9Var.k -= cn.M(12.0f);
        }
        if (!qh7Var.G0 && qh7Var.z != null) {
            ql9Var.k = cn.M(14.0f) + ql9Var.k;
        }
        dg2Var.y0 += ql9Var.n;
    }

    public final void e(qh7 qh7Var, boolean z) {
        int min;
        dg2 dg2Var = this.a;
        ql9 ql9Var = dg2Var.R;
        boolean z2 = true;
        dg2Var.N9 = !dg2Var.A6;
        if ((!dg2Var.n6 || qh7Var.a4() || (qh7Var.W1() >= 0 && qh7Var.W1() != 2666000)) && ((!qh7Var.A3() || !qh7Var.L4()) && ((!qh7Var.K3() || qh7Var.k.fwd_from.from_id != null) && (!dg2Var.g7 || qh7Var.a4() || (!dg2Var.r6 && (!dg2Var.s6 || !dg2Var.e7)))))) {
            z2 = false;
        }
        dg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - cn.M(i + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        } else {
            int parentWidth = dg2Var.getParentWidth();
            if (dg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = dg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - cn.M(i + 50), cn.M(270.0f));
            dg2Var.j7 = min;
        }
        dg2Var.w0(min, qh7Var);
        dg2Var.setMessageObjectInternal(qh7Var);
        int M = cn.M(70.0f);
        int i2 = dg2Var.tb;
        dg2Var.y0 = M + i2;
        if (dg2Var.L) {
            dg2Var.tb = i2 - cn.M(1.0f);
        }
        ql9Var.getClass();
        ql9Var.o(min - cn.M(qh7Var.a4() ? 32.0f : 24.0f), 3);
        if (ql9Var.p) {
            return;
        }
        ql9Var.n = ql9Var.m;
        if (TextUtils.isEmpty(qh7Var.z)) {
            ql9Var.n = cn.M(12.0f) + ql9Var.n;
        } else {
            ql9Var.n = cn.M(8.0f) + ql9Var.n;
        }
        int i3 = ql9Var.o;
        if (i3 > dg2Var.j7) {
            dg2Var.j7 = i3;
        }
        int M2 = cn.M(6.0f) + dg2Var.V9;
        if (qh7.m4(qh7Var.k) && !qh7Var.y4()) {
            M2 -= cn.M(3.0f);
        } else if (qh7Var.a4()) {
            M2 += cn.M(20.5f);
        }
        int extraTimeX = dg2Var.getExtraTimeX() + M2;
        if (!dg2Var.G2() && ql9Var.r + extraTimeX >= dg2Var.j7) {
            ql9Var.n = cn.M(12.0f) + ql9Var.n;
            ql9Var.k -= cn.M(12.0f);
        }
        dg2Var.y0 += ql9Var.n;
    }
}
