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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uc2 {
    public final ld2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public uc2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        t87 t87Var;
        ld2 ld2Var = this.a;
        ad2 ad2Var = ld2Var.G4;
        sd2 sd2Var = ld2Var.yb;
        RadialProgress2 radialProgress2 = ld2Var.Q0;
        if (ld2Var.T5.O3()) {
            xtb.O2.setColor(xtb.v0(xtb.kc, ld2Var.gc));
            xtb.P2.setColor(xtb.v0(ld2Var.A2() ? xtb.dc : xtb.cc, ld2Var.gc));
            xtb.N2.setColor(xtb.v0(ld2Var.A2() ? xtb.mc : xtb.lc, ld2Var.gc));
            radialProgress2.d = xtb.v0((ld2Var.A2() || ld2Var.S3) ? xtb.ic : xtb.hc, ld2Var.gc);
        } else {
            kg9 kg9Var = ld2Var.r8;
            if (kg9Var == null || !ld2Var.R1) {
                xtb.O2.setColor(xtb.v0(xtb.ie, ld2Var.gc));
                xtb.P2.setColor(xtb.v0(ld2Var.A2() ? xtb.he : xtb.ge, ld2Var.gc));
                xtb.N2.setColor(xtb.v0(ld2Var.A2() ? xtb.ke : xtb.je, ld2Var.gc));
                radialProgress2.d = xtb.v0((ld2Var.A2() || ld2Var.S3) ? xtb.ae : xtb.Zd, ld2Var.gc);
            } else {
                xtb.O2.setColor(kg9Var.h());
                xtb.P2.setColor(xtb.b(xtb.v0(ld2Var.A2() ? xtb.he : xtb.ge, ld2Var.gc), ld2Var.r8.h()));
                xtb.N2.setColor(xtb.b(xtb.v0(ld2Var.A2() ? xtb.ke : xtb.je, ld2Var.gc), ld2Var.r8.h()));
                radialProgress2.d = xtb.b(xtb.v0((ld2Var.A2() || ld2Var.S3) ? xtb.ae : xtb.Zd, ld2Var.gc), ld2Var.r8.h());
                ad2 ad2Var2 = ld2Var.G4;
                int b = xtb.b(xtb.v0(xtb.le, ld2Var.gc), ld2Var.r8.h());
                int b2 = xtb.b(xtb.v0(xtb.me, ld2Var.gc), ld2Var.r8.h());
                int i = xtb.oe;
                ad2Var2.f(b, b2, xtb.b(xtb.v0(i, ld2Var.gc), ld2Var.r8.h()), xtb.b(xtb.v0(i, ld2Var.gc), ld2Var.r8.h()), xtb.b(xtb.v0(xtb.ne, ld2Var.gc), ld2Var.r8.h()));
            }
        }
        float f3 = sd2Var.x0 ? sd2Var.h0 : 0.0f;
        s77 s77Var = ld2Var.A2() ? ld2Var.P6 : ld2Var.O6;
        radialProgress2.i.B = s77Var;
        radialProgress2.j.B = s77Var;
        radialProgress2.I = 1.0f;
        if (ld2Var.O1 && (t87Var = ld2Var.T5) != null && t87Var.t2() && ld2Var.T5.o4()) {
            if (ld2Var.T5.O0) {
                float f4 = ld2Var.ca;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= ld2Var.ca;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(ld2Var.R4 + f3 + this.e, ld2Var.getMediaOffsetY() + ol.M(13.0f) + ld2Var.kb);
        this.d.draw(canvas);
        canvas.restore();
        boolean G = MediaController.y().G(ld2Var.T5);
        float f5 = this.h;
        if (G) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                ld2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            ld2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = ld2Var.K4;
            if (sd2Var.x0) {
                f9 += sd2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = ld2Var.J4 + f3;
                canvas.saveLayerAlpha(f10, f9, (ad2Var.f - c4a.E) + f10 + ol.M(24.0f), ol.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(ld2Var.J4 + f3, f9);
            ad2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = ld2Var.R4 + f3 + this.g;
            float mediaOffsetY = ld2Var.getMediaOffsetY() + ol.M(35.0f) + ld2Var.kb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = jg4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + ld2Var.R4, ld2Var.getMediaOffsetY() + ol.M(57.0f) + ld2Var.kb);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        if (ld2Var.I3()) {
            if (ld2Var.T5.O3()) {
                drawable = ld2Var.b2(ld2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = ld2Var.A2() ? xtb.d4 : xtb.c4;
            }
            int M = ((((int) f) + ld2Var.e7) - ol.M(ld2Var.T5.D == 0 ? 58.0f : 48.0f)) - ol.M(ld2Var.R1 ? 18.0f : 0.0f);
            ld2Var.V3 = M;
            int M2 = ((int) f2) - ol.M(2.0f);
            ld2Var.W3 = M2;
            gg0.s(M, M2, drawable);
            float f13 = sd2Var.L1;
            if (f13 != 1.0f && sd2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (sd2Var.L1 == 1.0f || !sd2Var.i2) {
                return;
            }
            drawable.setAlpha(es7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float S1;
        float f3;
        float f4;
        canvas.save();
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        int M = (ol.M(ld2Var.G ? 6.0f : 0.0f) + (ld2Var.getCurrentBackgroundRight() - ld2Var.getCurrentBackgroundLeft())) - ol.M((ld2Var.R1 ? 10 : 0) + 128);
        if (ld2Var.M4 == null) {
            tc2 tc2Var = new tc2(this, ld2Var, ld2Var.H4);
            ld2Var.M4 = tc2Var;
            t87 t87Var = ld2Var.T5;
            TLRPC.Message message = t87Var.k;
            tc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && s8c.p(t87Var), false);
            ld2Var.M4.w(s8c.o(ld2Var.T5), false);
            ld2Var.M4.x(s8c.A(ld2Var.T5), false);
        }
        if (ld2Var.U8 != 0) {
            this.b = ol.S1(dn9.w(21.0f, i, M), ld2Var.g9, 1.0f - ld2Var.getVideoTranscriptionProgress());
            S1 = ol.S1(ol.M(3.0f) + ld2Var.K4, ld2Var.h9 - ol.M(40.0f), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float w = dn9.w(21.0f, i, M);
            t87 t87Var2 = ld2Var.T5;
            this.b = ol.S1(w, (t87Var2 == null || !t87Var2.O3()) ? ld2Var.v2() ? Math.min(ld2Var.getPhotoImage().w() + ol.M(8.0f), ld2Var.getCompactRight() - ol.M(32.0f)) : (ol.M(8.0f) + ld2Var.getCurrentBackgroundRight()) - (ol.M(40.0f) * f2) : (ol.M(28.0f) * f2) + (ld2Var.getCurrentBackgroundLeft() - ol.M(40.0f)), 1.0f - ld2Var.getVideoTranscriptionProgress());
            float M2 = (ld2Var.h7 + sd2Var.j0) - ol.M(28 - (ld2Var.K ? 2 : 0));
            ga9 ga9Var = ld2Var.O;
            if (!ga9Var.p) {
                M2 -= ga9Var.i(sd2Var.L1);
            }
            S1 = ol.S1(ol.M(3.0f) + ld2Var.K4, ((ol.S1(M2, (ld2Var.getMediaOffsetY() + (ol.M(44.0f) + ld2Var.kb)) - ol.M(1.7f), ld2Var.getVideoTranscriptionProgress()) + ol.M(1.7f)) - ol.M(12.0f)) - (ld2Var.T5.O3() ? 0.0f : ol.M(28.0f) * f2), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        tc2 tc2Var2 = ld2Var.M4;
        int i2 = (int) this.b;
        int i3 = (int) S1;
        int V1 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(30.0f), ol.M(32.0f));
        int V12 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(24.0f), ol.M(32.0f));
        int V13 = ol.V1(1.0f - ld2Var.getVideoTranscriptionProgress(), ol.M(8.0f), ol.M(16.0f));
        Rect rect = tc2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = V1 / 2.0f;
            float f6 = V13;
            float f7 = V12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            tc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            tc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + V1, i3 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        tc2Var2.E = min;
        tc2Var2.F = min << 1;
        tc2 tc2Var3 = ld2Var.M4;
        int f8 = lo2.f(ld2Var.M1 == 3 ? f4 : ld2Var.getVideoTranscriptionProgress(), xtb.v0(ld2Var.v2() ? xtb.Ta : xtb.Zc, ld2Var.gc), xtb.v0(ld2Var.T5.O3() ? xtb.Jc : xtb.tk, ld2Var.gc));
        xtb.v0(xtb.y6, ld2Var.gc);
        ld2Var.T5.N3();
        float videoTranscriptionProgress = ld2Var.M1 == 3 ? 0.0f : f4 - ld2Var.getVideoTranscriptionProgress();
        l79 l79Var = tc2Var3.p;
        l79 l79Var2 = tc2Var3.n;
        boolean z = tc2Var3.b != f8;
        tc2Var3.b = f8;
        tc2Var3.c = f8;
        int o = lo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        tc2Var3.a = o;
        tc2Var3.e = videoTranscriptionProgress;
        tc2Var3.d = xtb.v(o, lo2.o(f8, (int) (Color.alpha(f8) * (xtb.I.o() ? 0.3f : 0.2f))));
        Paint paint = tc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            tc2Var3.f = paint;
        }
        paint.setColor(tc2Var3.a);
        tc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || tc2Var3.q == null) {
            int M3 = ol.M(f3);
            int i4 = tc2Var3.d;
            eg0 i0 = xtb.i0(M3, M3, M3, M3, 0, i4, i4);
            tc2Var3.q = i0;
            i0.setCallback(tc2Var3.r);
        }
        if (z) {
            l79Var2.a0 = true;
            l79Var2.L(tc2Var3.c, "Artboard Outlines");
            l79Var2.j();
            l79Var2.E(true);
            l79Var2.Q(0L);
            int alpha = Color.alpha(f8);
            tc2Var3.m = alpha;
            l79Var2.setAlpha(alpha);
            l79Var.a0 = true;
            l79Var.L(tc2Var3.c, "Artboard Outlines");
            l79Var.j();
            l79Var.E(true);
            l79Var.Q(0L);
            int alpha2 = Color.alpha(f8);
            tc2Var3.o = alpha2;
            l79Var.setAlpha(alpha2);
        }
        if (tc2Var3.g == null) {
            Paint paint2 = new Paint(1);
            tc2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            tc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        tc2Var3.g.setColor(f8);
        ld2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = ol.M(44.0f);
        ld2 ld2Var = this.a;
        canvas.translate(i, ld2Var.getMediaOffsetY() + M + ld2Var.kb + f);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        t87 t87Var = ld2Var.T5;
        if (t87Var.D == 0 || !t87Var.k.media_unread) {
            return;
        }
        xtb.S1.setColor(xtb.v0(t87Var.O3() ? xtb.tc : xtb.re, ld2Var.gc));
        canvas.drawCircle(ol.M(6.0f) + i + ld2Var.Q4, ld2Var.getMediaOffsetY() + ol.M(51.0f) + ld2Var.kb, ol.M(3.0f), xtb.S1);
    }

    public final void d(t87 t87Var, boolean z) {
        l87 l87Var;
        int M;
        o87 o87Var;
        ld2 ld2Var = this.a;
        ga9 ga9Var = ld2Var.O;
        int i = 0;
        ld2Var.I9 = (ld2Var.x6 || t87Var.k.fwd_from == null) ? false : true;
        ld2Var.y9 = (ld2Var.k6 && !t87Var.O3() && (t87Var.P1() < 0 || t87Var.P1() == 2666000)) || (((t87Var.o3() && t87Var.z4()) || (t87Var.y3() && t87Var.k.fwd_from.from_id == null)) && ((l87Var = ld2Var.M) == null || (l87Var.l & 4) != 0));
        if (ol.P1()) {
            int Q0 = ol.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - ol.M(i + 50);
            ld2Var.e7 = Math.min(ol.M(270.0f), M);
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - ol.M(i + 50);
            ld2Var.e7 = Math.min(ol.M(270.0f), M);
        }
        if (ld2Var.M != null) {
            ld2Var.e7 = M;
        }
        int w0 = ld2Var.w0(M, t87Var);
        ld2Var.setMessageObjectInternal(t87Var);
        ld2Var.v0 = ol.M(82.0f) + ld2Var.kb;
        if (ol.M(76.0f) + w0 >= (ld2Var.e7 - ld2Var.Q9) - ol.M(12.0f)) {
            ld2Var.v0 = ol.M(14.0f) + ld2Var.v0;
        }
        if (ld2Var.M != null && (o87Var = ld2Var.L) != null && o87Var.d.size() > 1) {
            if ((ld2Var.M.l & 4) == 0) {
                ld2Var.v0 -= ol.M(6.0f);
                ld2Var.X1 -= ol.M(6.0f);
            }
            if ((ld2Var.M.l & 8) == 0) {
                ld2Var.v0 -= ol.M(6.0f);
            }
        }
        if (ld2Var.J) {
            ld2Var.kb -= ol.M(1.0f);
        }
        ga9Var.getClass();
        ga9Var.o(M - ol.M(24.0f), 3);
        if (ga9Var.p) {
            return;
        }
        ga9Var.n = ol.M(12.0f) + ga9Var.m;
        ld2Var.Z2(t87Var);
        int i2 = ga9Var.o;
        if (i2 > ld2Var.e7) {
            ld2Var.e7 = i2;
        }
        if (ol.M(24.0f) + ga9Var.r + ld2Var.Q9 > ld2Var.e7) {
            ga9Var.n = ol.M(12.0f) + ga9Var.n;
            ga9Var.k -= ol.M(12.0f);
        }
        if (!t87Var.G0 && t87Var.z != null) {
            ga9Var.k = ol.M(14.0f) + ga9Var.k;
        }
        ld2Var.v0 += ga9Var.n;
    }

    public final void e(t87 t87Var, boolean z) {
        int min;
        ld2 ld2Var = this.a;
        ga9 ga9Var = ld2Var.O;
        boolean z2 = true;
        ld2Var.I9 = !ld2Var.x6;
        int i = 0;
        if ((!ld2Var.k6 || t87Var.O3() || (t87Var.P1() >= 0 && t87Var.P1() != 2666000)) && ((!t87Var.o3() || !t87Var.z4()) && ((!t87Var.y3() || t87Var.k.fwd_from.from_id != null) && (!ld2Var.b7 || t87Var.O3() || (!ld2Var.o6 && (!ld2Var.p6 || !ld2Var.Z6)))))) {
            z2 = false;
        }
        ld2Var.y9 = z2;
        if (ol.P1()) {
            int Q0 = ol.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - ol.M(i + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - ol.M(i + 50), ol.M(270.0f));
            ld2Var.e7 = min;
        }
        ld2Var.w0(min, t87Var);
        ld2Var.setMessageObjectInternal(t87Var);
        int M = ol.M(70.0f);
        int i2 = ld2Var.kb;
        ld2Var.v0 = M + i2;
        if (ld2Var.J) {
            ld2Var.kb = i2 - ol.M(1.0f);
        }
        ga9Var.getClass();
        ga9Var.o(min - ol.M(t87Var.O3() ? 32.0f : 24.0f), 3);
        if (ga9Var.p) {
            return;
        }
        ga9Var.n = ga9Var.m;
        if (TextUtils.isEmpty(t87Var.z)) {
            ga9Var.n = ol.M(12.0f) + ga9Var.n;
        } else {
            ga9Var.n = ol.M(8.0f) + ga9Var.n;
        }
        int i3 = ga9Var.o;
        if (i3 > ld2Var.e7) {
            ld2Var.e7 = i3;
        }
        int M2 = ol.M(6.0f) + ld2Var.Q9;
        if (t87.a4(t87Var.k) && !t87Var.m4()) {
            M2 -= ol.M(3.0f);
        } else if (t87Var.O3()) {
            M2 += ol.M(20.5f);
        }
        int extraTimeX = ld2Var.getExtraTimeX() + M2;
        if (!ld2Var.y2() && ga9Var.r + extraTimeX >= ld2Var.e7) {
            ga9Var.n = ol.M(12.0f) + ga9Var.n;
            ga9Var.k -= ol.M(12.0f);
        }
        ld2Var.v0 += ga9Var.n;
    }
}
