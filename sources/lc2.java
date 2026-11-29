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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lc2 {
    public final bd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public lc2(bd2 bd2Var) {
        this.a = bd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        s67 s67Var;
        bd2 bd2Var = this.a;
        rc2 rc2Var = bd2Var.D4;
        id2 id2Var = bd2Var.vb;
        RadialProgress2 radialProgress2 = bd2Var.Q0;
        if (bd2Var.Q5.O3()) {
            brb.O2.setColor(brb.v0(brb.kc, bd2Var.dc));
            brb.P2.setColor(brb.v0(bd2Var.A2() ? brb.dc : brb.cc, bd2Var.dc));
            brb.N2.setColor(brb.v0(bd2Var.A2() ? brb.mc : brb.lc, bd2Var.dc));
            radialProgress2.d = brb.v0((bd2Var.A2() || bd2Var.P3) ? brb.ic : brb.hc, bd2Var.dc);
        } else {
            td9 td9Var = bd2Var.o8;
            if (td9Var == null || !bd2Var.R1) {
                brb.O2.setColor(brb.v0(brb.ie, bd2Var.dc));
                brb.P2.setColor(brb.v0(bd2Var.A2() ? brb.he : brb.ge, bd2Var.dc));
                brb.N2.setColor(brb.v0(bd2Var.A2() ? brb.ke : brb.je, bd2Var.dc));
                radialProgress2.d = brb.v0((bd2Var.A2() || bd2Var.P3) ? brb.ae : brb.Zd, bd2Var.dc);
            } else {
                brb.O2.setColor(td9Var.h());
                brb.P2.setColor(brb.b(brb.v0(bd2Var.A2() ? brb.he : brb.ge, bd2Var.dc), bd2Var.o8.h()));
                brb.N2.setColor(brb.b(brb.v0(bd2Var.A2() ? brb.ke : brb.je, bd2Var.dc), bd2Var.o8.h()));
                radialProgress2.d = brb.b(brb.v0((bd2Var.A2() || bd2Var.P3) ? brb.ae : brb.Zd, bd2Var.dc), bd2Var.o8.h());
                rc2 rc2Var2 = bd2Var.D4;
                int b = brb.b(brb.v0(brb.le, bd2Var.dc), bd2Var.o8.h());
                int b2 = brb.b(brb.v0(brb.me, bd2Var.dc), bd2Var.o8.h());
                int i = brb.oe;
                rc2Var2.f(b, b2, brb.b(brb.v0(i, bd2Var.dc), bd2Var.o8.h()), brb.b(brb.v0(i, bd2Var.dc), bd2Var.o8.h()), brb.b(brb.v0(brb.ne, bd2Var.dc), bd2Var.o8.h()));
            }
        }
        float f3 = id2Var.x0 ? id2Var.h0 : 0.0f;
        s57 s57Var = bd2Var.A2() ? bd2Var.M6 : bd2Var.L6;
        radialProgress2.i.B = s57Var;
        radialProgress2.j.B = s57Var;
        radialProgress2.I = 1.0f;
        if (bd2Var.O1 && (s67Var = bd2Var.Q5) != null && s67Var.t2() && bd2Var.Q5.o4()) {
            if (bd2Var.Q5.O0) {
                float f4 = bd2Var.Z9;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= bd2Var.Z9;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(bd2Var.O4 + f3 + this.e, bd2Var.getMediaOffsetY() + hm.L(13.0f) + bd2Var.hb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(bd2Var.Q5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                bd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            bd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = bd2Var.H4;
            if (id2Var.x0) {
                f9 += id2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = bd2Var.G4 + f3;
                canvas.saveLayerAlpha(f10, f9, (rc2Var.f - k1a.E) + f10 + hm.L(24.0f), hm.L(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(bd2Var.G4 + f3, f9);
            rc2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = bd2Var.O4 + f3 + this.g;
            float mediaOffsetY = bd2Var.getMediaOffsetY() + hm.L(35.0f) + bd2Var.hb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = te4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + bd2Var.O4, bd2Var.getMediaOffsetY() + hm.L(57.0f) + bd2Var.hb);
        bd2Var.L4.draw(canvas);
        canvas.restore();
        if (bd2Var.H3()) {
            if (bd2Var.Q5.O3()) {
                drawable = bd2Var.b2(bd2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = bd2Var.A2() ? brb.d4 : brb.c4;
            }
            int L = ((((int) f) + bd2Var.b7) - hm.L(bd2Var.Q5.D == 0 ? 58.0f : 48.0f)) - hm.L(bd2Var.R1 ? 18.0f : 0.0f);
            bd2Var.S3 = L;
            int L2 = ((int) f2) - hm.L(2.0f);
            bd2Var.T3 = L2;
            jg0.s(L, L2, drawable);
            float f13 = id2Var.L1;
            if (f13 != 1.0f && id2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (id2Var.L1 == 1.0f || !id2Var.i2) {
                return;
            }
            drawable.setAlpha(op7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float R1;
        float f3;
        float f4;
        canvas.save();
        bd2 bd2Var = this.a;
        id2 id2Var = bd2Var.vb;
        int L = (hm.L(bd2Var.G ? 6.0f : 0.0f) + (bd2Var.getCurrentBackgroundRight() - bd2Var.getCurrentBackgroundLeft())) - hm.L((bd2Var.R1 ? 10 : 0) + 128);
        if (bd2Var.J4 == null) {
            kc2 kc2Var = new kc2(this, bd2Var, bd2Var.E4);
            bd2Var.J4 = kc2Var;
            s67 s67Var = bd2Var.Q5;
            TLRPC.Message message = s67Var.k;
            kc2Var.v(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && v5c.n(s67Var), false);
            bd2Var.J4.t(v5c.m(bd2Var.Q5), false);
            bd2Var.J4.u(v5c.x(bd2Var.Q5), false);
        }
        if (bd2Var.R8 != 0) {
            this.b = hm.R1(mk9.w(21.0f, i, L), bd2Var.d9, 1.0f - bd2Var.getVideoTranscriptionProgress());
            R1 = hm.R1(hm.L(3.0f) + bd2Var.H4, bd2Var.e9 - hm.L(40.0f), 1.0f - bd2Var.getVideoTranscriptionProgress());
            this.c = R1;
        } else {
            float w = mk9.w(21.0f, i, L);
            s67 s67Var2 = bd2Var.Q5;
            this.b = hm.R1(w, (s67Var2 == null || !s67Var2.O3()) ? bd2Var.v2() ? Math.min(bd2Var.getPhotoImage().w() + hm.L(8.0f), bd2Var.getCompactRight() - hm.L(32.0f)) : (hm.L(8.0f) + bd2Var.getCurrentBackgroundRight()) - (hm.L(40.0f) * f2) : (hm.L(28.0f) * f2) + (bd2Var.getCurrentBackgroundLeft() - hm.L(40.0f)), 1.0f - bd2Var.getVideoTranscriptionProgress());
            float L2 = (bd2Var.e7 + id2Var.j0) - hm.L(28 - (bd2Var.K ? 2 : 0));
            m79 m79Var = bd2Var.O;
            if (!m79Var.p) {
                L2 -= m79Var.i(id2Var.L1);
            }
            R1 = hm.R1(hm.L(3.0f) + bd2Var.H4, ((hm.R1(L2, (bd2Var.getMediaOffsetY() + (hm.L(44.0f) + bd2Var.hb)) - hm.L(1.7f), bd2Var.getVideoTranscriptionProgress()) + hm.L(1.7f)) - hm.L(12.0f)) - (bd2Var.Q5.O3() ? 0.0f : hm.L(28.0f) * f2), 1.0f - bd2Var.getVideoTranscriptionProgress());
            this.c = R1;
        }
        kc2 kc2Var2 = bd2Var.J4;
        int i2 = (int) this.b;
        int i3 = (int) R1;
        int U1 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(30.0f), hm.L(32.0f));
        int U12 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(24.0f), hm.L(32.0f));
        int U13 = hm.U1(1.0f - bd2Var.getVideoTranscriptionProgress(), hm.L(8.0f), hm.L(16.0f));
        Rect rect = kc2Var2.u;
        if (U1 == rect.width() && U12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = U1 / 2.0f;
            float f6 = U13;
            float f7 = U12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            kc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            kc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + U1, i3 + U12);
        int min = Math.min(Math.min(U1, U12) / 2, U13);
        kc2Var2.E = min;
        kc2Var2.F = min << 1;
        kc2 kc2Var3 = bd2Var.J4;
        int f8 = co2.f(bd2Var.M1 == 3 ? f4 : bd2Var.getVideoTranscriptionProgress(), brb.v0(bd2Var.v2() ? brb.Ta : brb.Zc, bd2Var.dc), brb.v0(bd2Var.Q5.O3() ? brb.Jc : brb.tk, bd2Var.dc));
        brb.v0(brb.y6, bd2Var.dc);
        bd2Var.Q5.N3();
        float videoTranscriptionProgress = bd2Var.M1 == 3 ? 0.0f : f4 - bd2Var.getVideoTranscriptionProgress();
        q49 q49Var = kc2Var3.p;
        q49 q49Var2 = kc2Var3.n;
        boolean z = kc2Var3.b != f8;
        kc2Var3.b = f8;
        kc2Var3.c = f8;
        int p = co2.p(f8, (int) (Color.alpha(f8) * 0.156f));
        kc2Var3.a = p;
        kc2Var3.e = videoTranscriptionProgress;
        kc2Var3.d = brb.v(p, co2.p(f8, (int) (Color.alpha(f8) * (brb.I.o() ? 0.3f : 0.2f))));
        Paint paint = kc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            kc2Var3.f = paint;
        }
        paint.setColor(kc2Var3.a);
        kc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || kc2Var3.q == null) {
            int L3 = hm.L(f3);
            int i4 = kc2Var3.d;
            hg0 i0 = brb.i0(L3, L3, L3, L3, 0, i4, i4);
            kc2Var3.q = i0;
            i0.setCallback(kc2Var3.r);
        }
        if (z) {
            q49Var2.a0 = true;
            q49Var2.L(kc2Var3.c, "Artboard Outlines");
            q49Var2.j();
            q49Var2.E(true);
            q49Var2.Q(0L);
            int alpha = Color.alpha(f8);
            kc2Var3.m = alpha;
            q49Var2.setAlpha(alpha);
            q49Var.a0 = true;
            q49Var.L(kc2Var3.c, "Artboard Outlines");
            q49Var.j();
            q49Var.E(true);
            q49Var.Q(0L);
            int alpha2 = Color.alpha(f8);
            kc2Var3.o = alpha2;
            q49Var.setAlpha(alpha2);
        }
        if (kc2Var3.g == null) {
            Paint paint2 = new Paint(1);
            kc2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            kc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        kc2Var3.g.setColor(f8);
        bd2Var.J4.f(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int L = hm.L(44.0f);
        bd2 bd2Var = this.a;
        canvas.translate(i, bd2Var.getMediaOffsetY() + L + bd2Var.hb + f);
        bd2Var.L4.draw(canvas);
        canvas.restore();
        s67 s67Var = bd2Var.Q5;
        if (s67Var.D == 0 || !s67Var.k.media_unread) {
            return;
        }
        brb.S1.setColor(brb.v0(s67Var.O3() ? brb.tc : brb.re, bd2Var.dc));
        canvas.drawCircle(hm.L(6.0f) + i + bd2Var.N4, bd2Var.getMediaOffsetY() + hm.L(51.0f) + bd2Var.hb, hm.L(3.0f), brb.S1);
    }

    public final void d(s67 s67Var, boolean z) {
        k67 k67Var;
        int L;
        n67 n67Var;
        bd2 bd2Var = this.a;
        m79 m79Var = bd2Var.O;
        int i = 0;
        bd2Var.F9 = (bd2Var.u6 || s67Var.k.fwd_from == null) ? false : true;
        bd2Var.v9 = (bd2Var.h6 && !s67Var.O3() && (s67Var.P1() < 0 || s67Var.P1() == 2666000)) || (((s67Var.o3() && s67Var.z4()) || (s67Var.y3() && s67Var.k.fwd_from.from_id == null)) && ((k67Var = bd2Var.M) == null || (k67Var.l & 4) != 0));
        if (hm.O1()) {
            int P0 = hm.P0();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            L = P0 - hm.L(i + 50);
            bd2Var.b7 = Math.min(hm.L(270.0f), L);
        } else {
            int parentWidth = bd2Var.getParentWidth();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            L = parentWidth - hm.L(i + 50);
            bd2Var.b7 = Math.min(hm.L(270.0f), L);
        }
        if (bd2Var.M != null) {
            bd2Var.b7 = L;
        }
        int w0 = bd2Var.w0(L, s67Var);
        bd2Var.setMessageObjectInternal(s67Var);
        bd2Var.v0 = hm.L(82.0f) + bd2Var.hb;
        if (hm.L(76.0f) + w0 >= (bd2Var.b7 - bd2Var.N9) - hm.L(12.0f)) {
            bd2Var.v0 = hm.L(14.0f) + bd2Var.v0;
        }
        if (bd2Var.M != null && (n67Var = bd2Var.L) != null && n67Var.d.size() > 1) {
            if ((bd2Var.M.l & 4) == 0) {
                bd2Var.v0 -= hm.L(6.0f);
                bd2Var.X1 -= hm.L(6.0f);
            }
            if ((bd2Var.M.l & 8) == 0) {
                bd2Var.v0 -= hm.L(6.0f);
            }
        }
        if (bd2Var.J) {
            bd2Var.hb -= hm.L(1.0f);
        }
        m79Var.getClass();
        m79Var.o(L - hm.L(24.0f), 3);
        if (m79Var.p) {
            return;
        }
        m79Var.n = hm.L(12.0f) + m79Var.m;
        bd2Var.Z2(s67Var);
        int i2 = m79Var.o;
        if (i2 > bd2Var.b7) {
            bd2Var.b7 = i2;
        }
        if (hm.L(24.0f) + m79Var.r + bd2Var.N9 > bd2Var.b7) {
            m79Var.n = hm.L(12.0f) + m79Var.n;
            m79Var.k -= hm.L(12.0f);
        }
        if (!s67Var.G0 && s67Var.z != null) {
            m79Var.k = hm.L(14.0f) + m79Var.k;
        }
        bd2Var.v0 += m79Var.n;
    }

    public final void e(s67 s67Var, boolean z) {
        int min;
        bd2 bd2Var = this.a;
        m79 m79Var = bd2Var.O;
        boolean z2 = true;
        bd2Var.F9 = !bd2Var.u6;
        int i = 0;
        if ((!bd2Var.h6 || s67Var.O3() || (s67Var.P1() >= 0 && s67Var.P1() != 2666000)) && ((!s67Var.o3() || !s67Var.z4()) && ((!s67Var.y3() || s67Var.k.fwd_from.from_id != null) && (!bd2Var.Y6 || s67Var.O3() || (!bd2Var.l6 && (!bd2Var.m6 || !bd2Var.W6)))))) {
            z2 = false;
        }
        bd2Var.v9 = z2;
        if (hm.O1()) {
            int P0 = hm.P0();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(P0 - hm.L(i + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        } else {
            int parentWidth = bd2Var.getParentWidth();
            if (bd2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - hm.L(i + 50), hm.L(270.0f));
            bd2Var.b7 = min;
        }
        bd2Var.w0(min, s67Var);
        bd2Var.setMessageObjectInternal(s67Var);
        int L = hm.L(70.0f);
        int i2 = bd2Var.hb;
        bd2Var.v0 = L + i2;
        if (bd2Var.J) {
            bd2Var.hb = i2 - hm.L(1.0f);
        }
        m79Var.getClass();
        m79Var.o(min - hm.L(s67Var.O3() ? 32.0f : 24.0f), 3);
        if (m79Var.p) {
            return;
        }
        m79Var.n = m79Var.m;
        if (TextUtils.isEmpty(s67Var.z)) {
            m79Var.n = hm.L(12.0f) + m79Var.n;
        } else {
            m79Var.n = hm.L(8.0f) + m79Var.n;
        }
        int i3 = m79Var.o;
        if (i3 > bd2Var.b7) {
            bd2Var.b7 = i3;
        }
        int L2 = hm.L(6.0f) + bd2Var.N9;
        if (s67.a4(s67Var.k) && !s67Var.m4()) {
            L2 -= hm.L(3.0f);
        } else if (s67Var.O3()) {
            L2 += hm.L(20.5f);
        }
        int extraTimeX = bd2Var.getExtraTimeX() + L2;
        if (!bd2Var.y2() && m79Var.r + extraTimeX >= bd2Var.b7) {
            m79Var.n = hm.L(12.0f) + m79Var.n;
            m79Var.k -= hm.L(12.0f);
        }
        bd2Var.v0 += m79Var.n;
    }
}
