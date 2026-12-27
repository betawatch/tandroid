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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class df2 {
    public final wf2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public df2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        vh7 vh7Var;
        wf2 wf2Var = this.a;
        lf2 lf2Var = wf2Var.J4;
        dg2 dg2Var = wf2Var.Hb;
        RadialProgress2 radialProgress2 = wf2Var.T0;
        if (wf2Var.W5.a4()) {
            ord.I2.setColor(ord.u0(ord.ec, wf2Var.pc));
            ord.J2.setColor(ord.u0(wf2Var.K2() ? ord.Xb : ord.Wb, wf2Var.pc));
            ord.H2.setColor(ord.u0(wf2Var.K2() ? ord.gc : ord.fc, wf2Var.pc));
            radialProgress2.d = ord.u0((wf2Var.K2() || wf2Var.V3) ? ord.cc : ord.bc, wf2Var.pc);
        } else {
            ms9 ms9Var = wf2Var.w8;
            if (ms9Var == null || !wf2Var.U1) {
                ord.I2.setColor(ord.u0(ord.ce, wf2Var.pc));
                ord.J2.setColor(ord.u0(wf2Var.K2() ? ord.be : ord.ae, wf2Var.pc));
                ord.H2.setColor(ord.u0(wf2Var.K2() ? ord.ee : ord.de, wf2Var.pc));
                radialProgress2.d = ord.u0((wf2Var.K2() || wf2Var.V3) ? ord.Ud : ord.Td, wf2Var.pc);
            } else {
                ord.I2.setColor(ms9Var.h());
                ord.J2.setColor(ord.b(ord.u0(wf2Var.K2() ? ord.be : ord.ae, wf2Var.pc), wf2Var.w8.h()));
                ord.H2.setColor(ord.b(ord.u0(wf2Var.K2() ? ord.ee : ord.de, wf2Var.pc), wf2Var.w8.h()));
                radialProgress2.d = ord.b(ord.u0((wf2Var.K2() || wf2Var.V3) ? ord.Ud : ord.Td, wf2Var.pc), wf2Var.w8.h());
                lf2 lf2Var2 = wf2Var.J4;
                int b = ord.b(ord.u0(ord.fe, wf2Var.pc), wf2Var.w8.h());
                int b2 = ord.b(ord.u0(ord.ge, wf2Var.pc), wf2Var.w8.h());
                int i = ord.ie;
                lf2Var2.f(b, b2, ord.b(ord.u0(i, wf2Var.pc), wf2Var.w8.h()), ord.b(ord.u0(i, wf2Var.pc), wf2Var.w8.h()), ord.b(ord.u0(ord.he, wf2Var.pc), wf2Var.w8.h()));
            }
        }
        float f3 = dg2Var.x0 ? dg2Var.h0 : 0.0f;
        vg7 vg7Var = wf2Var.K2() ? wf2Var.U6 : wf2Var.T6;
        radialProgress2.i.B = vg7Var;
        radialProgress2.j.B = vg7Var;
        radialProgress2.I = 1.0f;
        if (wf2Var.R1 && (vh7Var = wf2Var.W5) != null && vh7Var.C2() && wf2Var.W5.A4()) {
            if (wf2Var.W5.O0) {
                float f4 = wf2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= wf2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(wf2Var.U4 + f3 + this.e, wf2Var.getMediaOffsetY() + an.M(13.0f) + wf2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(wf2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                wf2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            wf2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = wf2Var.N4;
            if (dg2Var.x0) {
                f9 += dg2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = wf2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (lf2Var.f - sga.E) + f10 + an.M(24.0f), an.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(wf2Var.M4 + f3, f9);
            lf2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = wf2Var.U4 + f3 + this.g;
            float mediaOffsetY = wf2Var.getMediaOffsetY() + an.M(35.0f) + wf2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = kl4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + wf2Var.U4, wf2Var.getMediaOffsetY() + an.M(57.0f) + wf2Var.tb);
        wf2Var.R4.draw(canvas);
        canvas.restore();
        if (wf2Var.Y3()) {
            if (wf2Var.W5.a4()) {
                drawable = wf2Var.g2(wf2Var.K2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = wf2Var.K2() ? ord.X3 : ord.W3;
            }
            int M = ((((int) f) + wf2Var.j7) - an.M(wf2Var.W5.D == 0 ? 58.0f : 48.0f)) - an.M(wf2Var.U1 ? 18.0f : 0.0f);
            wf2Var.Y3 = M;
            int M2 = ((int) f2) - an.M(2.0f);
            wf2Var.Z3 = M2;
            ai0.o(M, M2, drawable);
            float f13 = dg2Var.N1;
            if (f13 != 1.0f && dg2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (dg2Var.N1 == 1.0f || !dg2Var.k2) {
                return;
            }
            drawable.setAlpha(e38.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        int min = Math.min(wf2Var.k2(i), an.M(wf2Var.I ? 6.0f : 0.0f) + (wf2Var.getCurrentBackgroundRight() - wf2Var.getCurrentBackgroundLeft())) - an.M((wf2Var.U1 ? 10 : 0) + 128);
        if (wf2Var.P4 == null) {
            cf2 cf2Var = new cf2(this, wf2Var, wf2Var.K4);
            wf2Var.P4 = cf2Var;
            vh7 vh7Var = wf2Var.W5;
            TLRPC.Message message = vh7Var.k;
            cf2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && v6e.p(vh7Var), false);
            wf2Var.P4.w(v6e.o(wf2Var.W5), false);
            wf2Var.P4.x(v6e.A(wf2Var.W5), false);
        }
        if (wf2Var.Z8 != 0) {
            this.b = an.V1(de9.v(21.0f, i, min), wf2Var.l9, 1.0f - wf2Var.getVideoTranscriptionProgress());
            V1 = an.V1(an.M(3.0f) + wf2Var.N4, wf2Var.m9 - an.M(40.0f), 1.0f - wf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = de9.v(21.0f, i, min);
            vh7 vh7Var2 = wf2Var.W5;
            this.b = an.V1(v, (vh7Var2 == null || !vh7Var2.a4()) ? wf2Var.C2() ? Math.min(wf2Var.getPhotoImage().v() + an.M(8.0f), wf2Var.getCompactRight() - an.M(32.0f)) : (an.M(8.0f) + wf2Var.getCurrentBackgroundRight()) - (an.M(40.0f) * f2) : (an.M(28.0f) * f2) + (wf2Var.getCurrentBackgroundLeft() - an.M(40.0f)), 1.0f - wf2Var.getVideoTranscriptionProgress());
            float M = (wf2Var.m7 + dg2Var.j0) - an.M(28 - (wf2Var.M ? 2 : 0));
            km9 km9Var = wf2Var.R;
            if (!km9Var.p) {
                M -= km9Var.i(dg2Var.N1);
            }
            V1 = an.V1(an.M(3.0f) + wf2Var.N4, ((an.V1(M, (wf2Var.getMediaOffsetY() + (an.M(44.0f) + wf2Var.tb)) - an.M(1.7f), wf2Var.getVideoTranscriptionProgress()) + an.M(1.7f)) - an.M(12.0f)) - (wf2Var.W5.a4() ? 0.0f : an.M(28.0f) * f2), 1.0f - wf2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        cf2 cf2Var2 = wf2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(30.0f), an.M(32.0f));
        int Y12 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(24.0f), an.M(32.0f));
        int Y13 = an.Y1(1.0f - wf2Var.getVideoTranscriptionProgress(), an.M(8.0f), an.M(16.0f));
        Rect rect = cf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            cf2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            cf2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        cf2Var2.F = min2;
        cf2Var2.G = min2 << 1;
        cf2 cf2Var3 = wf2Var.P4;
        if (wf2Var.D2()) {
            f5 = (wf2Var.W5.a4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        cf2Var3.B = f5;
        cf2 cf2Var4 = wf2Var.P4;
        int f9 = gr2.f(wf2Var.P1 == 3 ? f4 : wf2Var.getVideoTranscriptionProgress(), ord.u0(wf2Var.C2() ? ord.Na : ord.Tc, wf2Var.pc), ord.u0(wf2Var.W5.a4() ? ord.Dc : ord.lk, wf2Var.pc));
        ord.u0(ord.s6, wf2Var.pc);
        wf2Var.W5.Z3();
        float videoTranscriptionProgress = wf2Var.P1 == 3 ? 0.0f : f4 - wf2Var.getVideoTranscriptionProgress();
        qj9 qj9Var = cf2Var4.p;
        qj9 qj9Var2 = cf2Var4.n;
        boolean z = cf2Var4.b != f9;
        cf2Var4.b = f9;
        cf2Var4.c = f9;
        int p = gr2.p(f9, (int) (Color.alpha(f9) * cf2Var4.B));
        cf2Var4.a = p;
        cf2Var4.e = videoTranscriptionProgress;
        cf2Var4.d = ord.s(p, gr2.p(f9, (int) (Color.alpha(f9) * (ord.I.o() ? 0.3f : 0.2f))));
        Paint paint = cf2Var4.f;
        if (paint == null) {
            paint = new Paint();
            cf2Var4.f = paint;
        }
        paint.setColor(cf2Var4.a);
        cf2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || cf2Var4.q == null) {
            int M2 = an.M(f3);
            int i4 = cf2Var4.d;
            e4a h0 = ord.h0(M2, M2, M2, M2, 0, i4, i4);
            cf2Var4.q = h0;
            h0.setCallback(cf2Var4.r);
        }
        if (z) {
            qj9Var2.d0 = true;
            qj9Var2.M(cf2Var4.c, "Artboard Outlines");
            qj9Var2.j();
            qj9Var2.F(true);
            qj9Var2.R(0L);
            int alpha = Color.alpha(f9);
            cf2Var4.m = alpha;
            qj9Var2.setAlpha(alpha);
            qj9Var.d0 = true;
            qj9Var.M(cf2Var4.c, "Artboard Outlines");
            qj9Var.j();
            qj9Var.F(true);
            qj9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            cf2Var4.o = alpha2;
            qj9Var.setAlpha(alpha2);
        }
        if (cf2Var4.g == null) {
            Paint paint2 = new Paint(1);
            cf2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            cf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        cf2Var4.g.setColor(f9);
        wf2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = an.M(44.0f);
        wf2 wf2Var = this.a;
        canvas.translate(i, wf2Var.getMediaOffsetY() + M + wf2Var.tb + f);
        wf2Var.R4.draw(canvas);
        canvas.restore();
        vh7 vh7Var = wf2Var.W5;
        if (vh7Var.D == 0 || !vh7Var.k.media_unread) {
            return;
        }
        ord.Q1.setColor(ord.u0(vh7Var.a4() ? ord.nc : ord.le, wf2Var.pc));
        canvas.drawCircle(an.M(6.0f) + i + wf2Var.T4, wf2Var.getMediaOffsetY() + an.M(51.0f) + wf2Var.tb, an.M(3.0f), ord.Q1);
    }

    public final void d(vh7 vh7Var, boolean z) {
        nh7 nh7Var;
        int M;
        qh7 qh7Var;
        wf2 wf2Var = this.a;
        km9 km9Var = wf2Var.R;
        boolean z2 = false;
        wf2Var.N9 = (wf2Var.A6 || vh7Var.k.fwd_from == null) ? false : true;
        if ((wf2Var.n6 && !vh7Var.a4() && (vh7Var.W1() < 0 || vh7Var.W1() == 2666000)) || (((vh7Var.A3() && vh7Var.L4()) || (vh7Var.K3() && vh7Var.k.fwd_from.from_id == null)) && ((nh7Var = wf2Var.O) == null || (nh7Var.l & 4) != 0))) {
            z2 = true;
        }
        wf2Var.D9 = z2;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            M = S0 - an.M(i + 50);
            wf2Var.j7 = Math.min(an.M(270.0f), M);
        } else {
            int parentWidth = wf2Var.getParentWidth();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - an.M(i + 50);
            wf2Var.j7 = Math.min(an.M(270.0f), M);
        }
        if (wf2Var.O != null) {
            wf2Var.j7 = M;
        }
        int w0 = wf2Var.w0(M, vh7Var);
        wf2Var.setMessageObjectInternal(vh7Var);
        wf2Var.y0 = an.M(82.0f) + wf2Var.tb;
        if (an.M(76.0f) + w0 >= (wf2Var.j7 - wf2Var.V9) - an.M(12.0f)) {
            wf2Var.y0 = an.M(14.0f) + wf2Var.y0;
        }
        if (wf2Var.O != null && (qh7Var = wf2Var.N) != null && qh7Var.d.size() > 1) {
            if ((wf2Var.O.l & 4) == 0) {
                wf2Var.y0 -= an.M(6.0f);
                wf2Var.a2 -= an.M(6.0f);
            }
            if ((wf2Var.O.l & 8) == 0) {
                wf2Var.y0 -= an.M(6.0f);
            }
        }
        if (wf2Var.L) {
            wf2Var.tb -= an.M(1.0f);
        }
        km9Var.getClass();
        km9Var.o(M - an.M(24.0f), 3);
        if (km9Var.p) {
            return;
        }
        km9Var.n = an.M(12.0f) + km9Var.m;
        wf2Var.l3(vh7Var);
        int i2 = km9Var.o;
        if (i2 > wf2Var.j7) {
            wf2Var.j7 = i2;
        }
        if (an.M(24.0f) + km9Var.r + wf2Var.V9 > wf2Var.j7) {
            km9Var.n = an.M(12.0f) + km9Var.n;
            km9Var.k -= an.M(12.0f);
        }
        if (!vh7Var.G0 && vh7Var.z != null) {
            km9Var.k = an.M(14.0f) + km9Var.k;
        }
        wf2Var.y0 += km9Var.n;
    }

    public final void e(vh7 vh7Var, boolean z) {
        int min;
        wf2 wf2Var = this.a;
        km9 km9Var = wf2Var.R;
        boolean z2 = true;
        wf2Var.N9 = !wf2Var.A6;
        if ((!wf2Var.n6 || vh7Var.a4() || (vh7Var.W1() >= 0 && vh7Var.W1() != 2666000)) && ((!vh7Var.A3() || !vh7Var.L4()) && ((!vh7Var.K3() || vh7Var.k.fwd_from.from_id != null) && (!wf2Var.g7 || vh7Var.a4() || (!wf2Var.r6 && (!wf2Var.s6 || !wf2Var.e7)))))) {
            z2 = false;
        }
        wf2Var.D9 = z2;
        int i = 52;
        if (an.S1()) {
            int S0 = an.S0();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - an.M(i + 50), an.M(270.0f));
            wf2Var.j7 = min;
        } else {
            int parentWidth = wf2Var.getParentWidth();
            if (wf2Var.f7) {
                i = 71;
            } else if (!z) {
                i = wf2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - an.M(i + 50), an.M(270.0f));
            wf2Var.j7 = min;
        }
        wf2Var.w0(min, vh7Var);
        wf2Var.setMessageObjectInternal(vh7Var);
        int M = an.M(70.0f);
        int i2 = wf2Var.tb;
        wf2Var.y0 = M + i2;
        if (wf2Var.L) {
            wf2Var.tb = i2 - an.M(1.0f);
        }
        km9Var.getClass();
        km9Var.o(min - an.M(vh7Var.a4() ? 32.0f : 24.0f), 3);
        if (km9Var.p) {
            return;
        }
        km9Var.n = km9Var.m;
        if (TextUtils.isEmpty(vh7Var.z)) {
            km9Var.n = an.M(12.0f) + km9Var.n;
        } else {
            km9Var.n = an.M(8.0f) + km9Var.n;
        }
        int i3 = km9Var.o;
        if (i3 > wf2Var.j7) {
            wf2Var.j7 = i3;
        }
        int M2 = an.M(6.0f) + wf2Var.V9;
        if (vh7.m4(vh7Var.k) && !vh7Var.y4()) {
            M2 -= an.M(3.0f);
        } else if (vh7Var.a4()) {
            M2 += an.M(20.5f);
        }
        int extraTimeX = wf2Var.getExtraTimeX() + M2;
        if (!wf2Var.H2() && km9Var.r + extraTimeX >= wf2Var.j7) {
            km9Var.n = an.M(12.0f) + km9Var.n;
            km9Var.k -= an.M(12.0f);
        }
        wf2Var.y0 += km9Var.n;
    }
}
