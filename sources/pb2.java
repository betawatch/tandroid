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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pb2 {
    public final fc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public pb2(fc2 fc2Var) {
        this.a = fc2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        a77 a77Var;
        fc2 fc2Var = this.a;
        vb2 vb2Var = fc2Var.D4;
        mc2 mc2Var = fc2Var.vb;
        RadialProgress2 radialProgress2 = fc2Var.Q0;
        if (fc2Var.Q5.O3()) {
            xrb.O2.setColor(xrb.v0(xrb.kc, fc2Var.dc));
            xrb.P2.setColor(xrb.v0(fc2Var.A2() ? xrb.dc : xrb.cc, fc2Var.dc));
            xrb.N2.setColor(xrb.v0(fc2Var.A2() ? xrb.mc : xrb.lc, fc2Var.dc));
            radialProgress2.d = xrb.v0((fc2Var.A2() || fc2Var.P3) ? xrb.ic : xrb.hc, fc2Var.dc);
        } else {
            qe9 qe9Var = fc2Var.o8;
            if (qe9Var == null || !fc2Var.R1) {
                xrb.O2.setColor(xrb.v0(xrb.ie, fc2Var.dc));
                xrb.P2.setColor(xrb.v0(fc2Var.A2() ? xrb.he : xrb.ge, fc2Var.dc));
                xrb.N2.setColor(xrb.v0(fc2Var.A2() ? xrb.ke : xrb.je, fc2Var.dc));
                radialProgress2.d = xrb.v0((fc2Var.A2() || fc2Var.P3) ? xrb.ae : xrb.Zd, fc2Var.dc);
            } else {
                xrb.O2.setColor(qe9Var.h());
                xrb.P2.setColor(xrb.b(xrb.v0(fc2Var.A2() ? xrb.he : xrb.ge, fc2Var.dc), fc2Var.o8.h()));
                xrb.N2.setColor(xrb.b(xrb.v0(fc2Var.A2() ? xrb.ke : xrb.je, fc2Var.dc), fc2Var.o8.h()));
                radialProgress2.d = xrb.b(xrb.v0((fc2Var.A2() || fc2Var.P3) ? xrb.ae : xrb.Zd, fc2Var.dc), fc2Var.o8.h());
                vb2 vb2Var2 = fc2Var.D4;
                int b = xrb.b(xrb.v0(xrb.le, fc2Var.dc), fc2Var.o8.h());
                int b2 = xrb.b(xrb.v0(xrb.me, fc2Var.dc), fc2Var.o8.h());
                int i = xrb.oe;
                vb2Var2.f(b, b2, xrb.b(xrb.v0(i, fc2Var.dc), fc2Var.o8.h()), xrb.b(xrb.v0(i, fc2Var.dc), fc2Var.o8.h()), xrb.b(xrb.v0(xrb.ne, fc2Var.dc), fc2Var.o8.h()));
            }
        }
        float f3 = mc2Var.x0 ? mc2Var.h0 : 0.0f;
        a67 a67Var = fc2Var.A2() ? fc2Var.M6 : fc2Var.L6;
        radialProgress2.i.B = a67Var;
        radialProgress2.j.B = a67Var;
        radialProgress2.I = 1.0f;
        if (fc2Var.O1 && (a77Var = fc2Var.Q5) != null && a77Var.t2() && fc2Var.Q5.o4()) {
            if (fc2Var.Q5.O0) {
                float f4 = fc2Var.Z9;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= fc2Var.Z9;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(fc2Var.O4 + f3 + this.e, fc2Var.getMediaOffsetY() + hl.M(13.0f) + fc2Var.hb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(fc2Var.Q5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                fc2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            fc2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = fc2Var.H4;
            if (mc2Var.x0) {
                f9 += mc2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = fc2Var.G4 + f3;
                canvas.saveLayerAlpha(f10, f9, (vb2Var.f - j2a.E) + f10 + hl.M(24.0f), hl.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(fc2Var.G4 + f3, f9);
            vb2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = fc2Var.O4 + f3 + this.g;
            float mediaOffsetY = fc2Var.getMediaOffsetY() + hl.M(35.0f) + fc2Var.hb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = se4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + fc2Var.O4, fc2Var.getMediaOffsetY() + hl.M(57.0f) + fc2Var.hb);
        fc2Var.L4.draw(canvas);
        canvas.restore();
        if (fc2Var.H3()) {
            if (fc2Var.Q5.O3()) {
                drawable = fc2Var.b2(fc2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = fc2Var.A2() ? xrb.d4 : xrb.c4;
            }
            int M = ((((int) f) + fc2Var.b7) - hl.M(fc2Var.Q5.D == 0 ? 58.0f : 48.0f)) - hl.M(fc2Var.R1 ? 18.0f : 0.0f);
            fc2Var.S3 = M;
            int M2 = ((int) f2) - hl.M(2.0f);
            fc2Var.T3 = M2;
            jf0.s(M, M2, drawable);
            float f13 = mc2Var.L1;
            if (f13 != 1.0f && mc2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (mc2Var.L1 == 1.0f || !mc2Var.i2) {
                return;
            }
            drawable.setAlpha(lq7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float S1;
        float f3;
        float f4;
        canvas.save();
        fc2 fc2Var = this.a;
        mc2 mc2Var = fc2Var.vb;
        int M = (hl.M(fc2Var.G ? 6.0f : 0.0f) + (fc2Var.getCurrentBackgroundRight() - fc2Var.getCurrentBackgroundLeft())) - hl.M((fc2Var.R1 ? 10 : 0) + 128);
        if (fc2Var.J4 == null) {
            ob2 ob2Var = new ob2(this, fc2Var, fc2Var.E4);
            fc2Var.J4 = ob2Var;
            a77 a77Var = fc2Var.Q5;
            TLRPC.Message message = a77Var.k;
            ob2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && s6c.p(a77Var), false);
            fc2Var.J4.w(s6c.o(fc2Var.Q5), false);
            fc2Var.J4.x(s6c.A(fc2Var.Q5), false);
        }
        if (fc2Var.R8 != 0) {
            this.b = hl.S1(jl9.v(21.0f, i, M), fc2Var.d9, 1.0f - fc2Var.getVideoTranscriptionProgress());
            S1 = hl.S1(hl.M(3.0f) + fc2Var.H4, fc2Var.e9 - hl.M(40.0f), 1.0f - fc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float v = jl9.v(21.0f, i, M);
            a77 a77Var2 = fc2Var.Q5;
            this.b = hl.S1(v, (a77Var2 == null || !a77Var2.O3()) ? fc2Var.v2() ? Math.min(fc2Var.getPhotoImage().w() + hl.M(8.0f), fc2Var.getCompactRight() - hl.M(32.0f)) : (hl.M(8.0f) + fc2Var.getCurrentBackgroundRight()) - (hl.M(40.0f) * f2) : (hl.M(28.0f) * f2) + (fc2Var.getCurrentBackgroundLeft() - hl.M(40.0f)), 1.0f - fc2Var.getVideoTranscriptionProgress());
            float M2 = (fc2Var.e7 + mc2Var.j0) - hl.M(28 - (fc2Var.K ? 2 : 0));
            l89 l89Var = fc2Var.O;
            if (!l89Var.p) {
                M2 -= l89Var.i(mc2Var.L1);
            }
            S1 = hl.S1(hl.M(3.0f) + fc2Var.H4, ((hl.S1(M2, (fc2Var.getMediaOffsetY() + (hl.M(44.0f) + fc2Var.hb)) - hl.M(1.7f), fc2Var.getVideoTranscriptionProgress()) + hl.M(1.7f)) - hl.M(12.0f)) - (fc2Var.Q5.O3() ? 0.0f : hl.M(28.0f) * f2), 1.0f - fc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        ob2 ob2Var2 = fc2Var.J4;
        int i2 = (int) this.b;
        int i3 = (int) S1;
        int V1 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(30.0f), hl.M(32.0f));
        int V12 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(24.0f), hl.M(32.0f));
        int V13 = hl.V1(1.0f - fc2Var.getVideoTranscriptionProgress(), hl.M(8.0f), hl.M(16.0f));
        Rect rect = ob2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = V1 / 2.0f;
            float f6 = V13;
            float f7 = V12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            ob2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            ob2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + V1, i3 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        ob2Var2.E = min;
        ob2Var2.F = min << 1;
        ob2 ob2Var3 = fc2Var.J4;
        int f8 = fn2.f(fc2Var.M1 == 3 ? f4 : fc2Var.getVideoTranscriptionProgress(), xrb.v0(fc2Var.v2() ? xrb.Ta : xrb.Zc, fc2Var.dc), xrb.v0(fc2Var.Q5.O3() ? xrb.Jc : xrb.tk, fc2Var.dc));
        xrb.v0(xrb.y6, fc2Var.dc);
        fc2Var.Q5.N3();
        float videoTranscriptionProgress = fc2Var.M1 == 3 ? 0.0f : f4 - fc2Var.getVideoTranscriptionProgress();
        p59 p59Var = ob2Var3.p;
        p59 p59Var2 = ob2Var3.n;
        boolean z = ob2Var3.b != f8;
        ob2Var3.b = f8;
        ob2Var3.c = f8;
        int o = fn2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        ob2Var3.a = o;
        ob2Var3.e = videoTranscriptionProgress;
        ob2Var3.d = xrb.v(o, fn2.o(f8, (int) (Color.alpha(f8) * (xrb.I.o() ? 0.3f : 0.2f))));
        Paint paint = ob2Var3.f;
        if (paint == null) {
            paint = new Paint();
            ob2Var3.f = paint;
        }
        paint.setColor(ob2Var3.a);
        ob2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || ob2Var3.q == null) {
            int M3 = hl.M(f3);
            int i4 = ob2Var3.d;
            hf0 i0 = xrb.i0(M3, M3, M3, M3, 0, i4, i4);
            ob2Var3.q = i0;
            i0.setCallback(ob2Var3.r);
        }
        if (z) {
            p59Var2.a0 = true;
            p59Var2.L(ob2Var3.c, "Artboard Outlines");
            p59Var2.j();
            p59Var2.E(true);
            p59Var2.Q(0L);
            int alpha = Color.alpha(f8);
            ob2Var3.m = alpha;
            p59Var2.setAlpha(alpha);
            p59Var.a0 = true;
            p59Var.L(ob2Var3.c, "Artboard Outlines");
            p59Var.j();
            p59Var.E(true);
            p59Var.Q(0L);
            int alpha2 = Color.alpha(f8);
            ob2Var3.o = alpha2;
            p59Var.setAlpha(alpha2);
        }
        if (ob2Var3.g == null) {
            Paint paint2 = new Paint(1);
            ob2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            ob2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        ob2Var3.g.setColor(f8);
        fc2Var.J4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = hl.M(44.0f);
        fc2 fc2Var = this.a;
        canvas.translate(i, fc2Var.getMediaOffsetY() + M + fc2Var.hb + f);
        fc2Var.L4.draw(canvas);
        canvas.restore();
        a77 a77Var = fc2Var.Q5;
        if (a77Var.D == 0 || !a77Var.k.media_unread) {
            return;
        }
        xrb.S1.setColor(xrb.v0(a77Var.O3() ? xrb.tc : xrb.re, fc2Var.dc));
        canvas.drawCircle(hl.M(6.0f) + i + fc2Var.N4, fc2Var.getMediaOffsetY() + hl.M(51.0f) + fc2Var.hb, hl.M(3.0f), xrb.S1);
    }

    public final void d(a77 a77Var, boolean z) {
        s67 s67Var;
        int M;
        v67 v67Var;
        fc2 fc2Var = this.a;
        l89 l89Var = fc2Var.O;
        int i = 0;
        fc2Var.F9 = (fc2Var.u6 || a77Var.k.fwd_from == null) ? false : true;
        fc2Var.v9 = (fc2Var.h6 && !a77Var.O3() && (a77Var.P1() < 0 || a77Var.P1() == 2666000)) || (((a77Var.o3() && a77Var.z4()) || (a77Var.y3() && a77Var.k.fwd_from.from_id == null)) && ((s67Var = fc2Var.M) == null || (s67Var.l & 4) != 0));
        if (hl.P1()) {
            int Q0 = hl.Q0();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - hl.M(i + 50);
            fc2Var.b7 = Math.min(hl.M(270.0f), M);
        } else {
            int parentWidth = fc2Var.getParentWidth();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - hl.M(i + 50);
            fc2Var.b7 = Math.min(hl.M(270.0f), M);
        }
        if (fc2Var.M != null) {
            fc2Var.b7 = M;
        }
        int w0 = fc2Var.w0(M, a77Var);
        fc2Var.setMessageObjectInternal(a77Var);
        fc2Var.v0 = hl.M(82.0f) + fc2Var.hb;
        if (hl.M(76.0f) + w0 >= (fc2Var.b7 - fc2Var.N9) - hl.M(12.0f)) {
            fc2Var.v0 = hl.M(14.0f) + fc2Var.v0;
        }
        if (fc2Var.M != null && (v67Var = fc2Var.L) != null && v67Var.d.size() > 1) {
            if ((fc2Var.M.l & 4) == 0) {
                fc2Var.v0 -= hl.M(6.0f);
                fc2Var.X1 -= hl.M(6.0f);
            }
            if ((fc2Var.M.l & 8) == 0) {
                fc2Var.v0 -= hl.M(6.0f);
            }
        }
        if (fc2Var.J) {
            fc2Var.hb -= hl.M(1.0f);
        }
        l89Var.getClass();
        l89Var.o(M - hl.M(24.0f), 3);
        if (l89Var.p) {
            return;
        }
        l89Var.n = hl.M(12.0f) + l89Var.m;
        fc2Var.Z2(a77Var);
        int i2 = l89Var.o;
        if (i2 > fc2Var.b7) {
            fc2Var.b7 = i2;
        }
        if (hl.M(24.0f) + l89Var.r + fc2Var.N9 > fc2Var.b7) {
            l89Var.n = hl.M(12.0f) + l89Var.n;
            l89Var.k -= hl.M(12.0f);
        }
        if (!a77Var.G0 && a77Var.z != null) {
            l89Var.k = hl.M(14.0f) + l89Var.k;
        }
        fc2Var.v0 += l89Var.n;
    }

    public final void e(a77 a77Var, boolean z) {
        int min;
        fc2 fc2Var = this.a;
        l89 l89Var = fc2Var.O;
        boolean z2 = true;
        fc2Var.F9 = !fc2Var.u6;
        int i = 0;
        if ((!fc2Var.h6 || a77Var.O3() || (a77Var.P1() >= 0 && a77Var.P1() != 2666000)) && ((!a77Var.o3() || !a77Var.z4()) && ((!a77Var.y3() || a77Var.k.fwd_from.from_id != null) && (!fc2Var.Y6 || a77Var.O3() || (!fc2Var.l6 && (!fc2Var.m6 || !fc2Var.W6)))))) {
            z2 = false;
        }
        fc2Var.v9 = z2;
        if (hl.P1()) {
            int Q0 = hl.Q0();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - hl.M(i + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        } else {
            int parentWidth = fc2Var.getParentWidth();
            if (fc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - hl.M(i + 50), hl.M(270.0f));
            fc2Var.b7 = min;
        }
        fc2Var.w0(min, a77Var);
        fc2Var.setMessageObjectInternal(a77Var);
        int M = hl.M(70.0f);
        int i2 = fc2Var.hb;
        fc2Var.v0 = M + i2;
        if (fc2Var.J) {
            fc2Var.hb = i2 - hl.M(1.0f);
        }
        l89Var.getClass();
        l89Var.o(min - hl.M(a77Var.O3() ? 32.0f : 24.0f), 3);
        if (l89Var.p) {
            return;
        }
        l89Var.n = l89Var.m;
        if (TextUtils.isEmpty(a77Var.z)) {
            l89Var.n = hl.M(12.0f) + l89Var.n;
        } else {
            l89Var.n = hl.M(8.0f) + l89Var.n;
        }
        int i3 = l89Var.o;
        if (i3 > fc2Var.b7) {
            fc2Var.b7 = i3;
        }
        int M2 = hl.M(6.0f) + fc2Var.N9;
        if (a77.a4(a77Var.k) && !a77Var.m4()) {
            M2 -= hl.M(3.0f);
        } else if (a77Var.O3()) {
            M2 += hl.M(20.5f);
        }
        int extraTimeX = fc2Var.getExtraTimeX() + M2;
        if (!fc2Var.y2() && l89Var.r + extraTimeX >= fc2Var.b7) {
            l89Var.n = hl.M(12.0f) + l89Var.n;
            l89Var.k -= hl.M(12.0f);
        }
        fc2Var.v0 += l89Var.n;
    }
}
