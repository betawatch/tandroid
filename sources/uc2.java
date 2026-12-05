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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        e97 e97Var;
        ld2 ld2Var = this.a;
        ad2 ad2Var = ld2Var.G4;
        sd2 sd2Var = ld2Var.yb;
        RadialProgress2 radialProgress2 = ld2Var.Q0;
        if (ld2Var.T5.P3()) {
            lvb.O2.setColor(lvb.v0(lvb.kc, ld2Var.gc));
            lvb.P2.setColor(lvb.v0(ld2Var.A2() ? lvb.dc : lvb.cc, ld2Var.gc));
            lvb.N2.setColor(lvb.v0(ld2Var.A2() ? lvb.mc : lvb.lc, ld2Var.gc));
            radialProgress2.d = lvb.v0((ld2Var.A2() || ld2Var.S3) ? lvb.ic : lvb.hc, ld2Var.gc);
        } else {
            ph9 ph9Var = ld2Var.r8;
            if (ph9Var == null || !ld2Var.R1) {
                lvb.O2.setColor(lvb.v0(lvb.ie, ld2Var.gc));
                lvb.P2.setColor(lvb.v0(ld2Var.A2() ? lvb.he : lvb.ge, ld2Var.gc));
                lvb.N2.setColor(lvb.v0(ld2Var.A2() ? lvb.ke : lvb.je, ld2Var.gc));
                radialProgress2.d = lvb.v0((ld2Var.A2() || ld2Var.S3) ? lvb.ae : lvb.Zd, ld2Var.gc);
            } else {
                lvb.O2.setColor(ph9Var.h());
                lvb.P2.setColor(lvb.b(lvb.v0(ld2Var.A2() ? lvb.he : lvb.ge, ld2Var.gc), ld2Var.r8.h()));
                lvb.N2.setColor(lvb.b(lvb.v0(ld2Var.A2() ? lvb.ke : lvb.je, ld2Var.gc), ld2Var.r8.h()));
                radialProgress2.d = lvb.b(lvb.v0((ld2Var.A2() || ld2Var.S3) ? lvb.ae : lvb.Zd, ld2Var.gc), ld2Var.r8.h());
                ad2 ad2Var2 = ld2Var.G4;
                int b = lvb.b(lvb.v0(lvb.le, ld2Var.gc), ld2Var.r8.h());
                int b2 = lvb.b(lvb.v0(lvb.me, ld2Var.gc), ld2Var.r8.h());
                int i = lvb.oe;
                ad2Var2.f(b, b2, lvb.b(lvb.v0(i, ld2Var.gc), ld2Var.r8.h()), lvb.b(lvb.v0(i, ld2Var.gc), ld2Var.r8.h()), lvb.b(lvb.v0(lvb.ne, ld2Var.gc), ld2Var.r8.h()));
            }
        }
        float f3 = sd2Var.x0 ? sd2Var.h0 : 0.0f;
        d87 d87Var = ld2Var.A2() ? ld2Var.P6 : ld2Var.O6;
        radialProgress2.i.B = d87Var;
        radialProgress2.j.B = d87Var;
        radialProgress2.I = 1.0f;
        if (ld2Var.O1 && (e97Var = ld2Var.T5) != null && e97Var.u2() && ld2Var.T5.p4()) {
            if (ld2Var.T5.O0) {
                float f4 = ld2Var.ca;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= ld2Var.ca;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(ld2Var.R4 + f3 + this.e, ld2Var.getMediaOffsetY() + pl.M(13.0f) + ld2Var.kb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(ld2Var.T5);
        float f5 = this.h;
        if (H) {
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
                canvas.saveLayerAlpha(f10, f9, (ad2Var.f - k5a.E) + f10 + pl.M(24.0f), pl.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(ld2Var.J4 + f3, f9);
            ad2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = ld2Var.R4 + f3 + this.g;
            float mediaOffsetY = ld2Var.getMediaOffsetY() + pl.M(35.0f) + ld2Var.kb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = tg4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + ld2Var.R4, ld2Var.getMediaOffsetY() + pl.M(57.0f) + ld2Var.kb);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        if (ld2Var.I3()) {
            if (ld2Var.T5.P3()) {
                drawable = ld2Var.b2(ld2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = ld2Var.A2() ? lvb.d4 : lvb.c4;
            }
            int M = ((((int) f) + ld2Var.e7) - pl.M(ld2Var.T5.D == 0 ? 58.0f : 48.0f)) - pl.M(ld2Var.R1 ? 18.0f : 0.0f);
            ld2Var.V3 = M;
            int M2 = ((int) f2) - pl.M(2.0f);
            ld2Var.W3 = M2;
            hg0.s(M, M2, drawable);
            float f13 = sd2Var.L1;
            if (f13 != 1.0f && sd2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (sd2Var.L1 == 1.0f || !sd2Var.i2) {
                return;
            }
            drawable.setAlpha(rt7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float T1;
        float f3;
        float f4;
        canvas.save();
        ld2 ld2Var = this.a;
        sd2 sd2Var = ld2Var.yb;
        int M = (pl.M(ld2Var.G ? 6.0f : 0.0f) + (ld2Var.getCurrentBackgroundRight() - ld2Var.getCurrentBackgroundLeft())) - pl.M((ld2Var.R1 ? 10 : 0) + 128);
        if (ld2Var.M4 == null) {
            tc2 tc2Var = new tc2(this, ld2Var, ld2Var.H4);
            ld2Var.M4 = tc2Var;
            e97 e97Var = ld2Var.T5;
            TLRPC.Message message = e97Var.k;
            tc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && gac.p(e97Var), false);
            ld2Var.M4.w(gac.o(ld2Var.T5), false);
            ld2Var.M4.x(gac.A(ld2Var.T5), false);
        }
        if (ld2Var.U8 != 0) {
            this.b = pl.T1(io9.v(21.0f, i, M), ld2Var.g9, 1.0f - ld2Var.getVideoTranscriptionProgress());
            T1 = pl.T1(pl.M(3.0f) + ld2Var.K4, ld2Var.h9 - pl.M(40.0f), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float v = io9.v(21.0f, i, M);
            e97 e97Var2 = ld2Var.T5;
            this.b = pl.T1(v, (e97Var2 == null || !e97Var2.P3()) ? ld2Var.v2() ? Math.min(ld2Var.getPhotoImage().w() + pl.M(8.0f), ld2Var.getCompactRight() - pl.M(32.0f)) : (pl.M(8.0f) + ld2Var.getCurrentBackgroundRight()) - (pl.M(40.0f) * f2) : (pl.M(28.0f) * f2) + (ld2Var.getCurrentBackgroundLeft() - pl.M(40.0f)), 1.0f - ld2Var.getVideoTranscriptionProgress());
            float M2 = (ld2Var.h7 + sd2Var.j0) - pl.M(28 - (ld2Var.K ? 2 : 0));
            ob9 ob9Var = ld2Var.O;
            if (!ob9Var.p) {
                M2 -= ob9Var.i(sd2Var.L1);
            }
            T1 = pl.T1(pl.M(3.0f) + ld2Var.K4, ((pl.T1(M2, (ld2Var.getMediaOffsetY() + (pl.M(44.0f) + ld2Var.kb)) - pl.M(1.7f), ld2Var.getVideoTranscriptionProgress()) + pl.M(1.7f)) - pl.M(12.0f)) - (ld2Var.T5.P3() ? 0.0f : pl.M(28.0f) * f2), 1.0f - ld2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        tc2 tc2Var2 = ld2Var.M4;
        int i2 = (int) this.b;
        int i3 = (int) T1;
        int W1 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(30.0f), pl.M(32.0f));
        int W12 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(24.0f), pl.M(32.0f));
        int W13 = pl.W1(1.0f - ld2Var.getVideoTranscriptionProgress(), pl.M(8.0f), pl.M(16.0f));
        Rect rect = tc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = W1 / 2.0f;
            float f6 = W13;
            float f7 = W12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            tc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            tc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + W1, i3 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        tc2Var2.E = min;
        tc2Var2.F = min << 1;
        tc2 tc2Var3 = ld2Var.M4;
        int f8 = mo2.f(ld2Var.M1 == 3 ? f4 : ld2Var.getVideoTranscriptionProgress(), lvb.v0(ld2Var.v2() ? lvb.Ta : lvb.Zc, ld2Var.gc), lvb.v0(ld2Var.T5.P3() ? lvb.Jc : lvb.tk, ld2Var.gc));
        lvb.v0(lvb.y6, ld2Var.gc);
        ld2Var.T5.O3();
        float videoTranscriptionProgress = ld2Var.M1 == 3 ? 0.0f : f4 - ld2Var.getVideoTranscriptionProgress();
        u89 u89Var = tc2Var3.p;
        u89 u89Var2 = tc2Var3.n;
        boolean z = tc2Var3.b != f8;
        tc2Var3.b = f8;
        tc2Var3.c = f8;
        int o = mo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        tc2Var3.a = o;
        tc2Var3.e = videoTranscriptionProgress;
        tc2Var3.d = lvb.v(o, mo2.o(f8, (int) (Color.alpha(f8) * (lvb.I.o() ? 0.3f : 0.2f))));
        Paint paint = tc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            tc2Var3.f = paint;
        }
        paint.setColor(tc2Var3.a);
        tc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || tc2Var3.q == null) {
            int M3 = pl.M(f3);
            int i4 = tc2Var3.d;
            fg0 i0 = lvb.i0(M3, M3, M3, M3, 0, i4, i4);
            tc2Var3.q = i0;
            i0.setCallback(tc2Var3.r);
        }
        if (z) {
            u89Var2.a0 = true;
            u89Var2.M(tc2Var3.c, "Artboard Outlines");
            u89Var2.j();
            u89Var2.F(true);
            u89Var2.R(0L);
            int alpha = Color.alpha(f8);
            tc2Var3.m = alpha;
            u89Var2.setAlpha(alpha);
            u89Var.a0 = true;
            u89Var.M(tc2Var3.c, "Artboard Outlines");
            u89Var.j();
            u89Var.F(true);
            u89Var.R(0L);
            int alpha2 = Color.alpha(f8);
            tc2Var3.o = alpha2;
            u89Var.setAlpha(alpha2);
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
        int M = pl.M(44.0f);
        ld2 ld2Var = this.a;
        canvas.translate(i, ld2Var.getMediaOffsetY() + M + ld2Var.kb + f);
        ld2Var.O4.draw(canvas);
        canvas.restore();
        e97 e97Var = ld2Var.T5;
        if (e97Var.D == 0 || !e97Var.k.media_unread) {
            return;
        }
        lvb.S1.setColor(lvb.v0(e97Var.P3() ? lvb.tc : lvb.re, ld2Var.gc));
        canvas.drawCircle(pl.M(6.0f) + i + ld2Var.Q4, ld2Var.getMediaOffsetY() + pl.M(51.0f) + ld2Var.kb, pl.M(3.0f), lvb.S1);
    }

    public final void d(e97 e97Var, boolean z) {
        w87 w87Var;
        int M;
        z87 z87Var;
        ld2 ld2Var = this.a;
        ob9 ob9Var = ld2Var.O;
        int i = 0;
        ld2Var.I9 = (ld2Var.x6 || e97Var.k.fwd_from == null) ? false : true;
        ld2Var.y9 = (ld2Var.k6 && !e97Var.P3() && (e97Var.Q1() < 0 || e97Var.Q1() == 2666000)) || (((e97Var.p3() && e97Var.A4()) || (e97Var.z3() && e97Var.k.fwd_from.from_id == null)) && ((w87Var = ld2Var.M) == null || (w87Var.l & 4) != 0));
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - pl.M(i + 50);
            ld2Var.e7 = Math.min(pl.M(270.0f), M);
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - pl.M(i + 50);
            ld2Var.e7 = Math.min(pl.M(270.0f), M);
        }
        if (ld2Var.M != null) {
            ld2Var.e7 = M;
        }
        int v0 = ld2Var.v0(M, e97Var);
        ld2Var.setMessageObjectInternal(e97Var);
        ld2Var.v0 = pl.M(82.0f) + ld2Var.kb;
        if (pl.M(76.0f) + v0 >= (ld2Var.e7 - ld2Var.Q9) - pl.M(12.0f)) {
            ld2Var.v0 = pl.M(14.0f) + ld2Var.v0;
        }
        if (ld2Var.M != null && (z87Var = ld2Var.L) != null && z87Var.d.size() > 1) {
            if ((ld2Var.M.l & 4) == 0) {
                ld2Var.v0 -= pl.M(6.0f);
                ld2Var.X1 -= pl.M(6.0f);
            }
            if ((ld2Var.M.l & 8) == 0) {
                ld2Var.v0 -= pl.M(6.0f);
            }
        }
        if (ld2Var.J) {
            ld2Var.kb -= pl.M(1.0f);
        }
        ob9Var.getClass();
        ob9Var.o(M - pl.M(24.0f), 3);
        if (ob9Var.p) {
            return;
        }
        ob9Var.n = pl.M(12.0f) + ob9Var.m;
        ld2Var.Z2(e97Var);
        int i2 = ob9Var.o;
        if (i2 > ld2Var.e7) {
            ld2Var.e7 = i2;
        }
        if (pl.M(24.0f) + ob9Var.r + ld2Var.Q9 > ld2Var.e7) {
            ob9Var.n = pl.M(12.0f) + ob9Var.n;
            ob9Var.k -= pl.M(12.0f);
        }
        if (!e97Var.G0 && e97Var.z != null) {
            ob9Var.k = pl.M(14.0f) + ob9Var.k;
        }
        ld2Var.v0 += ob9Var.n;
    }

    public final void e(e97 e97Var, boolean z) {
        int min;
        ld2 ld2Var = this.a;
        ob9 ob9Var = ld2Var.O;
        boolean z2 = true;
        ld2Var.I9 = !ld2Var.x6;
        int i = 0;
        if ((!ld2Var.k6 || e97Var.P3() || (e97Var.Q1() >= 0 && e97Var.Q1() != 2666000)) && ((!e97Var.p3() || !e97Var.A4()) && ((!e97Var.z3() || e97Var.k.fwd_from.from_id != null) && (!ld2Var.b7 || e97Var.P3() || (!ld2Var.o6 && (!ld2Var.p6 || !ld2Var.Z6)))))) {
            z2 = false;
        }
        ld2Var.y9 = z2;
        if (pl.Q1()) {
            int Q0 = pl.Q0();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - pl.M(i + 50), pl.M(270.0f));
            ld2Var.e7 = min;
        } else {
            int parentWidth = ld2Var.getParentWidth();
            if (ld2Var.a7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - pl.M(i + 50), pl.M(270.0f));
            ld2Var.e7 = min;
        }
        ld2Var.v0(min, e97Var);
        ld2Var.setMessageObjectInternal(e97Var);
        int M = pl.M(70.0f);
        int i2 = ld2Var.kb;
        ld2Var.v0 = M + i2;
        if (ld2Var.J) {
            ld2Var.kb = i2 - pl.M(1.0f);
        }
        ob9Var.getClass();
        ob9Var.o(min - pl.M(e97Var.P3() ? 32.0f : 24.0f), 3);
        if (ob9Var.p) {
            return;
        }
        ob9Var.n = ob9Var.m;
        if (TextUtils.isEmpty(e97Var.z)) {
            ob9Var.n = pl.M(12.0f) + ob9Var.n;
        } else {
            ob9Var.n = pl.M(8.0f) + ob9Var.n;
        }
        int i3 = ob9Var.o;
        if (i3 > ld2Var.e7) {
            ld2Var.e7 = i3;
        }
        int M2 = pl.M(6.0f) + ld2Var.Q9;
        if (e97.b4(e97Var.k) && !e97Var.n4()) {
            M2 -= pl.M(3.0f);
        } else if (e97Var.P3()) {
            M2 += pl.M(20.5f);
        }
        int extraTimeX = ld2Var.getExtraTimeX() + M2;
        if (!ld2Var.y2() && ob9Var.r + extraTimeX >= ld2Var.e7) {
            ob9Var.n = pl.M(12.0f) + ob9Var.n;
            ob9Var.k -= pl.M(12.0f);
        }
        ld2Var.v0 += ob9Var.n;
    }
}
