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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ic2 {
    public final yc2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ic2(yc2 yc2Var) {
        this.a = yc2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        a87 a87Var;
        yc2 yc2Var = this.a;
        oc2 oc2Var = yc2Var.D4;
        fd2 fd2Var = yc2Var.vb;
        RadialProgress2 radialProgress2 = yc2Var.Q0;
        if (yc2Var.Q5.O3()) {
            ctb.O2.setColor(ctb.v0(ctb.kc, yc2Var.dc));
            ctb.P2.setColor(ctb.v0(yc2Var.A2() ? ctb.dc : ctb.cc, yc2Var.dc));
            ctb.N2.setColor(ctb.v0(yc2Var.A2() ? ctb.mc : ctb.lc, yc2Var.dc));
            radialProgress2.d = ctb.v0((yc2Var.A2() || yc2Var.P3) ? ctb.ic : ctb.hc, yc2Var.dc);
        } else {
            tf9 tf9Var = yc2Var.o8;
            if (tf9Var == null || !yc2Var.R1) {
                ctb.O2.setColor(ctb.v0(ctb.ie, yc2Var.dc));
                ctb.P2.setColor(ctb.v0(yc2Var.A2() ? ctb.he : ctb.ge, yc2Var.dc));
                ctb.N2.setColor(ctb.v0(yc2Var.A2() ? ctb.ke : ctb.je, yc2Var.dc));
                radialProgress2.d = ctb.v0((yc2Var.A2() || yc2Var.P3) ? ctb.ae : ctb.Zd, yc2Var.dc);
            } else {
                ctb.O2.setColor(tf9Var.h());
                ctb.P2.setColor(ctb.b(ctb.v0(yc2Var.A2() ? ctb.he : ctb.ge, yc2Var.dc), yc2Var.o8.h()));
                ctb.N2.setColor(ctb.b(ctb.v0(yc2Var.A2() ? ctb.ke : ctb.je, yc2Var.dc), yc2Var.o8.h()));
                radialProgress2.d = ctb.b(ctb.v0((yc2Var.A2() || yc2Var.P3) ? ctb.ae : ctb.Zd, yc2Var.dc), yc2Var.o8.h());
                oc2 oc2Var2 = yc2Var.D4;
                int b = ctb.b(ctb.v0(ctb.le, yc2Var.dc), yc2Var.o8.h());
                int b2 = ctb.b(ctb.v0(ctb.me, yc2Var.dc), yc2Var.o8.h());
                int i = ctb.oe;
                oc2Var2.f(b, b2, ctb.b(ctb.v0(i, yc2Var.dc), yc2Var.o8.h()), ctb.b(ctb.v0(i, yc2Var.dc), yc2Var.o8.h()), ctb.b(ctb.v0(ctb.ne, yc2Var.dc), yc2Var.o8.h()));
            }
        }
        float f3 = fd2Var.x0 ? fd2Var.h0 : 0.0f;
        z67 z67Var = yc2Var.A2() ? yc2Var.M6 : yc2Var.L6;
        radialProgress2.i.B = z67Var;
        radialProgress2.j.B = z67Var;
        radialProgress2.I = 1.0f;
        if (yc2Var.O1 && (a87Var = yc2Var.Q5) != null && a87Var.t2() && yc2Var.Q5.o4()) {
            if (yc2Var.Q5.O0) {
                float f4 = yc2Var.Z9;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= yc2Var.Z9;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(yc2Var.O4 + f3 + this.e, yc2Var.getMediaOffsetY() + gl.M(13.0f) + yc2Var.hb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(yc2Var.Q5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                yc2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            yc2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = yc2Var.H4;
            if (fd2Var.x0) {
                f9 += fd2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = yc2Var.G4 + f3;
                canvas.saveLayerAlpha(f10, f9, (oc2Var.f - l3a.E) + f10 + gl.M(24.0f), gl.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(yc2Var.G4 + f3, f9);
            oc2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = yc2Var.O4 + f3 + this.g;
            float mediaOffsetY = yc2Var.getMediaOffsetY() + gl.M(35.0f) + yc2Var.hb;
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
        canvas.translate(f3 + yc2Var.O4, yc2Var.getMediaOffsetY() + gl.M(57.0f) + yc2Var.hb);
        yc2Var.L4.draw(canvas);
        canvas.restore();
        if (yc2Var.H3()) {
            if (yc2Var.Q5.O3()) {
                drawable = yc2Var.b2(yc2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = yc2Var.A2() ? ctb.d4 : ctb.c4;
            }
            int M = ((((int) f) + yc2Var.b7) - gl.M(yc2Var.Q5.D == 0 ? 58.0f : 48.0f)) - gl.M(yc2Var.R1 ? 18.0f : 0.0f);
            yc2Var.S3 = M;
            int M2 = ((int) f2) - gl.M(2.0f);
            yc2Var.T3 = M2;
            tf0.s(M, M2, drawable);
            float f13 = fd2Var.L1;
            if (f13 != 1.0f && fd2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (fd2Var.L1 == 1.0f || !fd2Var.i2) {
                return;
            }
            drawable.setAlpha(nr7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float S1;
        float f3;
        float f4;
        canvas.save();
        yc2 yc2Var = this.a;
        fd2 fd2Var = yc2Var.vb;
        int M = (gl.M(yc2Var.G ? 6.0f : 0.0f) + (yc2Var.getCurrentBackgroundRight() - yc2Var.getCurrentBackgroundLeft())) - gl.M((yc2Var.R1 ? 10 : 0) + 128);
        if (yc2Var.J4 == null) {
            hc2 hc2Var = new hc2(this, yc2Var, yc2Var.E4);
            yc2Var.J4 = hc2Var;
            a87 a87Var = yc2Var.Q5;
            TLRPC.Message message = a87Var.k;
            hc2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && x7c.p(a87Var), false);
            yc2Var.J4.w(x7c.o(yc2Var.Q5), false);
            yc2Var.J4.x(x7c.A(yc2Var.Q5), false);
        }
        if (yc2Var.R8 != 0) {
            this.b = gl.S1(mm9.v(21.0f, i, M), yc2Var.d9, 1.0f - yc2Var.getVideoTranscriptionProgress());
            S1 = gl.S1(gl.M(3.0f) + yc2Var.H4, yc2Var.e9 - gl.M(40.0f), 1.0f - yc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float v = mm9.v(21.0f, i, M);
            a87 a87Var2 = yc2Var.Q5;
            this.b = gl.S1(v, (a87Var2 == null || !a87Var2.O3()) ? yc2Var.v2() ? Math.min(yc2Var.getPhotoImage().w() + gl.M(8.0f), yc2Var.getCompactRight() - gl.M(32.0f)) : (gl.M(8.0f) + yc2Var.getCurrentBackgroundRight()) - (gl.M(40.0f) * f2) : (gl.M(28.0f) * f2) + (yc2Var.getCurrentBackgroundLeft() - gl.M(40.0f)), 1.0f - yc2Var.getVideoTranscriptionProgress());
            float M2 = (yc2Var.e7 + fd2Var.j0) - gl.M(28 - (yc2Var.K ? 2 : 0));
            n99 n99Var = yc2Var.O;
            if (!n99Var.p) {
                M2 -= n99Var.i(fd2Var.L1);
            }
            S1 = gl.S1(gl.M(3.0f) + yc2Var.H4, ((gl.S1(M2, (yc2Var.getMediaOffsetY() + (gl.M(44.0f) + yc2Var.hb)) - gl.M(1.7f), yc2Var.getVideoTranscriptionProgress()) + gl.M(1.7f)) - gl.M(12.0f)) - (yc2Var.Q5.O3() ? 0.0f : gl.M(28.0f) * f2), 1.0f - yc2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        hc2 hc2Var2 = yc2Var.J4;
        int i2 = (int) this.b;
        int i3 = (int) S1;
        int V1 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(30.0f), gl.M(32.0f));
        int V12 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(24.0f), gl.M(32.0f));
        int V13 = gl.V1(1.0f - yc2Var.getVideoTranscriptionProgress(), gl.M(8.0f), gl.M(16.0f));
        Rect rect = hc2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = V1 / 2.0f;
            float f6 = V13;
            float f7 = V12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            hc2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            hc2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + V1, i3 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        hc2Var2.E = min;
        hc2Var2.F = min << 1;
        hc2 hc2Var3 = yc2Var.J4;
        int f8 = yn2.f(yc2Var.M1 == 3 ? f4 : yc2Var.getVideoTranscriptionProgress(), ctb.v0(yc2Var.v2() ? ctb.Ta : ctb.Zc, yc2Var.dc), ctb.v0(yc2Var.Q5.O3() ? ctb.Jc : ctb.tk, yc2Var.dc));
        ctb.v0(ctb.y6, yc2Var.dc);
        yc2Var.Q5.N3();
        float videoTranscriptionProgress = yc2Var.M1 == 3 ? 0.0f : f4 - yc2Var.getVideoTranscriptionProgress();
        r69 r69Var = hc2Var3.p;
        r69 r69Var2 = hc2Var3.n;
        boolean z = hc2Var3.b != f8;
        hc2Var3.b = f8;
        hc2Var3.c = f8;
        int o = yn2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        hc2Var3.a = o;
        hc2Var3.e = videoTranscriptionProgress;
        hc2Var3.d = ctb.v(o, yn2.o(f8, (int) (Color.alpha(f8) * (ctb.I.o() ? 0.3f : 0.2f))));
        Paint paint = hc2Var3.f;
        if (paint == null) {
            paint = new Paint();
            hc2Var3.f = paint;
        }
        paint.setColor(hc2Var3.a);
        hc2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || hc2Var3.q == null) {
            int M3 = gl.M(f3);
            int i4 = hc2Var3.d;
            rf0 i0 = ctb.i0(M3, M3, M3, M3, 0, i4, i4);
            hc2Var3.q = i0;
            i0.setCallback(hc2Var3.r);
        }
        if (z) {
            r69Var2.a0 = true;
            r69Var2.L(hc2Var3.c, "Artboard Outlines");
            r69Var2.j();
            r69Var2.E(true);
            r69Var2.Q(0L);
            int alpha = Color.alpha(f8);
            hc2Var3.m = alpha;
            r69Var2.setAlpha(alpha);
            r69Var.a0 = true;
            r69Var.L(hc2Var3.c, "Artboard Outlines");
            r69Var.j();
            r69Var.E(true);
            r69Var.Q(0L);
            int alpha2 = Color.alpha(f8);
            hc2Var3.o = alpha2;
            r69Var.setAlpha(alpha2);
        }
        if (hc2Var3.g == null) {
            Paint paint2 = new Paint(1);
            hc2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            hc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        hc2Var3.g.setColor(f8);
        yc2Var.J4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = gl.M(44.0f);
        yc2 yc2Var = this.a;
        canvas.translate(i, yc2Var.getMediaOffsetY() + M + yc2Var.hb + f);
        yc2Var.L4.draw(canvas);
        canvas.restore();
        a87 a87Var = yc2Var.Q5;
        if (a87Var.D == 0 || !a87Var.k.media_unread) {
            return;
        }
        ctb.S1.setColor(ctb.v0(a87Var.O3() ? ctb.tc : ctb.re, yc2Var.dc));
        canvas.drawCircle(gl.M(6.0f) + i + yc2Var.N4, yc2Var.getMediaOffsetY() + gl.M(51.0f) + yc2Var.hb, gl.M(3.0f), ctb.S1);
    }

    public final void d(a87 a87Var, boolean z) {
        s77 s77Var;
        int M;
        v77 v77Var;
        yc2 yc2Var = this.a;
        n99 n99Var = yc2Var.O;
        int i = 0;
        yc2Var.F9 = (yc2Var.u6 || a87Var.k.fwd_from == null) ? false : true;
        yc2Var.v9 = (yc2Var.h6 && !a87Var.O3() && (a87Var.P1() < 0 || a87Var.P1() == 2666000)) || (((a87Var.o3() && a87Var.z4()) || (a87Var.y3() && a87Var.k.fwd_from.from_id == null)) && ((s77Var = yc2Var.M) == null || (s77Var.l & 4) != 0));
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - gl.M(i + 50);
            yc2Var.b7 = Math.min(gl.M(270.0f), M);
        } else {
            int parentWidth = yc2Var.getParentWidth();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - gl.M(i + 50);
            yc2Var.b7 = Math.min(gl.M(270.0f), M);
        }
        if (yc2Var.M != null) {
            yc2Var.b7 = M;
        }
        int v0 = yc2Var.v0(M, a87Var);
        yc2Var.setMessageObjectInternal(a87Var);
        yc2Var.v0 = gl.M(82.0f) + yc2Var.hb;
        if (gl.M(76.0f) + v0 >= (yc2Var.b7 - yc2Var.N9) - gl.M(12.0f)) {
            yc2Var.v0 = gl.M(14.0f) + yc2Var.v0;
        }
        if (yc2Var.M != null && (v77Var = yc2Var.L) != null && v77Var.d.size() > 1) {
            if ((yc2Var.M.l & 4) == 0) {
                yc2Var.v0 -= gl.M(6.0f);
                yc2Var.X1 -= gl.M(6.0f);
            }
            if ((yc2Var.M.l & 8) == 0) {
                yc2Var.v0 -= gl.M(6.0f);
            }
        }
        if (yc2Var.J) {
            yc2Var.hb -= gl.M(1.0f);
        }
        n99Var.getClass();
        n99Var.o(M - gl.M(24.0f), 3);
        if (n99Var.p) {
            return;
        }
        n99Var.n = gl.M(12.0f) + n99Var.m;
        yc2Var.Z2(a87Var);
        int i2 = n99Var.o;
        if (i2 > yc2Var.b7) {
            yc2Var.b7 = i2;
        }
        if (gl.M(24.0f) + n99Var.r + yc2Var.N9 > yc2Var.b7) {
            n99Var.n = gl.M(12.0f) + n99Var.n;
            n99Var.k -= gl.M(12.0f);
        }
        if (!a87Var.G0 && a87Var.z != null) {
            n99Var.k = gl.M(14.0f) + n99Var.k;
        }
        yc2Var.v0 += n99Var.n;
    }

    public final void e(a87 a87Var, boolean z) {
        int min;
        yc2 yc2Var = this.a;
        n99 n99Var = yc2Var.O;
        boolean z2 = true;
        yc2Var.F9 = !yc2Var.u6;
        int i = 0;
        if ((!yc2Var.h6 || a87Var.O3() || (a87Var.P1() >= 0 && a87Var.P1() != 2666000)) && ((!a87Var.o3() || !a87Var.z4()) && ((!a87Var.y3() || a87Var.k.fwd_from.from_id != null) && (!yc2Var.Y6 || a87Var.O3() || (!yc2Var.l6 && (!yc2Var.m6 || !yc2Var.W6)))))) {
            z2 = false;
        }
        yc2Var.v9 = z2;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - gl.M(i + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        } else {
            int parentWidth = yc2Var.getParentWidth();
            if (yc2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - gl.M(i + 50), gl.M(270.0f));
            yc2Var.b7 = min;
        }
        yc2Var.v0(min, a87Var);
        yc2Var.setMessageObjectInternal(a87Var);
        int M = gl.M(70.0f);
        int i2 = yc2Var.hb;
        yc2Var.v0 = M + i2;
        if (yc2Var.J) {
            yc2Var.hb = i2 - gl.M(1.0f);
        }
        n99Var.getClass();
        n99Var.o(min - gl.M(a87Var.O3() ? 32.0f : 24.0f), 3);
        if (n99Var.p) {
            return;
        }
        n99Var.n = n99Var.m;
        if (TextUtils.isEmpty(a87Var.z)) {
            n99Var.n = gl.M(12.0f) + n99Var.n;
        } else {
            n99Var.n = gl.M(8.0f) + n99Var.n;
        }
        int i3 = n99Var.o;
        if (i3 > yc2Var.b7) {
            yc2Var.b7 = i3;
        }
        int M2 = gl.M(6.0f) + yc2Var.N9;
        if (a87.a4(a87Var.k) && !a87Var.m4()) {
            M2 -= gl.M(3.0f);
        } else if (a87Var.O3()) {
            M2 += gl.M(20.5f);
        }
        int extraTimeX = yc2Var.getExtraTimeX() + M2;
        if (!yc2Var.y2() && n99Var.r + extraTimeX >= yc2Var.b7) {
            n99Var.n = gl.M(12.0f) + n99Var.n;
            n99Var.k -= gl.M(12.0f);
        }
        yc2Var.v0 += n99Var.n;
    }
}
