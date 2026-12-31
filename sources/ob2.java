// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ob2 {
    public final hc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ob2(hc2 hc2Var) {
        this.a = hc2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        z77 z77Var;
        hc2 hc2Var = this.a;
        wb2 wb2Var = hc2Var.J4;
        nc2 nc2Var = hc2Var.Vb;
        RadialProgress2 radialProgress2 = hc2Var.T0;
        if (hc2Var.W5.c4()) {
            ave.I2.setColor(ave.u0(ave.ec, hc2Var.Dc));
            ave.J2.setColor(ave.u0(hc2Var.M2() ? ave.Xb : ave.Wb, hc2Var.Dc));
            ave.H2.setColor(ave.u0(hc2Var.M2() ? ave.gc : ave.fc, hc2Var.Dc));
            radialProgress2.d = ave.u0((hc2Var.M2() || hc2Var.V3) ? ave.cc : ave.bc, hc2Var.Dc);
        } else {
            pf9 pf9Var = hc2Var.w8;
            if (pf9Var == null || !hc2Var.U1) {
                ave.I2.setColor(ave.u0(ave.ce, hc2Var.Dc));
                ave.J2.setColor(ave.u0(hc2Var.M2() ? ave.be : ave.ae, hc2Var.Dc));
                ave.H2.setColor(ave.u0(hc2Var.M2() ? ave.ee : ave.de, hc2Var.Dc));
                radialProgress2.d = ave.u0((hc2Var.M2() || hc2Var.V3) ? ave.Ud : ave.Td, hc2Var.Dc);
            } else {
                ave.I2.setColor(pf9Var.h());
                ave.J2.setColor(ave.b(ave.u0(hc2Var.M2() ? ave.be : ave.ae, hc2Var.Dc), hc2Var.w8.h()));
                ave.H2.setColor(ave.b(ave.u0(hc2Var.M2() ? ave.ee : ave.de, hc2Var.Dc), hc2Var.w8.h()));
                radialProgress2.d = ave.b(ave.u0((hc2Var.M2() || hc2Var.V3) ? ave.Ud : ave.Td, hc2Var.Dc), hc2Var.w8.h());
                wb2 wb2Var2 = hc2Var.J4;
                int b = ave.b(ave.u0(ave.fe, hc2Var.Dc), hc2Var.w8.h());
                int b2 = ave.b(ave.u0(ave.ge, hc2Var.Dc), hc2Var.w8.h());
                int i = ave.ie;
                wb2Var2.f(b, b2, ave.b(ave.u0(i, hc2Var.Dc), hc2Var.w8.h()), ave.b(ave.u0(i, hc2Var.Dc), hc2Var.w8.h()), ave.b(ave.u0(ave.he, hc2Var.Dc), hc2Var.w8.h()));
            }
        }
        float f3 = nc2Var.x0 ? nc2Var.h0 : 0.0f;
        c77 c77Var = hc2Var.M2() ? hc2Var.U6 : hc2Var.T6;
        radialProgress2.i.B = c77Var;
        radialProgress2.j.B = c77Var;
        radialProgress2.I = 1.0f;
        if (hc2Var.R1 && (z77Var = hc2Var.W5) != null && z77Var.E2() && hc2Var.W5.C4()) {
            if (hc2Var.W5.O0) {
                float f4 = hc2Var.ya;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= hc2Var.ya;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(hc2Var.U4 + f3 + this.e, hc2Var.getMediaOffsetY() + pm.M(13.0f) + hc2Var.Gb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(hc2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                hc2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            hc2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = hc2Var.N4;
            if (nc2Var.x0) {
                f9 += nc2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = hc2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (wb2Var.f - r2a.E) + f10 + pm.M(24.0f), pm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(hc2Var.M4 + f3, f9);
            wb2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = hc2Var.U4 + f3 + this.g;
            float mediaOffsetY = hc2Var.getMediaOffsetY() + pm.M(35.0f) + hc2Var.Gb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = of4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + hc2Var.U4, hc2Var.getMediaOffsetY() + pm.M(57.0f) + hc2Var.Gb);
        hc2Var.R4.draw(canvas);
        canvas.restore();
        if (hc2Var.b4()) {
            if (hc2Var.W5.c4()) {
                drawable = hc2Var.i2(hc2Var.M2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = hc2Var.M2() ? ave.X3 : ave.W3;
            }
            int M = ((((int) f) + hc2Var.j7) - pm.M(hc2Var.W5.D == 0 ? 58.0f : 48.0f)) - pm.M(hc2Var.U1 ? 18.0f : 0.0f);
            hc2Var.Y3 = M;
            int M2 = ((int) f2) - pm.M(2.0f);
            hc2Var.Z3 = M2;
            bh0.q(M, M2, drawable);
            float f13 = nc2Var.N1;
            if (f13 != 1.0f && nc2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (nc2Var.N1 == 1.0f || !nc2Var.k2) {
                return;
            }
            drawable.setAlpha(ws7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        hc2 hc2Var = this.a;
        nc2 nc2Var = hc2Var.Vb;
        int min = Math.min(hc2Var.m2(i), pm.M(hc2Var.I ? 6.0f : 0.0f) + (hc2Var.getCurrentBackgroundRight() - hc2Var.getCurrentBackgroundLeft())) - pm.M((hc2Var.U1 ? 10 : 0) + 128);
        if (hc2Var.P4 == null) {
            nb2 nb2Var = new nb2(this, hc2Var, hc2Var.K4);
            hc2Var.P4 = nb2Var;
            z77 z77Var = hc2Var.W5;
            fac facVar = z77Var.k;
            nb2Var.y(facVar != null && facVar.voiceTranscriptionOpen && facVar.voiceTranscriptionFinal && k9f.p(z77Var), false);
            hc2Var.P4.w(k9f.o(hc2Var.W5), false);
            hc2Var.P4.x(k9f.A(hc2Var.W5), false);
        }
        if (hc2Var.m9 != 0) {
            this.b = pm.V1(dd8.v(21.0f, i, min), hc2Var.y9, 1.0f - hc2Var.getVideoTranscriptionProgress());
            V1 = pm.V1(pm.M(3.0f) + hc2Var.N4, hc2Var.z9 - pm.M(40.0f), 1.0f - hc2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = dd8.v(21.0f, i, min);
            z77 z77Var2 = hc2Var.W5;
            this.b = pm.V1(v, (z77Var2 == null || !z77Var2.c4()) ? hc2Var.E2() ? Math.min(hc2Var.getPhotoImage().v() + pm.M(8.0f), hc2Var.getCompactRight() - pm.M(32.0f)) : (pm.M(8.0f) + hc2Var.getCurrentBackgroundRight()) - (pm.M(40.0f) * f2) : (pm.M(28.0f) * f2) + (hc2Var.getCurrentBackgroundLeft() - pm.M(40.0f)), 1.0f - hc2Var.getVideoTranscriptionProgress());
            float M = (hc2Var.m7 + nc2Var.j0) - pm.M(28 - (hc2Var.M ? 2 : 0));
            q99 q99Var = hc2Var.R;
            if (!q99Var.p) {
                M -= q99Var.i(nc2Var.N1);
            }
            V1 = pm.V1(pm.M(3.0f) + hc2Var.N4, ((pm.V1(M, (hc2Var.getMediaOffsetY() + (pm.M(44.0f) + hc2Var.Gb)) - pm.M(1.7f), hc2Var.getVideoTranscriptionProgress()) + pm.M(1.7f)) - pm.M(12.0f)) - (hc2Var.W5.c4() ? 0.0f : pm.M(28.0f) * f2), 1.0f - hc2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        nb2 nb2Var2 = hc2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(30.0f), pm.M(32.0f));
        int Y12 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(24.0f), pm.M(32.0f));
        int Y13 = pm.Y1(1.0f - hc2Var.getVideoTranscriptionProgress(), pm.M(8.0f), pm.M(16.0f));
        Rect rect = nb2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            nb2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            nb2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        nb2Var2.F = min2;
        nb2Var2.G = min2 << 1;
        nb2 nb2Var3 = hc2Var.P4;
        if (hc2Var.F2()) {
            f5 = (hc2Var.W5.c4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        nb2Var3.B = f5;
        nb2 nb2Var4 = hc2Var.P4;
        int f9 = en2.f(hc2Var.P1 == 3 ? f4 : hc2Var.getVideoTranscriptionProgress(), ave.u0(hc2Var.E2() ? ave.Na : ave.Tc, hc2Var.Dc), ave.u0(hc2Var.W5.c4() ? ave.Dc : ave.lk, hc2Var.Dc));
        ave.u0(ave.s6, hc2Var.Dc);
        hc2Var.W5.b4();
        float videoTranscriptionProgress = hc2Var.P1 == 3 ? 0.0f : f4 - hc2Var.getVideoTranscriptionProgress();
        a79 a79Var = nb2Var4.p;
        a79 a79Var2 = nb2Var4.n;
        boolean z = nb2Var4.b != f9;
        nb2Var4.b = f9;
        nb2Var4.c = f9;
        int p = en2.p(f9, (int) (Color.alpha(f9) * nb2Var4.B));
        nb2Var4.a = p;
        nb2Var4.e = videoTranscriptionProgress;
        nb2Var4.d = ave.s(p, en2.p(f9, (int) (Color.alpha(f9) * (ave.I.o() ? 0.3f : 0.2f))));
        Paint paint = nb2Var4.f;
        if (paint == null) {
            paint = new Paint();
            nb2Var4.f = paint;
        }
        paint.setColor(nb2Var4.a);
        nb2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || nb2Var4.q == null) {
            int M2 = pm.M(f3);
            int i4 = nb2Var4.d;
            rq9 h0 = ave.h0(M2, M2, M2, M2, 0, i4, i4);
            nb2Var4.q = h0;
            h0.setCallback(nb2Var4.r);
        }
        if (z) {
            a79Var2.d0 = true;
            a79Var2.M(nb2Var4.c, "Artboard Outlines");
            a79Var2.j();
            a79Var2.F(true);
            a79Var2.R(0L);
            int alpha = Color.alpha(f9);
            nb2Var4.m = alpha;
            a79Var2.setAlpha(alpha);
            a79Var.d0 = true;
            a79Var.M(nb2Var4.c, "Artboard Outlines");
            a79Var.j();
            a79Var.F(true);
            a79Var.R(0L);
            int alpha2 = Color.alpha(f9);
            nb2Var4.o = alpha2;
            a79Var.setAlpha(alpha2);
        }
        if (nb2Var4.g == null) {
            Paint paint2 = new Paint(1);
            nb2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            nb2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        nb2Var4.g.setColor(f9);
        hc2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = pm.M(44.0f);
        hc2 hc2Var = this.a;
        canvas.translate(i, hc2Var.getMediaOffsetY() + M + hc2Var.Gb + f);
        hc2Var.R4.draw(canvas);
        canvas.restore();
        z77 z77Var = hc2Var.W5;
        if (z77Var.D == 0 || !z77Var.k.media_unread) {
            return;
        }
        ave.Q1.setColor(ave.u0(z77Var.c4() ? ave.nc : ave.le, hc2Var.Dc));
        canvas.drawCircle(pm.M(6.0f) + i + hc2Var.T4, hc2Var.getMediaOffsetY() + pm.M(51.0f) + hc2Var.Gb, pm.M(3.0f), ave.Q1);
    }

    public final void d(z77 z77Var, boolean z) {
        r77 r77Var;
        int M;
        u77 u77Var;
        hc2 hc2Var = this.a;
        q99 q99Var = hc2Var.R;
        boolean z2 = false;
        hc2Var.aa = (hc2Var.A6 || z77Var.k.fwd_from == null) ? false : true;
        if ((hc2Var.n6 && !z77Var.c4() && (z77Var.X1() < 0 || z77Var.X1() == 2666000)) || (((z77Var.C3() && z77Var.N4()) || (z77Var.M3() && z77Var.k.fwd_from.from_id == null)) && ((r77Var = hc2Var.O) == null || (r77Var.l & 4) != 0))) {
            z2 = true;
        }
        hc2Var.Q9 = z2;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            M = S0 - pm.M(i + 50);
            hc2Var.j7 = Math.min(pm.M(270.0f), M);
        } else {
            int parentWidth = hc2Var.getParentWidth();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - pm.M(i + 50);
            hc2Var.j7 = Math.min(pm.M(270.0f), M);
        }
        if (hc2Var.O != null) {
            hc2Var.j7 = M;
        }
        int w0 = hc2Var.w0(M, z77Var);
        hc2Var.setMessageObjectInternal(z77Var);
        hc2Var.y0 = pm.M(82.0f) + hc2Var.Gb;
        if (pm.M(76.0f) + w0 >= (hc2Var.j7 - hc2Var.ia) - pm.M(12.0f)) {
            hc2Var.y0 = pm.M(14.0f) + hc2Var.y0;
        }
        if (hc2Var.O != null && (u77Var = hc2Var.N) != null && u77Var.d.size() > 1) {
            if ((hc2Var.O.l & 4) == 0) {
                hc2Var.y0 -= pm.M(6.0f);
                hc2Var.a2 -= pm.M(6.0f);
            }
            if ((hc2Var.O.l & 8) == 0) {
                hc2Var.y0 -= pm.M(6.0f);
            }
        }
        if (hc2Var.L) {
            hc2Var.Gb -= pm.M(1.0f);
        }
        q99Var.getClass();
        q99Var.o(M - pm.M(24.0f), 3);
        if (q99Var.p) {
            return;
        }
        q99Var.n = pm.M(12.0f) + q99Var.m;
        hc2Var.n3(z77Var);
        int i2 = q99Var.o;
        if (i2 > hc2Var.j7) {
            hc2Var.j7 = i2;
        }
        if (pm.M(24.0f) + q99Var.r + hc2Var.ia > hc2Var.j7) {
            q99Var.n = pm.M(12.0f) + q99Var.n;
            q99Var.k -= pm.M(12.0f);
        }
        if (!z77Var.G0 && z77Var.z != null) {
            q99Var.k = pm.M(14.0f) + q99Var.k;
        }
        hc2Var.y0 += q99Var.n;
    }

    public final void e(z77 z77Var, boolean z) {
        int min;
        hc2 hc2Var = this.a;
        q99 q99Var = hc2Var.R;
        boolean z2 = true;
        hc2Var.aa = !hc2Var.A6;
        if ((!hc2Var.n6 || z77Var.c4() || (z77Var.X1() >= 0 && z77Var.X1() != 2666000)) && ((!z77Var.C3() || !z77Var.N4()) && ((!z77Var.M3() || z77Var.k.fwd_from.from_id != null) && (!hc2Var.g7 || z77Var.c4() || (!hc2Var.r6 && (!hc2Var.s6 || !hc2Var.e7)))))) {
            z2 = false;
        }
        hc2Var.Q9 = z2;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - pm.M(i + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        } else {
            int parentWidth = hc2Var.getParentWidth();
            if (hc2Var.f7) {
                i = 71;
            } else if (!z) {
                i = hc2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - pm.M(i + 50), pm.M(270.0f));
            hc2Var.j7 = min;
        }
        hc2Var.w0(min, z77Var);
        hc2Var.setMessageObjectInternal(z77Var);
        int M = pm.M(70.0f);
        int i2 = hc2Var.Gb;
        hc2Var.y0 = M + i2;
        if (hc2Var.L) {
            hc2Var.Gb = i2 - pm.M(1.0f);
        }
        q99Var.getClass();
        q99Var.o(min - pm.M(z77Var.c4() ? 32.0f : 24.0f), 3);
        if (q99Var.p) {
            return;
        }
        q99Var.n = q99Var.m;
        if (TextUtils.isEmpty(z77Var.z)) {
            q99Var.n = pm.M(12.0f) + q99Var.n;
        } else {
            q99Var.n = pm.M(8.0f) + q99Var.n;
        }
        int i3 = q99Var.o;
        if (i3 > hc2Var.j7) {
            hc2Var.j7 = i3;
        }
        int M2 = pm.M(6.0f) + hc2Var.ia;
        if (z77.o4(z77Var.k) && !z77Var.A4()) {
            M2 -= pm.M(3.0f);
        } else if (z77Var.c4()) {
            M2 += pm.M(20.5f);
        }
        int extraTimeX = hc2Var.getExtraTimeX() + M2;
        if (!hc2Var.J2() && q99Var.r + extraTimeX >= hc2Var.j7) {
            q99Var.n = pm.M(12.0f) + q99Var.n;
            q99Var.k -= pm.M(12.0f);
        }
        hc2Var.y0 += q99Var.n;
    }
}
