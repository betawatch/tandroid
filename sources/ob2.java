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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ob2 {
    public final ec2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ob2(ec2 ec2Var) {
        this.a = ec2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        y57 y57Var;
        ec2 ec2Var = this.a;
        ub2 ub2Var = ec2Var.D4;
        lc2 lc2Var = ec2Var.vb;
        RadialProgress2 radialProgress2 = ec2Var.Q0;
        if (ec2Var.Q5.O3()) {
            pqb.O2.setColor(pqb.v0(pqb.kc, ec2Var.dc));
            pqb.P2.setColor(pqb.v0(ec2Var.A2() ? pqb.dc : pqb.cc, ec2Var.dc));
            pqb.N2.setColor(pqb.v0(ec2Var.A2() ? pqb.mc : pqb.lc, ec2Var.dc));
            radialProgress2.d = pqb.v0((ec2Var.A2() || ec2Var.P3) ? pqb.ic : pqb.hc, ec2Var.dc);
        } else {
            id9 id9Var = ec2Var.o8;
            if (id9Var == null || !ec2Var.R1) {
                pqb.O2.setColor(pqb.v0(pqb.ie, ec2Var.dc));
                pqb.P2.setColor(pqb.v0(ec2Var.A2() ? pqb.he : pqb.ge, ec2Var.dc));
                pqb.N2.setColor(pqb.v0(ec2Var.A2() ? pqb.ke : pqb.je, ec2Var.dc));
                radialProgress2.d = pqb.v0((ec2Var.A2() || ec2Var.P3) ? pqb.ae : pqb.Zd, ec2Var.dc);
            } else {
                pqb.O2.setColor(id9Var.h());
                pqb.P2.setColor(pqb.b(pqb.v0(ec2Var.A2() ? pqb.he : pqb.ge, ec2Var.dc), ec2Var.o8.h()));
                pqb.N2.setColor(pqb.b(pqb.v0(ec2Var.A2() ? pqb.ke : pqb.je, ec2Var.dc), ec2Var.o8.h()));
                radialProgress2.d = pqb.b(pqb.v0((ec2Var.A2() || ec2Var.P3) ? pqb.ae : pqb.Zd, ec2Var.dc), ec2Var.o8.h());
                ub2 ub2Var2 = ec2Var.D4;
                int b = pqb.b(pqb.v0(pqb.le, ec2Var.dc), ec2Var.o8.h());
                int b2 = pqb.b(pqb.v0(pqb.me, ec2Var.dc), ec2Var.o8.h());
                int i = pqb.oe;
                ub2Var2.f(b, b2, pqb.b(pqb.v0(i, ec2Var.dc), ec2Var.o8.h()), pqb.b(pqb.v0(i, ec2Var.dc), ec2Var.o8.h()), pqb.b(pqb.v0(pqb.ne, ec2Var.dc), ec2Var.o8.h()));
            }
        }
        float f3 = lc2Var.x0 ? lc2Var.h0 : 0.0f;
        y47 y47Var = ec2Var.A2() ? ec2Var.M6 : ec2Var.L6;
        radialProgress2.i.B = y47Var;
        radialProgress2.j.B = y47Var;
        radialProgress2.I = 1.0f;
        if (ec2Var.O1 && (y57Var = ec2Var.Q5) != null && y57Var.t2() && ec2Var.Q5.o4()) {
            if (ec2Var.Q5.O0) {
                float f4 = ec2Var.Z9;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= ec2Var.Z9;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(ec2Var.O4 + f3 + this.e, ec2Var.getMediaOffsetY() + gl.M(13.0f) + ec2Var.hb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(ec2Var.Q5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                ec2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            ec2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = ec2Var.H4;
            if (lc2Var.x0) {
                f9 += lc2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = ec2Var.G4 + f3;
                canvas.saveLayerAlpha(f10, f9, (ub2Var.f - c1a.E) + f10 + gl.M(24.0f), gl.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(ec2Var.G4 + f3, f9);
            ub2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = ec2Var.O4 + f3 + this.g;
            float mediaOffsetY = ec2Var.getMediaOffsetY() + gl.M(35.0f) + ec2Var.hb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = me4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + ec2Var.O4, ec2Var.getMediaOffsetY() + gl.M(57.0f) + ec2Var.hb);
        ec2Var.L4.draw(canvas);
        canvas.restore();
        if (ec2Var.H3()) {
            if (ec2Var.Q5.O3()) {
                drawable = ec2Var.b2(ec2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = ec2Var.A2() ? pqb.d4 : pqb.c4;
            }
            int M = ((((int) f) + ec2Var.b7) - gl.M(ec2Var.Q5.D == 0 ? 58.0f : 48.0f)) - gl.M(ec2Var.R1 ? 18.0f : 0.0f);
            ec2Var.S3 = M;
            int M2 = ((int) f2) - gl.M(2.0f);
            ec2Var.T3 = M2;
            jf0.u(M, M2, drawable);
            float f13 = lc2Var.L1;
            if (f13 != 1.0f && lc2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (lc2Var.L1 == 1.0f || !lc2Var.i2) {
                return;
            }
            drawable.setAlpha(ep7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float S1;
        float f3;
        float f4;
        canvas.save();
        ec2 ec2Var = this.a;
        lc2 lc2Var = ec2Var.vb;
        int M = (gl.M(ec2Var.G ? 6.0f : 0.0f) + (ec2Var.getCurrentBackgroundRight() - ec2Var.getCurrentBackgroundLeft())) - gl.M((ec2Var.R1 ? 10 : 0) + 128);
        if (ec2Var.J4 == null) {
            nb2 nb2Var = new nb2(this, ec2Var, ec2Var.E4);
            ec2Var.J4 = nb2Var;
            y57 y57Var = ec2Var.Q5;
            TLRPC.Message message = y57Var.k;
            nb2Var.v(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && l5c.n(y57Var), false);
            ec2Var.J4.t(l5c.m(ec2Var.Q5), false);
            ec2Var.J4.u(l5c.x(ec2Var.Q5), false);
        }
        if (ec2Var.R8 != 0) {
            this.b = gl.S1(ck9.w(21.0f, i, M), ec2Var.d9, 1.0f - ec2Var.getVideoTranscriptionProgress());
            S1 = gl.S1(gl.M(3.0f) + ec2Var.H4, ec2Var.e9 - gl.M(40.0f), 1.0f - ec2Var.getVideoTranscriptionProgress());
            this.c = S1;
        } else {
            float w = ck9.w(21.0f, i, M);
            y57 y57Var2 = ec2Var.Q5;
            this.b = gl.S1(w, (y57Var2 == null || !y57Var2.O3()) ? ec2Var.v2() ? Math.min(ec2Var.getPhotoImage().w() + gl.M(8.0f), ec2Var.getCompactRight() - gl.M(32.0f)) : (gl.M(8.0f) + ec2Var.getCurrentBackgroundRight()) - (gl.M(40.0f) * f2) : (gl.M(28.0f) * f2) + (ec2Var.getCurrentBackgroundLeft() - gl.M(40.0f)), 1.0f - ec2Var.getVideoTranscriptionProgress());
            float M2 = (ec2Var.e7 + lc2Var.j0) - gl.M(28 - (ec2Var.K ? 2 : 0));
            f79 f79Var = ec2Var.O;
            if (!f79Var.p) {
                M2 -= f79Var.i(lc2Var.L1);
            }
            S1 = gl.S1(gl.M(3.0f) + ec2Var.H4, ((gl.S1(M2, (ec2Var.getMediaOffsetY() + (gl.M(44.0f) + ec2Var.hb)) - gl.M(1.7f), ec2Var.getVideoTranscriptionProgress()) + gl.M(1.7f)) - gl.M(12.0f)) - (ec2Var.Q5.O3() ? 0.0f : gl.M(28.0f) * f2), 1.0f - ec2Var.getVideoTranscriptionProgress());
            this.c = S1;
        }
        nb2 nb2Var2 = ec2Var.J4;
        int i2 = (int) this.b;
        int i3 = (int) S1;
        int V1 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(30.0f), gl.M(32.0f));
        int V12 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(24.0f), gl.M(32.0f));
        int V13 = gl.V1(1.0f - ec2Var.getVideoTranscriptionProgress(), gl.M(8.0f), gl.M(16.0f));
        Rect rect = nb2Var2.u;
        if (V1 == rect.width() && V12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = V1 / 2.0f;
            float f6 = V13;
            float f7 = V12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            nb2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            nb2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + V1, i3 + V12);
        int min = Math.min(Math.min(V1, V12) / 2, V13);
        nb2Var2.E = min;
        nb2Var2.F = min << 1;
        nb2 nb2Var3 = ec2Var.J4;
        int f8 = en2.f(ec2Var.M1 == 3 ? f4 : ec2Var.getVideoTranscriptionProgress(), pqb.v0(ec2Var.v2() ? pqb.Ta : pqb.Zc, ec2Var.dc), pqb.v0(ec2Var.Q5.O3() ? pqb.Jc : pqb.tk, ec2Var.dc));
        pqb.v0(pqb.y6, ec2Var.dc);
        ec2Var.Q5.N3();
        float videoTranscriptionProgress = ec2Var.M1 == 3 ? 0.0f : f4 - ec2Var.getVideoTranscriptionProgress();
        j49 j49Var = nb2Var3.p;
        j49 j49Var2 = nb2Var3.n;
        boolean z = nb2Var3.b != f8;
        nb2Var3.b = f8;
        nb2Var3.c = f8;
        int o = en2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        nb2Var3.a = o;
        nb2Var3.e = videoTranscriptionProgress;
        nb2Var3.d = pqb.v(o, en2.o(f8, (int) (Color.alpha(f8) * (pqb.I.o() ? 0.3f : 0.2f))));
        Paint paint = nb2Var3.f;
        if (paint == null) {
            paint = new Paint();
            nb2Var3.f = paint;
        }
        paint.setColor(nb2Var3.a);
        nb2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || nb2Var3.q == null) {
            int M3 = gl.M(f3);
            int i4 = nb2Var3.d;
            hf0 i0 = pqb.i0(M3, M3, M3, M3, 0, i4, i4);
            nb2Var3.q = i0;
            i0.setCallback(nb2Var3.r);
        }
        if (z) {
            j49Var2.a0 = true;
            j49Var2.L(nb2Var3.c, "Artboard Outlines");
            j49Var2.j();
            j49Var2.E(true);
            j49Var2.Q(0L);
            int alpha = Color.alpha(f8);
            nb2Var3.m = alpha;
            j49Var2.setAlpha(alpha);
            j49Var.a0 = true;
            j49Var.L(nb2Var3.c, "Artboard Outlines");
            j49Var.j();
            j49Var.E(true);
            j49Var.Q(0L);
            int alpha2 = Color.alpha(f8);
            nb2Var3.o = alpha2;
            j49Var.setAlpha(alpha2);
        }
        if (nb2Var3.g == null) {
            Paint paint2 = new Paint(1);
            nb2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            nb2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        nb2Var3.g.setColor(f8);
        ec2Var.J4.f(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = gl.M(44.0f);
        ec2 ec2Var = this.a;
        canvas.translate(i, ec2Var.getMediaOffsetY() + M + ec2Var.hb + f);
        ec2Var.L4.draw(canvas);
        canvas.restore();
        y57 y57Var = ec2Var.Q5;
        if (y57Var.D == 0 || !y57Var.k.media_unread) {
            return;
        }
        pqb.S1.setColor(pqb.v0(y57Var.O3() ? pqb.tc : pqb.re, ec2Var.dc));
        canvas.drawCircle(gl.M(6.0f) + i + ec2Var.N4, ec2Var.getMediaOffsetY() + gl.M(51.0f) + ec2Var.hb, gl.M(3.0f), pqb.S1);
    }

    public final void d(y57 y57Var, boolean z) {
        q57 q57Var;
        int M;
        t57 t57Var;
        ec2 ec2Var = this.a;
        f79 f79Var = ec2Var.O;
        int i = 0;
        ec2Var.F9 = (ec2Var.u6 || y57Var.k.fwd_from == null) ? false : true;
        ec2Var.v9 = (ec2Var.h6 && !y57Var.O3() && (y57Var.P1() < 0 || y57Var.P1() == 2666000)) || (((y57Var.o3() && y57Var.z4()) || (y57Var.y3() && y57Var.k.fwd_from.from_id == null)) && ((q57Var = ec2Var.M) == null || (q57Var.l & 4) != 0));
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - gl.M(i + 50);
            ec2Var.b7 = Math.min(gl.M(270.0f), M);
        } else {
            int parentWidth = ec2Var.getParentWidth();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - gl.M(i + 50);
            ec2Var.b7 = Math.min(gl.M(270.0f), M);
        }
        if (ec2Var.M != null) {
            ec2Var.b7 = M;
        }
        int w0 = ec2Var.w0(M, y57Var);
        ec2Var.setMessageObjectInternal(y57Var);
        ec2Var.v0 = gl.M(82.0f) + ec2Var.hb;
        if (gl.M(76.0f) + w0 >= (ec2Var.b7 - ec2Var.N9) - gl.M(12.0f)) {
            ec2Var.v0 = gl.M(14.0f) + ec2Var.v0;
        }
        if (ec2Var.M != null && (t57Var = ec2Var.L) != null && t57Var.d.size() > 1) {
            if ((ec2Var.M.l & 4) == 0) {
                ec2Var.v0 -= gl.M(6.0f);
                ec2Var.X1 -= gl.M(6.0f);
            }
            if ((ec2Var.M.l & 8) == 0) {
                ec2Var.v0 -= gl.M(6.0f);
            }
        }
        if (ec2Var.J) {
            ec2Var.hb -= gl.M(1.0f);
        }
        f79Var.getClass();
        f79Var.o(M - gl.M(24.0f), 3);
        if (f79Var.p) {
            return;
        }
        f79Var.n = gl.M(12.0f) + f79Var.m;
        ec2Var.Z2(y57Var);
        int i2 = f79Var.o;
        if (i2 > ec2Var.b7) {
            ec2Var.b7 = i2;
        }
        if (gl.M(24.0f) + f79Var.r + ec2Var.N9 > ec2Var.b7) {
            f79Var.n = gl.M(12.0f) + f79Var.n;
            f79Var.k -= gl.M(12.0f);
        }
        if (!y57Var.G0 && y57Var.z != null) {
            f79Var.k = gl.M(14.0f) + f79Var.k;
        }
        ec2Var.v0 += f79Var.n;
    }

    public final void e(y57 y57Var, boolean z) {
        int min;
        ec2 ec2Var = this.a;
        f79 f79Var = ec2Var.O;
        boolean z2 = true;
        ec2Var.F9 = !ec2Var.u6;
        int i = 0;
        if ((!ec2Var.h6 || y57Var.O3() || (y57Var.P1() >= 0 && y57Var.P1() != 2666000)) && ((!y57Var.o3() || !y57Var.z4()) && ((!y57Var.y3() || y57Var.k.fwd_from.from_id != null) && (!ec2Var.Y6 || y57Var.O3() || (!ec2Var.l6 && (!ec2Var.m6 || !ec2Var.W6)))))) {
            z2 = false;
        }
        ec2Var.v9 = z2;
        if (gl.P1()) {
            int Q0 = gl.Q0();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - gl.M(i + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        } else {
            int parentWidth = ec2Var.getParentWidth();
            if (ec2Var.X6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - gl.M(i + 50), gl.M(270.0f));
            ec2Var.b7 = min;
        }
        ec2Var.w0(min, y57Var);
        ec2Var.setMessageObjectInternal(y57Var);
        int M = gl.M(70.0f);
        int i2 = ec2Var.hb;
        ec2Var.v0 = M + i2;
        if (ec2Var.J) {
            ec2Var.hb = i2 - gl.M(1.0f);
        }
        f79Var.getClass();
        f79Var.o(min - gl.M(y57Var.O3() ? 32.0f : 24.0f), 3);
        if (f79Var.p) {
            return;
        }
        f79Var.n = f79Var.m;
        if (TextUtils.isEmpty(y57Var.z)) {
            f79Var.n = gl.M(12.0f) + f79Var.n;
        } else {
            f79Var.n = gl.M(8.0f) + f79Var.n;
        }
        int i3 = f79Var.o;
        if (i3 > ec2Var.b7) {
            ec2Var.b7 = i3;
        }
        int M2 = gl.M(6.0f) + ec2Var.N9;
        if (y57.a4(y57Var.k) && !y57Var.m4()) {
            M2 -= gl.M(3.0f);
        } else if (y57Var.O3()) {
            M2 += gl.M(20.5f);
        }
        int extraTimeX = ec2Var.getExtraTimeX() + M2;
        if (!ec2Var.y2() && f79Var.r + extraTimeX >= ec2Var.b7) {
            f79Var.n = gl.M(12.0f) + f79Var.n;
            f79Var.k -= gl.M(12.0f);
        }
        ec2Var.v0 += f79Var.n;
    }
}
