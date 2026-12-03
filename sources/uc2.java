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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        s87 s87Var;
        ld2 ld2Var = this.a;
        ad2 ad2Var = ld2Var.G4;
        sd2 sd2Var = ld2Var.yb;
        RadialProgress2 radialProgress2 = ld2Var.Q0;
        if (ld2Var.T5.O3()) {
            wtb.O2.setColor(wtb.v0(wtb.kc, ld2Var.gc));
            wtb.P2.setColor(wtb.v0(ld2Var.A2() ? wtb.dc : wtb.cc, ld2Var.gc));
            wtb.N2.setColor(wtb.v0(ld2Var.A2() ? wtb.mc : wtb.lc, ld2Var.gc));
            radialProgress2.d = wtb.v0((ld2Var.A2() || ld2Var.S3) ? wtb.ic : wtb.hc, ld2Var.gc);
        } else {
            jg9 jg9Var = ld2Var.r8;
            if (jg9Var == null || !ld2Var.R1) {
                wtb.O2.setColor(wtb.v0(wtb.ie, ld2Var.gc));
                wtb.P2.setColor(wtb.v0(ld2Var.A2() ? wtb.he : wtb.ge, ld2Var.gc));
                wtb.N2.setColor(wtb.v0(ld2Var.A2() ? wtb.ke : wtb.je, ld2Var.gc));
                radialProgress2.d = wtb.v0((ld2Var.A2() || ld2Var.S3) ? wtb.ae : wtb.Zd, ld2Var.gc);
            } else {
                wtb.O2.setColor(jg9Var.h());
                wtb.P2.setColor(wtb.b(wtb.v0(ld2Var.A2() ? wtb.he : wtb.ge, ld2Var.gc), ld2Var.r8.h()));
                wtb.N2.setColor(wtb.b(wtb.v0(ld2Var.A2() ? wtb.ke : wtb.je, ld2Var.gc), ld2Var.r8.h()));
                radialProgress2.d = wtb.b(wtb.v0((ld2Var.A2() || ld2Var.S3) ? wtb.ae : wtb.Zd, ld2Var.gc), ld2Var.r8.h());
                ad2 ad2Var2 = ld2Var.G4;
                int b = wtb.b(wtb.v0(wtb.le, ld2Var.gc), ld2Var.r8.h());
                int b2 = wtb.b(wtb.v0(wtb.me, ld2Var.gc), ld2Var.r8.h());
                int i = wtb.oe;
                ad2Var2.f(b, b2, wtb.b(wtb.v0(i, ld2Var.gc), ld2Var.r8.h()), wtb.b(wtb.v0(i, ld2Var.gc), ld2Var.r8.h()), wtb.b(wtb.v0(wtb.ne, ld2Var.gc), ld2Var.r8.h()));
            }
        }
        float f3 = sd2Var.x0 ? sd2Var.h0 : 0.0f;
        r77 r77Var = ld2Var.A2() ? ld2Var.P6 : ld2Var.O6;
        radialProgress2.i.B = r77Var;
        radialProgress2.j.B = r77Var;
        radialProgress2.I = 1.0f;
        if (ld2Var.O1 && (s87Var = ld2Var.T5) != null && s87Var.t2() && ld2Var.T5.o4()) {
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
                canvas.saveLayerAlpha(f10, f9, (ad2Var.f - b4a.E) + f10 + ol.M(24.0f), ol.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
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
                float A = ig4.A(1.0f, f12, 0.3f, 0.7f);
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
                drawable = ld2Var.A2() ? wtb.d4 : wtb.c4;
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
            drawable.setAlpha(ds7.d4);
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
            s87 s87Var = ld2Var.T5;
            TLRPC.Message message = s87Var.k;
            tc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && r8c.p(s87Var), false);
            ld2Var.M4.w(r8c.o(ld2Var.T5), false);
            ld2Var.M4.x(r8c.A(ld2Var.T5), false);
        }
        if (ld2Var.U8 != 0) {
            this.b = ol.S1(cn9.w(21.0f, i, M), ld2Var.g9, 1.0f - ld2Var.getVideoTranscriptionProgress());
            S1 = ol.S1(ol.M(3.0f) + ld2Var.K4, ld2Var.h9 - ol.M(40.0f), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float w = cn9.w(21.0f, i, M);
            s87 s87Var2 = ld2Var.T5;
            this.b = ol.S1(w, (s87Var2 == null || !s87Var2.O3()) ? ld2Var.v2() ? Math.min(ld2Var.getPhotoImage().w() + ol.M(8.0f), ld2Var.getCompactRight() - ol.M(32.0f)) : (ol.M(8.0f) + ld2Var.getCurrentBackgroundRight()) - (ol.M(40.0f) * f2) : (ol.M(28.0f) * f2) + (ld2Var.getCurrentBackgroundLeft() - ol.M(40.0f)), 1.0f - ld2Var.getVideoTranscriptionProgress());
            float M2 = (ld2Var.h7 + sd2Var.j0) - ol.M(28 - (ld2Var.K ? 2 : 0));
            fa9 fa9Var = ld2Var.O;
            if (!fa9Var.p) {
                M2 -= fa9Var.i(sd2Var.L1);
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
        int f8 = lo2.f(ld2Var.M1 == 3 ? f4 : ld2Var.getVideoTranscriptionProgress(), wtb.v0(ld2Var.v2() ? wtb.Ta : wtb.Zc, ld2Var.gc), wtb.v0(ld2Var.T5.O3() ? wtb.Jc : wtb.tk, ld2Var.gc));
        wtb.v0(wtb.y6, ld2Var.gc);
        ld2Var.T5.N3();
        float videoTranscriptionProgress = ld2Var.M1 == 3 ? 0.0f : f4 - ld2Var.getVideoTranscriptionProgress();
        k79 k79Var = tc2Var3.p;
        k79 k79Var2 = tc2Var3.n;
        boolean z = tc2Var3.b != f8;
        tc2Var3.b = f8;
        tc2Var3.c = f8;
        int o = lo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        tc2Var3.a = o;
        tc2Var3.e = videoTranscriptionProgress;
        tc2Var3.d = wtb.v(o, lo2.o(f8, (int) (Color.alpha(f8) * (wtb.I.o() ? 0.3f : 0.2f))));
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
            eg0 i0 = wtb.i0(M3, M3, M3, M3, 0, i4, i4);
            tc2Var3.q = i0;
            i0.setCallback(tc2Var3.r);
        }
        if (z) {
            k79Var2.a0 = true;
            k79Var2.M(tc2Var3.c, "Artboard Outlines");
            k79Var2.j();
            k79Var2.F(true);
            k79Var2.R(0L);
            int alpha = Color.alpha(f8);
            tc2Var3.m = alpha;
            k79Var2.setAlpha(alpha);
            k79Var.a0 = true;
            k79Var.M(tc2Var3.c, "Artboard Outlines");
            k79Var.j();
            k79Var.F(true);
            k79Var.R(0L);
            int alpha2 = Color.alpha(f8);
            tc2Var3.o = alpha2;
            k79Var.setAlpha(alpha2);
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
        s87 s87Var = ld2Var.T5;
        if (s87Var.D == 0 || !s87Var.k.media_unread) {
            return;
        }
        wtb.S1.setColor(wtb.v0(s87Var.O3() ? wtb.tc : wtb.re, ld2Var.gc));
        canvas.drawCircle(ol.M(6.0f) + i + ld2Var.Q4, ld2Var.getMediaOffsetY() + ol.M(51.0f) + ld2Var.kb, ol.M(3.0f), wtb.S1);
    }

    public final void d(s87 s87Var, boolean z) {
        k87 k87Var;
        int M;
        n87 n87Var;
        ld2 ld2Var = this.a;
        fa9 fa9Var = ld2Var.O;
        int i = 0;
        ld2Var.I9 = (ld2Var.x6 || s87Var.k.fwd_from == null) ? false : true;
        ld2Var.y9 = (ld2Var.k6 && !s87Var.O3() && (s87Var.P1() < 0 || s87Var.P1() == 2666000)) || (((s87Var.o3() && s87Var.z4()) || (s87Var.y3() && s87Var.k.fwd_from.from_id == null)) && ((k87Var = ld2Var.M) == null || (k87Var.l & 4) != 0));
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
        int w0 = ld2Var.w0(M, s87Var);
        ld2Var.setMessageObjectInternal(s87Var);
        ld2Var.v0 = ol.M(82.0f) + ld2Var.kb;
        if (ol.M(76.0f) + w0 >= (ld2Var.e7 - ld2Var.Q9) - ol.M(12.0f)) {
            ld2Var.v0 = ol.M(14.0f) + ld2Var.v0;
        }
        if (ld2Var.M != null && (n87Var = ld2Var.L) != null && n87Var.d.size() > 1) {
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
        fa9Var.getClass();
        fa9Var.o(M - ol.M(24.0f), 3);
        if (fa9Var.p) {
            return;
        }
        fa9Var.n = ol.M(12.0f) + fa9Var.m;
        ld2Var.Z2(s87Var);
        int i2 = fa9Var.o;
        if (i2 > ld2Var.e7) {
            ld2Var.e7 = i2;
        }
        if (ol.M(24.0f) + fa9Var.r + ld2Var.Q9 > ld2Var.e7) {
            fa9Var.n = ol.M(12.0f) + fa9Var.n;
            fa9Var.k -= ol.M(12.0f);
        }
        if (!s87Var.G0 && s87Var.z != null) {
            fa9Var.k = ol.M(14.0f) + fa9Var.k;
        }
        ld2Var.v0 += fa9Var.n;
    }

    public final void e(s87 s87Var, boolean z) {
        int min;
        ld2 ld2Var = this.a;
        fa9 fa9Var = ld2Var.O;
        boolean z2 = true;
        ld2Var.I9 = !ld2Var.x6;
        int i = 0;
        if ((!ld2Var.k6 || s87Var.O3() || (s87Var.P1() >= 0 && s87Var.P1() != 2666000)) && ((!s87Var.o3() || !s87Var.z4()) && ((!s87Var.y3() || s87Var.k.fwd_from.from_id != null) && (!ld2Var.b7 || s87Var.O3() || (!ld2Var.o6 && (!ld2Var.p6 || !ld2Var.Z6)))))) {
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
        ld2Var.w0(min, s87Var);
        ld2Var.setMessageObjectInternal(s87Var);
        int M = ol.M(70.0f);
        int i2 = ld2Var.kb;
        ld2Var.v0 = M + i2;
        if (ld2Var.J) {
            ld2Var.kb = i2 - ol.M(1.0f);
        }
        fa9Var.getClass();
        fa9Var.o(min - ol.M(s87Var.O3() ? 32.0f : 24.0f), 3);
        if (fa9Var.p) {
            return;
        }
        fa9Var.n = fa9Var.m;
        if (TextUtils.isEmpty(s87Var.z)) {
            fa9Var.n = ol.M(12.0f) + fa9Var.n;
        } else {
            fa9Var.n = ol.M(8.0f) + fa9Var.n;
        }
        int i3 = fa9Var.o;
        if (i3 > ld2Var.e7) {
            ld2Var.e7 = i3;
        }
        int M2 = ol.M(6.0f) + ld2Var.Q9;
        if (s87.a4(s87Var.k) && !s87Var.m4()) {
            M2 -= ol.M(3.0f);
        } else if (s87Var.O3()) {
            M2 += ol.M(20.5f);
        }
        int extraTimeX = ld2Var.getExtraTimeX() + M2;
        if (!ld2Var.y2() && fa9Var.r + extraTimeX >= ld2Var.e7) {
            fa9Var.n = ol.M(12.0f) + fa9Var.n;
            fa9Var.k -= ol.M(12.0f);
        }
        ld2Var.v0 += fa9Var.n;
    }
}
