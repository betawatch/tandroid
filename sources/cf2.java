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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cf2 {
    public final vf2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public cf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        hh7 hh7Var;
        vf2 vf2Var = this.a;
        kf2 kf2Var = vf2Var.J4;
        cg2 cg2Var = vf2Var.Hb;
        RadialProgress2 radialProgress2 = vf2Var.T0;
        if (vf2Var.W5.a4()) {
            fqd.I2.setColor(fqd.u0(fqd.ec, vf2Var.pc));
            fqd.J2.setColor(fqd.u0(vf2Var.K2() ? fqd.Xb : fqd.Wb, vf2Var.pc));
            fqd.H2.setColor(fqd.u0(vf2Var.K2() ? fqd.gc : fqd.fc, vf2Var.pc));
            radialProgress2.d = fqd.u0((vf2Var.K2() || vf2Var.V3) ? fqd.cc : fqd.bc, vf2Var.pc);
        } else {
            nr9 nr9Var = vf2Var.w8;
            if (nr9Var == null || !vf2Var.U1) {
                fqd.I2.setColor(fqd.u0(fqd.ce, vf2Var.pc));
                fqd.J2.setColor(fqd.u0(vf2Var.K2() ? fqd.be : fqd.ae, vf2Var.pc));
                fqd.H2.setColor(fqd.u0(vf2Var.K2() ? fqd.ee : fqd.de, vf2Var.pc));
                radialProgress2.d = fqd.u0((vf2Var.K2() || vf2Var.V3) ? fqd.Ud : fqd.Td, vf2Var.pc);
            } else {
                fqd.I2.setColor(nr9Var.h());
                fqd.J2.setColor(fqd.b(fqd.u0(vf2Var.K2() ? fqd.be : fqd.ae, vf2Var.pc), vf2Var.w8.h()));
                fqd.H2.setColor(fqd.b(fqd.u0(vf2Var.K2() ? fqd.ee : fqd.de, vf2Var.pc), vf2Var.w8.h()));
                radialProgress2.d = fqd.b(fqd.u0((vf2Var.K2() || vf2Var.V3) ? fqd.Ud : fqd.Td, vf2Var.pc), vf2Var.w8.h());
                kf2 kf2Var2 = vf2Var.J4;
                int b = fqd.b(fqd.u0(fqd.fe, vf2Var.pc), vf2Var.w8.h());
                int b2 = fqd.b(fqd.u0(fqd.ge, vf2Var.pc), vf2Var.w8.h());
                int i = fqd.ie;
                kf2Var2.f(b, b2, fqd.b(fqd.u0(i, vf2Var.pc), vf2Var.w8.h()), fqd.b(fqd.u0(i, vf2Var.pc), vf2Var.w8.h()), fqd.b(fqd.u0(fqd.he, vf2Var.pc), vf2Var.w8.h()));
            }
        }
        float f3 = cg2Var.x0 ? cg2Var.h0 : 0.0f;
        hg7 hg7Var = vf2Var.K2() ? vf2Var.U6 : vf2Var.T6;
        radialProgress2.i.B = hg7Var;
        radialProgress2.j.B = hg7Var;
        radialProgress2.I = 1.0f;
        if (vf2Var.R1 && (hh7Var = vf2Var.W5) != null && hh7Var.C2() && vf2Var.W5.A4()) {
            if (vf2Var.W5.O0) {
                float f4 = vf2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= vf2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(vf2Var.U4 + f3 + this.e, vf2Var.getMediaOffsetY() + an.M(13.0f) + vf2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(vf2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                vf2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            vf2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = vf2Var.N4;
            if (cg2Var.x0) {
                f9 += cg2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = vf2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (kf2Var.f - tfa.E) + f10 + an.M(24.0f), an.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(vf2Var.M4 + f3, f9);
            kf2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = vf2Var.U4 + f3 + this.g;
            float mediaOffsetY = vf2Var.getMediaOffsetY() + an.M(35.0f) + vf2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = jl4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + vf2Var.U4, vf2Var.getMediaOffsetY() + an.M(57.0f) + vf2Var.tb);
        vf2Var.R4.draw(canvas);
        canvas.restore();
        if (vf2Var.Y3()) {
            if (vf2Var.W5.a4()) {
                drawable = vf2Var.g2(vf2Var.K2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = vf2Var.K2() ? fqd.X3 : fqd.W3;
            }
            int M = ((((int) f) + vf2Var.j7) - an.M(vf2Var.W5.D == 0 ? 58.0f : 48.0f)) - an.M(vf2Var.U1 ? 18.0f : 0.0f);
            vf2Var.Y3 = M;
            int M2 = ((int) f2) - an.M(2.0f);
            vf2Var.Z3 = M2;
            ai0.o(M, M2, drawable);
            float f13 = cg2Var.N1;
            if (f13 != 1.0f && cg2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (cg2Var.N1 == 1.0f || !cg2Var.k2) {
                return;
            }
            drawable.setAlpha(q28.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        vf2 vf2Var = this.a;
        cg2 cg2Var = vf2Var.Hb;
        int min = Math.min(vf2Var.k2(i), an.M(vf2Var.I ? 6.0f : 0.0f) + (vf2Var.getCurrentBackgroundRight() - vf2Var.getCurrentBackgroundLeft())) - an.M((vf2Var.U1 ? 10 : 0) + 128);
        if (vf2Var.P4 == null) {
            bf2 bf2Var = new bf2(this, vf2Var, vf2Var.K4);
            vf2Var.P4 = bf2Var;
            hh7 hh7Var = vf2Var.W5;
            TLRPC.Message message = hh7Var.k;
            bf2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && j5e.p(hh7Var), false);
            vf2Var.P4.w(j5e.o(vf2Var.W5), false);
            vf2Var.P4.x(j5e.A(vf2Var.W5), false);
        }
        if (vf2Var.Z8 != 0) {
            this.b = an.V1(dd9.v(21.0f, i, min), vf2Var.l9, 1.0f - vf2Var.getVideoTranscriptionProgress());
            V1 = an.V1(an.M(3.0f) + vf2Var.N4, vf2Var.m9 - an.M(40.0f), 1.0f - vf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = dd9.v(21.0f, i, min);
            hh7 hh7Var2 = vf2Var.W5;
            this.b = an.V1(v, (hh7Var2 == null || !hh7Var2.a4()) ? vf2Var.C2() ? Math.min(vf2Var.getPhotoImage().v() + an.M(8.0f), vf2Var.getCompactRight() - an.M(32.0f)) : (an.M(8.0f) + vf2Var.getCurrentBackgroundRight()) - (an.M(40.0f) * f2) : (an.M(28.0f) * f2) + (vf2Var.getCurrentBackgroundLeft() - an.M(40.0f)), 1.0f - vf2Var.getVideoTranscriptionProgress());
            float M = (vf2Var.m7 + cg2Var.j0) - an.M(28 - (vf2Var.M ? 2 : 0));
            ll9 ll9Var = vf2Var.R;
            if (!ll9Var.p) {
                M -= ll9Var.i(cg2Var.N1);
            }
            V1 = an.V1(an.M(3.0f) + vf2Var.N4, ((an.V1(M, (vf2Var.getMediaOffsetY() + (an.M(44.0f) + vf2Var.tb)) - an.M(1.7f), vf2Var.getVideoTranscriptionProgress()) + an.M(1.7f)) - an.M(12.0f)) - (vf2Var.W5.a4() ? 0.0f : an.M(28.0f) * f2), 1.0f - vf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        bf2 bf2Var2 = vf2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = an.Y1(1.0f - vf2Var.getVideoTranscriptionProgress(), an.M(30.0f), an.M(32.0f));
        int Y12 = an.Y1(1.0f - vf2Var.getVideoTranscriptionProgress(), an.M(24.0f), an.M(32.0f));
        int Y13 = an.Y1(1.0f - vf2Var.getVideoTranscriptionProgress(), an.M(8.0f), an.M(16.0f));
        Rect rect = bf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            bf2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            bf2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        bf2Var2.F = min2;
        bf2Var2.G = min2 << 1;
        bf2 bf2Var3 = vf2Var.P4;
        if (vf2Var.D2()) {
            f5 = (vf2Var.W5.a4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        bf2Var3.B = f5;
        bf2 bf2Var4 = vf2Var.P4;
        int f9 = fr2.f(vf2Var.P1 == 3 ? f4 : vf2Var.getVideoTranscriptionProgress(), fqd.u0(vf2Var.C2() ? fqd.Na : fqd.Tc, vf2Var.pc), fqd.u0(vf2Var.W5.a4() ? fqd.Dc : fqd.lk, vf2Var.pc));
        fqd.u0(fqd.s6, vf2Var.pc);
        vf2Var.W5.Z3();
        float videoTranscriptionProgress = vf2Var.P1 == 3 ? 0.0f : f4 - vf2Var.getVideoTranscriptionProgress();
        qi9 qi9Var = bf2Var4.p;
        qi9 qi9Var2 = bf2Var4.n;
        boolean z = bf2Var4.b != f9;
        bf2Var4.b = f9;
        bf2Var4.c = f9;
        int p = fr2.p(f9, (int) (Color.alpha(f9) * bf2Var4.B));
        bf2Var4.a = p;
        bf2Var4.e = videoTranscriptionProgress;
        bf2Var4.d = fqd.s(p, fr2.p(f9, (int) (Color.alpha(f9) * (fqd.I.o() ? 0.3f : 0.2f))));
        Paint paint = bf2Var4.f;
        if (paint == null) {
            paint = new Paint();
            bf2Var4.f = paint;
        }
        paint.setColor(bf2Var4.a);
        bf2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || bf2Var4.q == null) {
            int M2 = an.M(f3);
            int i4 = bf2Var4.d;
            f3a h0 = fqd.h0(M2, M2, M2, M2, 0, i4, i4);
            bf2Var4.q = h0;
            h0.setCallback(bf2Var4.r);
        }
        if (z) {
            qi9Var2.d0 = true;
            qi9Var2.M(bf2Var4.c, "Artboard Outlines");
            qi9Var2.j();
            qi9Var2.F(true);
            qi9Var2.R(0L);
            int alpha = Color.alpha(f9);
            bf2Var4.m = alpha;
            qi9Var2.setAlpha(alpha);
            qi9Var.d0 = true;
            qi9Var.M(bf2Var4.c, "Artboard Outlines");
            qi9Var.j();
            qi9Var.F(true);
            qi9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            bf2Var4.o = alpha2;
            qi9Var.setAlpha(alpha2);
        }
        if (bf2Var4.g == null) {
            Paint paint2 = new Paint(1);
            bf2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            bf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        bf2Var4.g.setColor(f9);
        vf2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = an.M(44.0f);
        vf2 vf2Var = this.a;
        canvas.translate(i, vf2Var.getMediaOffsetY() + M + vf2Var.tb + f);
        vf2Var.R4.draw(canvas);
        canvas.restore();
        hh7 hh7Var = vf2Var.W5;
        if (hh7Var.D == 0 || !hh7Var.k.media_unread) {
            return;
        }
        fqd.Q1.setColor(fqd.u0(hh7Var.a4() ? fqd.nc : fqd.le, vf2Var.pc));
        canvas.drawCircle(an.M(6.0f) + i + vf2Var.T4, vf2Var.getMediaOffsetY() + an.M(51.0f) + vf2Var.tb, an.M(3.0f), fqd.Q1);
    }

    public final void d(hh7 hh7Var, boolean z) {
        zg7 zg7Var;
        int M;
        ch7 ch7Var;
        vf2 vf2Var = this.a;
        ll9 ll9Var = vf2Var.R;
        boolean z2 = false;
        vf2Var.N9 = (vf2Var.A6 || hh7Var.k.fwd_from == null) ? false : true;
        if ((vf2Var.n6 && !hh7Var.a4() && (hh7Var.W1() < 0 || hh7Var.W1() == 2666000)) || (((hh7Var.A3() && hh7Var.L4()) || (hh7Var.K3() && hh7Var.k.fwd_from.from_id == null)) && ((zg7Var = vf2Var.O) == null || (zg7Var.l & 4) != 0))) {
            z2 = true;
        }
        vf2Var.D9 = z2;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (vf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = vf2Var.getCompactAvatarColumnDp();
            }
            M = S0 - an.M(i + 50);
            vf2Var.j7 = Math.min(an.M(270.0f), M);
        } else {
            int parentWidth = vf2Var.getParentWidth();
            if (vf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = vf2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - an.M(i + 50);
            vf2Var.j7 = Math.min(an.M(270.0f), M);
        }
        if (vf2Var.O != null) {
            vf2Var.j7 = M;
        }
        int w0 = vf2Var.w0(M, hh7Var);
        vf2Var.setMessageObjectInternal(hh7Var);
        vf2Var.y0 = an.M(82.0f) + vf2Var.tb;
        if (an.M(76.0f) + w0 >= (vf2Var.j7 - vf2Var.V9) - an.M(12.0f)) {
            vf2Var.y0 = an.M(14.0f) + vf2Var.y0;
        }
        if (vf2Var.O != null && (ch7Var = vf2Var.N) != null && ch7Var.d.size() > 1) {
            if ((vf2Var.O.l & 4) == 0) {
                vf2Var.y0 -= an.M(6.0f);
                vf2Var.a2 -= an.M(6.0f);
            }
            if ((vf2Var.O.l & 8) == 0) {
                vf2Var.y0 -= an.M(6.0f);
            }
        }
        if (vf2Var.L) {
            vf2Var.tb -= an.M(1.0f);
        }
        ll9Var.getClass();
        ll9Var.o(M - an.M(24.0f), 3);
        if (ll9Var.p) {
            return;
        }
        ll9Var.n = an.M(12.0f) + ll9Var.m;
        vf2Var.l3(hh7Var);
        int i2 = ll9Var.o;
        if (i2 > vf2Var.j7) {
            vf2Var.j7 = i2;
        }
        if (an.M(24.0f) + ll9Var.r + vf2Var.V9 > vf2Var.j7) {
            ll9Var.n = an.M(12.0f) + ll9Var.n;
            ll9Var.k -= an.M(12.0f);
        }
        if (!hh7Var.G0 && hh7Var.z != null) {
            ll9Var.k = an.M(14.0f) + ll9Var.k;
        }
        vf2Var.y0 += ll9Var.n;
    }

    public final void e(hh7 hh7Var, boolean z) {
        int min;
        vf2 vf2Var = this.a;
        ll9 ll9Var = vf2Var.R;
        boolean z2 = true;
        vf2Var.N9 = !vf2Var.A6;
        if ((!vf2Var.n6 || hh7Var.a4() || (hh7Var.W1() >= 0 && hh7Var.W1() != 2666000)) && ((!hh7Var.A3() || !hh7Var.L4()) && ((!hh7Var.K3() || hh7Var.k.fwd_from.from_id != null) && (!vf2Var.g7 || hh7Var.a4() || (!vf2Var.r6 && (!vf2Var.s6 || !vf2Var.e7)))))) {
            z2 = false;
        }
        vf2Var.D9 = z2;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (vf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = vf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - an.M(i + 50), an.M(270.0f));
            vf2Var.j7 = min;
        } else {
            int parentWidth = vf2Var.getParentWidth();
            if (vf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = vf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - an.M(i + 50), an.M(270.0f));
            vf2Var.j7 = min;
        }
        vf2Var.w0(min, hh7Var);
        vf2Var.setMessageObjectInternal(hh7Var);
        int M = an.M(70.0f);
        int i2 = vf2Var.tb;
        vf2Var.y0 = M + i2;
        if (vf2Var.L) {
            vf2Var.tb = i2 - an.M(1.0f);
        }
        ll9Var.getClass();
        ll9Var.o(min - an.M(hh7Var.a4() ? 32.0f : 24.0f), 3);
        if (ll9Var.p) {
            return;
        }
        ll9Var.n = ll9Var.m;
        if (TextUtils.isEmpty(hh7Var.z)) {
            ll9Var.n = an.M(12.0f) + ll9Var.n;
        } else {
            ll9Var.n = an.M(8.0f) + ll9Var.n;
        }
        int i3 = ll9Var.o;
        if (i3 > vf2Var.j7) {
            vf2Var.j7 = i3;
        }
        int M2 = an.M(6.0f) + vf2Var.V9;
        if (hh7.m4(hh7Var.k) && !hh7Var.y4()) {
            M2 -= an.M(3.0f);
        } else if (hh7Var.a4()) {
            M2 += an.M(20.5f);
        }
        int extraTimeX = vf2Var.getExtraTimeX() + M2;
        if (!vf2Var.H2() && ll9Var.r + extraTimeX >= vf2Var.j7) {
            ll9Var.n = an.M(12.0f) + ll9Var.n;
            ll9Var.k -= an.M(12.0f);
        }
        vf2Var.y0 += ll9Var.n;
    }
}
