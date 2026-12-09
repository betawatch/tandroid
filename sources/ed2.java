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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ed2 {
    public final vd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ed2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        pa7 pa7Var;
        vd2 vd2Var = this.a;
        kd2 kd2Var = vd2Var.F4;
        ce2 ce2Var = vd2Var.xb;
        RadialProgress2 radialProgress2 = vd2Var.P0;
        if (vd2Var.S5.P3()) {
            nwb.O2.setColor(nwb.w0(nwb.kc, vd2Var.fc));
            nwb.P2.setColor(nwb.w0(vd2Var.y2() ? nwb.dc : nwb.cc, vd2Var.fc));
            nwb.N2.setColor(nwb.w0(vd2Var.y2() ? nwb.mc : nwb.lc, vd2Var.fc));
            radialProgress2.d = nwb.w0((vd2Var.y2() || vd2Var.R3) ? nwb.ic : nwb.hc, vd2Var.fc);
        } else {
            dj9 dj9Var = vd2Var.q8;
            if (dj9Var == null || !vd2Var.Q1) {
                nwb.O2.setColor(nwb.w0(nwb.ie, vd2Var.fc));
                nwb.P2.setColor(nwb.w0(vd2Var.y2() ? nwb.he : nwb.ge, vd2Var.fc));
                nwb.N2.setColor(nwb.w0(vd2Var.y2() ? nwb.ke : nwb.je, vd2Var.fc));
                radialProgress2.d = nwb.w0((vd2Var.y2() || vd2Var.R3) ? nwb.ae : nwb.Zd, vd2Var.fc);
            } else {
                nwb.O2.setColor(dj9Var.h());
                nwb.P2.setColor(nwb.b(nwb.w0(vd2Var.y2() ? nwb.he : nwb.ge, vd2Var.fc), vd2Var.q8.h()));
                nwb.N2.setColor(nwb.b(nwb.w0(vd2Var.y2() ? nwb.ke : nwb.je, vd2Var.fc), vd2Var.q8.h()));
                radialProgress2.d = nwb.b(nwb.w0((vd2Var.y2() || vd2Var.R3) ? nwb.ae : nwb.Zd, vd2Var.fc), vd2Var.q8.h());
                kd2 kd2Var2 = vd2Var.F4;
                int b = nwb.b(nwb.w0(nwb.le, vd2Var.fc), vd2Var.q8.h());
                int b2 = nwb.b(nwb.w0(nwb.me, vd2Var.fc), vd2Var.q8.h());
                int i = nwb.oe;
                kd2Var2.f(b, b2, nwb.b(nwb.w0(i, vd2Var.fc), vd2Var.q8.h()), nwb.b(nwb.w0(i, vd2Var.fc), vd2Var.q8.h()), nwb.b(nwb.w0(nwb.ne, vd2Var.fc), vd2Var.q8.h()));
            }
        }
        float f3 = ce2Var.x0 ? ce2Var.h0 : 0.0f;
        n97 n97Var = vd2Var.y2() ? vd2Var.O6 : vd2Var.N6;
        radialProgress2.i.B = n97Var;
        radialProgress2.j.B = n97Var;
        radialProgress2.I = 1.0f;
        if (vd2Var.N1 && (pa7Var = vd2Var.S5) != null && pa7Var.u2() && vd2Var.S5.p4()) {
            if (vd2Var.S5.O0) {
                float f4 = vd2Var.ba;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= vd2Var.ba;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(vd2Var.Q4 + f3 + this.e, vd2Var.getMediaOffsetY() + bm.M(13.0f) + vd2Var.jb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.z().H(vd2Var.S5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                vd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            vd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = vd2Var.J4;
            if (ce2Var.x0) {
                f9 += ce2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = vd2Var.I4 + f3;
                canvas.saveLayerAlpha(f10, f9, (kd2Var.f - o6a.E) + f10 + bm.M(24.0f), bm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(vd2Var.I4 + f3, f9);
            kd2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = vd2Var.Q4 + f3 + this.g;
            float mediaOffsetY = vd2Var.getMediaOffsetY() + bm.M(35.0f) + vd2Var.jb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = bh4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + vd2Var.Q4, vd2Var.getMediaOffsetY() + bm.M(57.0f) + vd2Var.jb);
        vd2Var.N4.draw(canvas);
        canvas.restore();
        if (vd2Var.F3()) {
            if (vd2Var.S5.P3()) {
                drawable = vd2Var.a2(vd2Var.y2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = vd2Var.y2() ? nwb.d4 : nwb.c4;
            }
            int M = ((((int) f) + vd2Var.d7) - bm.M(vd2Var.S5.D == 0 ? 58.0f : 48.0f)) - bm.M(vd2Var.Q1 ? 18.0f : 0.0f);
            vd2Var.U3 = M;
            int M2 = ((int) f2) - bm.M(2.0f);
            vd2Var.V3 = M2;
            rg0.r(M, M2, drawable);
            float f13 = ce2Var.L1;
            if (f13 != 1.0f && ce2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (ce2Var.L1 == 1.0f || !ce2Var.i2) {
                return;
            }
            drawable.setAlpha(dv7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float U1;
        float f3;
        float f4;
        canvas.save();
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        int M = (bm.M(vd2Var.F ? 6.0f : 0.0f) + (vd2Var.getCurrentBackgroundRight() - vd2Var.getCurrentBackgroundLeft())) - bm.M((vd2Var.Q1 ? 10 : 0) + 128);
        if (vd2Var.L4 == null) {
            dd2 dd2Var = new dd2(this, vd2Var, vd2Var.G4);
            vd2Var.L4 = dd2Var;
            pa7 pa7Var = vd2Var.S5;
            TLRPC.Message message = pa7Var.k;
            dd2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && gbc.p(pa7Var), false);
            vd2Var.L4.w(gbc.o(vd2Var.S5), false);
            vd2Var.L4.x(gbc.A(vd2Var.S5), false);
        }
        if (vd2Var.T8 != 0) {
            this.b = bm.U1(op9.w(21.0f, i, M), vd2Var.f9, 1.0f - vd2Var.getVideoTranscriptionProgress());
            U1 = bm.U1(bm.M(3.0f) + vd2Var.J4, vd2Var.g9 - bm.M(40.0f), 1.0f - vd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = op9.w(21.0f, i, M);
            pa7 pa7Var2 = vd2Var.S5;
            this.b = bm.U1(w, (pa7Var2 == null || !pa7Var2.P3()) ? vd2Var.t2() ? Math.min(vd2Var.getPhotoImage().w() + bm.M(8.0f), vd2Var.getCompactRight() - bm.M(32.0f)) : (bm.M(8.0f) + vd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2) : (bm.M(28.0f) * f2) + (vd2Var.getCurrentBackgroundLeft() - bm.M(40.0f)), 1.0f - vd2Var.getVideoTranscriptionProgress());
            float M2 = (vd2Var.g7 + ce2Var.j0) - bm.M(28 - (vd2Var.J ? 2 : 0));
            cd9 cd9Var = vd2Var.N;
            if (!cd9Var.p) {
                M2 -= cd9Var.i(ce2Var.L1);
            }
            U1 = bm.U1(bm.M(3.0f) + vd2Var.J4, ((bm.U1(M2, (vd2Var.getMediaOffsetY() + (bm.M(44.0f) + vd2Var.jb)) - bm.M(1.7f), vd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f)) - bm.M(12.0f)) - (vd2Var.S5.P3() ? 0.0f : bm.M(28.0f) * f2), 1.0f - vd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        dd2 dd2Var2 = vd2Var.L4;
        int i2 = (int) this.b;
        int i3 = (int) U1;
        int X1 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int X12 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int X13 = bm.X1(1.0f - vd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = dd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = X1 / 2.0f;
            float f6 = X13;
            float f7 = X12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            dd2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            dd2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + X1, i3 + X12);
        int min = Math.min(Math.min(X1, X12) / 2, X13);
        dd2Var2.E = min;
        dd2Var2.F = min << 1;
        dd2 dd2Var3 = vd2Var.L4;
        int f8 = vo2.f(vd2Var.L1 == 3 ? f4 : vd2Var.getVideoTranscriptionProgress(), nwb.w0(vd2Var.t2() ? nwb.Ta : nwb.Zc, vd2Var.fc), nwb.w0(vd2Var.S5.P3() ? nwb.Jc : nwb.rk, vd2Var.fc));
        nwb.w0(nwb.y6, vd2Var.fc);
        vd2Var.S5.O3();
        float videoTranscriptionProgress = vd2Var.L1 == 3 ? 0.0f : f4 - vd2Var.getVideoTranscriptionProgress();
        ia9 ia9Var = dd2Var3.p;
        ia9 ia9Var2 = dd2Var3.n;
        boolean z = dd2Var3.b != f8;
        dd2Var3.b = f8;
        dd2Var3.c = f8;
        int o = vo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        dd2Var3.a = o;
        dd2Var3.e = videoTranscriptionProgress;
        dd2Var3.d = nwb.v(o, vo2.o(f8, (int) (Color.alpha(f8) * (nwb.I.o() ? 0.3f : 0.2f))));
        Paint paint = dd2Var3.f;
        if (paint == null) {
            paint = new Paint();
            dd2Var3.f = paint;
        }
        paint.setColor(dd2Var3.a);
        dd2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || dd2Var3.q == null) {
            int M3 = bm.M(f3);
            int i4 = dd2Var3.d;
            pg0 i0 = nwb.i0(M3, M3, M3, M3, 0, i4, i4);
            dd2Var3.q = i0;
            i0.setCallback(dd2Var3.r);
        }
        if (z) {
            ia9Var2.a0 = true;
            ia9Var2.M(dd2Var3.c, "Artboard Outlines");
            ia9Var2.j();
            ia9Var2.F(true);
            ia9Var2.R(0L);
            int alpha = Color.alpha(f8);
            dd2Var3.m = alpha;
            ia9Var2.setAlpha(alpha);
            ia9Var.a0 = true;
            ia9Var.M(dd2Var3.c, "Artboard Outlines");
            ia9Var.j();
            ia9Var.F(true);
            ia9Var.R(0L);
            int alpha2 = Color.alpha(f8);
            dd2Var3.o = alpha2;
            ia9Var.setAlpha(alpha2);
        }
        if (dd2Var3.g == null) {
            Paint paint2 = new Paint(1);
            dd2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            dd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        dd2Var3.g.setColor(f8);
        vd2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = bm.M(44.0f);
        vd2 vd2Var = this.a;
        canvas.translate(i, vd2Var.getMediaOffsetY() + M + vd2Var.jb + f);
        vd2Var.N4.draw(canvas);
        canvas.restore();
        pa7 pa7Var = vd2Var.S5;
        if (pa7Var.D == 0 || !pa7Var.k.media_unread) {
            return;
        }
        nwb.S1.setColor(nwb.w0(pa7Var.P3() ? nwb.tc : nwb.re, vd2Var.fc));
        canvas.drawCircle(bm.M(6.0f) + i + vd2Var.P4, vd2Var.getMediaOffsetY() + bm.M(51.0f) + vd2Var.jb, bm.M(3.0f), nwb.S1);
    }

    public final void d(pa7 pa7Var, boolean z) {
        ha7 ha7Var;
        int M;
        ka7 ka7Var;
        vd2 vd2Var = this.a;
        cd9 cd9Var = vd2Var.N;
        int i = 0;
        vd2Var.H9 = (vd2Var.w6 || pa7Var.k.fwd_from == null) ? false : true;
        vd2Var.x9 = (vd2Var.j6 && !pa7Var.P3() && (pa7Var.Q1() < 0 || pa7Var.Q1() == 2666000)) || (((pa7Var.p3() && pa7Var.A4()) || (pa7Var.z3() && pa7Var.k.fwd_from.from_id == null)) && ((ha7Var = vd2Var.L) == null || (ha7Var.l & 4) != 0));
        if (bm.R1()) {
            int R0 = bm.R0();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - bm.M(i + 50);
            vd2Var.d7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = vd2Var.getParentWidth();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - bm.M(i + 50);
            vd2Var.d7 = Math.min(bm.M(270.0f), M);
        }
        if (vd2Var.L != null) {
            vd2Var.d7 = M;
        }
        int u0 = vd2Var.u0(M, pa7Var);
        vd2Var.setMessageObjectInternal(pa7Var);
        vd2Var.u0 = bm.M(82.0f) + vd2Var.jb;
        if (bm.M(76.0f) + u0 >= (vd2Var.d7 - vd2Var.P9) - bm.M(12.0f)) {
            vd2Var.u0 = bm.M(14.0f) + vd2Var.u0;
        }
        if (vd2Var.L != null && (ka7Var = vd2Var.K) != null && ka7Var.d.size() > 1) {
            if ((vd2Var.L.l & 4) == 0) {
                vd2Var.u0 -= bm.M(6.0f);
                vd2Var.W1 -= bm.M(6.0f);
            }
            if ((vd2Var.L.l & 8) == 0) {
                vd2Var.u0 -= bm.M(6.0f);
            }
        }
        if (vd2Var.I) {
            vd2Var.jb -= bm.M(1.0f);
        }
        cd9Var.getClass();
        cd9Var.o(M - bm.M(24.0f), 3);
        if (cd9Var.p) {
            return;
        }
        cd9Var.n = bm.M(12.0f) + cd9Var.m;
        vd2Var.X2(pa7Var);
        int i2 = cd9Var.o;
        if (i2 > vd2Var.d7) {
            vd2Var.d7 = i2;
        }
        if (bm.M(24.0f) + cd9Var.r + vd2Var.P9 > vd2Var.d7) {
            cd9Var.n = bm.M(12.0f) + cd9Var.n;
            cd9Var.k -= bm.M(12.0f);
        }
        if (!pa7Var.G0 && pa7Var.z != null) {
            cd9Var.k = bm.M(14.0f) + cd9Var.k;
        }
        vd2Var.u0 += cd9Var.n;
    }

    public final void e(pa7 pa7Var, boolean z) {
        int min;
        vd2 vd2Var = this.a;
        cd9 cd9Var = vd2Var.N;
        boolean z2 = true;
        vd2Var.H9 = !vd2Var.w6;
        int i = 0;
        if ((!vd2Var.j6 || pa7Var.P3() || (pa7Var.Q1() >= 0 && pa7Var.Q1() != 2666000)) && ((!pa7Var.p3() || !pa7Var.A4()) && ((!pa7Var.z3() || pa7Var.k.fwd_from.from_id != null) && (!vd2Var.a7 || pa7Var.P3() || (!vd2Var.n6 && (!vd2Var.o6 || !vd2Var.Y6)))))) {
            z2 = false;
        }
        vd2Var.x9 = z2;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - bm.M(i + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        } else {
            int parentWidth = vd2Var.getParentWidth();
            if (vd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            vd2Var.d7 = min;
        }
        vd2Var.u0(min, pa7Var);
        vd2Var.setMessageObjectInternal(pa7Var);
        int M = bm.M(70.0f);
        int i2 = vd2Var.jb;
        vd2Var.u0 = M + i2;
        if (vd2Var.I) {
            vd2Var.jb = i2 - bm.M(1.0f);
        }
        cd9Var.getClass();
        cd9Var.o(min - bm.M(pa7Var.P3() ? 32.0f : 24.0f), 3);
        if (cd9Var.p) {
            return;
        }
        cd9Var.n = cd9Var.m;
        if (TextUtils.isEmpty(pa7Var.z)) {
            cd9Var.n = bm.M(12.0f) + cd9Var.n;
        } else {
            cd9Var.n = bm.M(8.0f) + cd9Var.n;
        }
        int i3 = cd9Var.o;
        if (i3 > vd2Var.d7) {
            vd2Var.d7 = i3;
        }
        int M2 = bm.M(6.0f) + vd2Var.P9;
        if (pa7.b4(pa7Var.k) && !pa7Var.n4()) {
            M2 -= bm.M(3.0f);
        } else if (pa7Var.P3()) {
            M2 += bm.M(20.5f);
        }
        int extraTimeX = vd2Var.getExtraTimeX() + M2;
        if (!vd2Var.w2() && cd9Var.r + extraTimeX >= vd2Var.d7) {
            cd9Var.n = bm.M(12.0f) + cd9Var.n;
            cd9Var.k -= bm.M(12.0f);
        }
        vd2Var.u0 += cd9Var.n;
    }
}
