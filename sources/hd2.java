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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hd2 {
    public final yd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public hd2(yd2 yd2Var) {
        this.a = yd2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        ab7 ab7Var;
        yd2 yd2Var = this.a;
        nd2 nd2Var = yd2Var.G4;
        fe2 fe2Var = yd2Var.Ab;
        RadialProgress2 radialProgress2 = yd2Var.Q0;
        if (yd2Var.T5.Q3()) {
            cyb.I2.setColor(cyb.u0(cyb.ec, yd2Var.ic));
            cyb.J2.setColor(cyb.u0(yd2Var.A2() ? cyb.Xb : cyb.Wb, yd2Var.ic));
            cyb.H2.setColor(cyb.u0(yd2Var.A2() ? cyb.gc : cyb.fc, yd2Var.ic));
            radialProgress2.d = cyb.u0((yd2Var.A2() || yd2Var.S3) ? cyb.cc : cyb.bc, yd2Var.ic);
        } else {
            zj9 zj9Var = yd2Var.t8;
            if (zj9Var == null || !yd2Var.R1) {
                cyb.I2.setColor(cyb.u0(cyb.ce, yd2Var.ic));
                cyb.J2.setColor(cyb.u0(yd2Var.A2() ? cyb.be : cyb.ae, yd2Var.ic));
                cyb.H2.setColor(cyb.u0(yd2Var.A2() ? cyb.ee : cyb.de, yd2Var.ic));
                radialProgress2.d = cyb.u0((yd2Var.A2() || yd2Var.S3) ? cyb.Ud : cyb.Td, yd2Var.ic);
            } else {
                cyb.I2.setColor(zj9Var.h());
                cyb.J2.setColor(cyb.b(cyb.u0(yd2Var.A2() ? cyb.be : cyb.ae, yd2Var.ic), yd2Var.t8.h()));
                cyb.H2.setColor(cyb.b(cyb.u0(yd2Var.A2() ? cyb.ee : cyb.de, yd2Var.ic), yd2Var.t8.h()));
                radialProgress2.d = cyb.b(cyb.u0((yd2Var.A2() || yd2Var.S3) ? cyb.Ud : cyb.Td, yd2Var.ic), yd2Var.t8.h());
                nd2 nd2Var2 = yd2Var.G4;
                int b = cyb.b(cyb.u0(cyb.fe, yd2Var.ic), yd2Var.t8.h());
                int b2 = cyb.b(cyb.u0(cyb.ge, yd2Var.ic), yd2Var.t8.h());
                int i = cyb.ie;
                nd2Var2.f(b, b2, cyb.b(cyb.u0(i, yd2Var.ic), yd2Var.t8.h()), cyb.b(cyb.u0(i, yd2Var.ic), yd2Var.t8.h()), cyb.b(cyb.u0(cyb.he, yd2Var.ic), yd2Var.t8.h()));
            }
        }
        float f3 = fe2Var.x0 ? fe2Var.h0 : 0.0f;
        z97 z97Var = yd2Var.A2() ? yd2Var.R6 : yd2Var.Q6;
        radialProgress2.i.B = z97Var;
        radialProgress2.j.B = z97Var;
        radialProgress2.I = 1.0f;
        if (yd2Var.O1 && (ab7Var = yd2Var.T5) != null && ab7Var.u2() && yd2Var.T5.q4()) {
            if (yd2Var.T5.O0) {
                float f4 = yd2Var.ea;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= yd2Var.ea;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(yd2Var.R4 + f3 + this.e, yd2Var.getMediaOffsetY() + bm.M(13.0f) + yd2Var.mb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.y().H(yd2Var.T5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                yd2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            yd2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = yd2Var.K4;
            if (fe2Var.x0) {
                f9 += fe2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = yd2Var.J4 + f3;
                canvas.saveLayerAlpha(f10, f9, (nd2Var.f - p7a.E) + f10 + bm.M(24.0f), bm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(yd2Var.J4 + f3, f9);
            nd2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = yd2Var.R4 + f3 + this.g;
            float mediaOffsetY = yd2Var.getMediaOffsetY() + bm.M(35.0f) + yd2Var.mb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = io4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + yd2Var.R4, yd2Var.getMediaOffsetY() + bm.M(57.0f) + yd2Var.mb);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        if (yd2Var.M3()) {
            if (yd2Var.T5.Q3()) {
                drawable = yd2Var.b2(yd2Var.A2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = yd2Var.A2() ? cyb.X3 : cyb.W3;
            }
            int M = ((((int) f) + yd2Var.g7) - bm.M(yd2Var.T5.D == 0 ? 58.0f : 48.0f)) - bm.M(yd2Var.R1 ? 18.0f : 0.0f);
            yd2Var.V3 = M;
            int M2 = ((int) f2) - bm.M(2.0f);
            yd2Var.W3 = M2;
            rg0.r(M, M2, drawable);
            float f13 = fe2Var.L1;
            if (f13 != 1.0f && fe2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (fe2Var.L1 == 1.0f || !fe2Var.i2) {
                return;
            }
            drawable.setAlpha(rv7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float U1;
        float f3;
        float f4;
        canvas.save();
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        int min = Math.min(yd2Var.f2(i), bm.M(yd2Var.F ? 6.0f : 0.0f) + (yd2Var.getCurrentBackgroundRight() - yd2Var.getCurrentBackgroundLeft())) - bm.M((yd2Var.R1 ? 10 : 0) + 128);
        if (yd2Var.M4 == null) {
            gd2 gd2Var = new gd2(this, yd2Var, yd2Var.H4);
            yd2Var.M4 = gd2Var;
            ab7 ab7Var = yd2Var.T5;
            TLRPC.Message message = ab7Var.k;
            gd2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && adc.p(ab7Var), false);
            yd2Var.M4.w(adc.o(yd2Var.T5), false);
            yd2Var.M4.x(adc.A(yd2Var.T5), false);
        }
        if (yd2Var.W8 != 0) {
            this.b = bm.U1(ps9.v(21.0f, i, min), yd2Var.i9, 1.0f - yd2Var.getVideoTranscriptionProgress());
            U1 = bm.U1(bm.M(3.0f) + yd2Var.K4, yd2Var.j9 - bm.M(40.0f), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float v = ps9.v(21.0f, i, min);
            ab7 ab7Var2 = yd2Var.T5;
            this.b = bm.U1(v, (ab7Var2 == null || !ab7Var2.Q3()) ? yd2Var.v2() ? Math.min(yd2Var.getPhotoImage().w() + bm.M(8.0f), yd2Var.getCompactRight() - bm.M(32.0f)) : (bm.M(8.0f) + yd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2) : (bm.M(28.0f) * f2) + (yd2Var.getCurrentBackgroundLeft() - bm.M(40.0f)), 1.0f - yd2Var.getVideoTranscriptionProgress());
            float M = (yd2Var.j7 + fe2Var.j0) - bm.M(28 - (yd2Var.J ? 2 : 0));
            yd9 yd9Var = yd2Var.O;
            if (!yd9Var.p) {
                M -= yd9Var.i(fe2Var.L1);
            }
            U1 = bm.U1(bm.M(3.0f) + yd2Var.K4, ((bm.U1(M, (yd2Var.getMediaOffsetY() + (bm.M(44.0f) + yd2Var.mb)) - bm.M(1.7f), yd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f)) - bm.M(12.0f)) - (yd2Var.T5.Q3() ? 0.0f : bm.M(28.0f) * f2), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        gd2 gd2Var2 = yd2Var.M4;
        int i2 = (int) this.b;
        int i3 = (int) U1;
        int X1 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(30.0f), bm.M(32.0f));
        int X12 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(24.0f), bm.M(32.0f));
        int X13 = bm.X1(1.0f - yd2Var.getVideoTranscriptionProgress(), bm.M(8.0f), bm.M(16.0f));
        Rect rect = gd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = X1 / 2.0f;
            float f6 = X13;
            float f7 = X12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            gd2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            gd2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + X1, i3 + X12);
        int min2 = Math.min(Math.min(X1, X12) / 2, X13);
        gd2Var2.E = min2;
        gd2Var2.F = min2 << 1;
        gd2 gd2Var3 = yd2Var.M4;
        int f8 = hp2.f(yd2Var.M1 == 3 ? f4 : yd2Var.getVideoTranscriptionProgress(), cyb.u0(yd2Var.v2() ? cyb.Na : cyb.Tc, yd2Var.ic), cyb.u0(yd2Var.T5.Q3() ? cyb.Dc : cyb.lk, yd2Var.ic));
        cyb.u0(cyb.s6, yd2Var.ic);
        yd2Var.T5.P3();
        float videoTranscriptionProgress = yd2Var.M1 == 3 ? 0.0f : f4 - yd2Var.getVideoTranscriptionProgress();
        db9 db9Var = gd2Var3.p;
        db9 db9Var2 = gd2Var3.n;
        boolean z = gd2Var3.b != f8;
        gd2Var3.b = f8;
        gd2Var3.c = f8;
        int o = hp2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        gd2Var3.a = o;
        gd2Var3.e = videoTranscriptionProgress;
        gd2Var3.d = cyb.s(o, hp2.o(f8, (int) (Color.alpha(f8) * (cyb.I.o() ? 0.3f : 0.2f))));
        Paint paint = gd2Var3.f;
        if (paint == null) {
            paint = new Paint();
            gd2Var3.f = paint;
        }
        paint.setColor(gd2Var3.a);
        gd2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || gd2Var3.q == null) {
            int M2 = bm.M(f3);
            int i4 = gd2Var3.d;
            wv9 g0 = cyb.g0(M2, M2, M2, M2, 0, i4, i4);
            gd2Var3.q = g0;
            g0.setCallback(gd2Var3.r);
        }
        if (z) {
            db9Var2.a0 = true;
            db9Var2.M(gd2Var3.c, "Artboard Outlines");
            db9Var2.j();
            db9Var2.F(true);
            db9Var2.R(0L);
            int alpha = Color.alpha(f8);
            gd2Var3.m = alpha;
            db9Var2.setAlpha(alpha);
            db9Var.a0 = true;
            db9Var.M(gd2Var3.c, "Artboard Outlines");
            db9Var.j();
            db9Var.F(true);
            db9Var.R(0L);
            int alpha2 = Color.alpha(f8);
            gd2Var3.o = alpha2;
            db9Var.setAlpha(alpha2);
        }
        if (gd2Var3.g == null) {
            Paint paint2 = new Paint(1);
            gd2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            gd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        gd2Var3.g.setColor(f8);
        yd2Var.M4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = bm.M(44.0f);
        yd2 yd2Var = this.a;
        canvas.translate(i, yd2Var.getMediaOffsetY() + M + yd2Var.mb + f);
        yd2Var.O4.draw(canvas);
        canvas.restore();
        ab7 ab7Var = yd2Var.T5;
        if (ab7Var.D == 0 || !ab7Var.k.media_unread) {
            return;
        }
        cyb.Q1.setColor(cyb.u0(ab7Var.Q3() ? cyb.nc : cyb.le, yd2Var.ic));
        canvas.drawCircle(bm.M(6.0f) + i + yd2Var.Q4, yd2Var.getMediaOffsetY() + bm.M(51.0f) + yd2Var.mb, bm.M(3.0f), cyb.Q1);
    }

    public final void d(ab7 ab7Var, boolean z) {
        sa7 sa7Var;
        int M;
        va7 va7Var;
        yd2 yd2Var = this.a;
        yd9 yd9Var = yd2Var.O;
        int i = 0;
        yd2Var.K9 = (yd2Var.x6 || ab7Var.k.fwd_from == null) ? false : true;
        yd2Var.A9 = (yd2Var.k6 && !ab7Var.Q3() && (ab7Var.Q1() < 0 || ab7Var.Q1() == 2666000)) || (((ab7Var.q3() && ab7Var.B4()) || (ab7Var.A3() && ab7Var.k.fwd_from.from_id == null)) && ((sa7Var = yd2Var.L) == null || (sa7Var.l & 4) != 0));
        if (bm.R1()) {
            int R0 = bm.R0();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - bm.M(i + 50);
            yd2Var.g7 = Math.min(bm.M(270.0f), M);
        }
        if (yd2Var.L != null) {
            yd2Var.g7 = M;
        }
        int v0 = yd2Var.v0(M, ab7Var);
        yd2Var.setMessageObjectInternal(ab7Var);
        yd2Var.v0 = bm.M(82.0f) + yd2Var.mb;
        if (bm.M(76.0f) + v0 >= (yd2Var.g7 - yd2Var.S9) - bm.M(12.0f)) {
            yd2Var.v0 = bm.M(14.0f) + yd2Var.v0;
        }
        if (yd2Var.L != null && (va7Var = yd2Var.K) != null && va7Var.d.size() > 1) {
            if ((yd2Var.L.l & 4) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
                yd2Var.X1 -= bm.M(6.0f);
            }
            if ((yd2Var.L.l & 8) == 0) {
                yd2Var.v0 -= bm.M(6.0f);
            }
        }
        if (yd2Var.I) {
            yd2Var.mb -= bm.M(1.0f);
        }
        yd9Var.getClass();
        yd9Var.o(M - bm.M(24.0f), 3);
        if (yd9Var.p) {
            return;
        }
        yd9Var.n = bm.M(12.0f) + yd9Var.m;
        yd2Var.a3(ab7Var);
        int i2 = yd9Var.o;
        if (i2 > yd2Var.g7) {
            yd2Var.g7 = i2;
        }
        if (bm.M(24.0f) + yd9Var.r + yd2Var.S9 > yd2Var.g7) {
            yd9Var.n = bm.M(12.0f) + yd9Var.n;
            yd9Var.k -= bm.M(12.0f);
        }
        if (!ab7Var.G0 && ab7Var.z != null) {
            yd9Var.k = bm.M(14.0f) + yd9Var.k;
        }
        yd2Var.v0 += yd9Var.n;
    }

    public final void e(ab7 ab7Var, boolean z) {
        int min;
        yd2 yd2Var = this.a;
        yd9 yd9Var = yd2Var.O;
        boolean z2 = true;
        yd2Var.K9 = !yd2Var.x6;
        int i = 0;
        if ((!yd2Var.k6 || ab7Var.Q3() || (ab7Var.Q1() >= 0 && ab7Var.Q1() != 2666000)) && ((!ab7Var.q3() || !ab7Var.B4()) && ((!ab7Var.A3() || ab7Var.k.fwd_from.from_id != null) && (!yd2Var.d7 || ab7Var.Q3() || (!yd2Var.o6 && (!yd2Var.p6 || !yd2Var.b7)))))) {
            z2 = false;
        }
        yd2Var.A9 = z2;
        if (bm.R1()) {
            int R0 = bm.R0();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        } else {
            int parentWidth = yd2Var.getParentWidth();
            if (yd2Var.c7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - bm.M(i + 50), bm.M(270.0f));
            yd2Var.g7 = min;
        }
        yd2Var.v0(min, ab7Var);
        yd2Var.setMessageObjectInternal(ab7Var);
        int M = bm.M(70.0f);
        int i2 = yd2Var.mb;
        yd2Var.v0 = M + i2;
        if (yd2Var.I) {
            yd2Var.mb = i2 - bm.M(1.0f);
        }
        yd9Var.getClass();
        yd9Var.o(min - bm.M(ab7Var.Q3() ? 32.0f : 24.0f), 3);
        if (yd9Var.p) {
            return;
        }
        yd9Var.n = yd9Var.m;
        if (TextUtils.isEmpty(ab7Var.z)) {
            yd9Var.n = bm.M(12.0f) + yd9Var.n;
        } else {
            yd9Var.n = bm.M(8.0f) + yd9Var.n;
        }
        int i3 = yd9Var.o;
        if (i3 > yd2Var.g7) {
            yd2Var.g7 = i3;
        }
        int M2 = bm.M(6.0f) + yd2Var.S9;
        if (ab7.c4(ab7Var.k) && !ab7Var.o4()) {
            M2 -= bm.M(3.0f);
        } else if (ab7Var.Q3()) {
            M2 += bm.M(20.5f);
        }
        int extraTimeX = yd2Var.getExtraTimeX() + M2;
        if (!yd2Var.y2() && yd9Var.r + extraTimeX >= yd2Var.g7) {
            yd9Var.n = bm.M(12.0f) + yd9Var.n;
            yd9Var.k -= bm.M(12.0f);
        }
        yd2Var.v0 += yd9Var.n;
    }
}
