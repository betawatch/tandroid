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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        xa7 xa7Var;
        yd2 yd2Var = this.a;
        nd2 nd2Var = yd2Var.G4;
        fe2 fe2Var = yd2Var.Ab;
        RadialProgress2 radialProgress2 = yd2Var.Q0;
        if (yd2Var.T5.Q3()) {
            vxb.I2.setColor(vxb.u0(vxb.ec, yd2Var.ic));
            vxb.J2.setColor(vxb.u0(yd2Var.z2() ? vxb.Xb : vxb.Wb, yd2Var.ic));
            vxb.H2.setColor(vxb.u0(yd2Var.z2() ? vxb.gc : vxb.fc, yd2Var.ic));
            radialProgress2.d = vxb.u0((yd2Var.z2() || yd2Var.S3) ? vxb.cc : vxb.bc, yd2Var.ic);
        } else {
            wj9 wj9Var = yd2Var.t8;
            if (wj9Var == null || !yd2Var.R1) {
                vxb.I2.setColor(vxb.u0(vxb.ce, yd2Var.ic));
                vxb.J2.setColor(vxb.u0(yd2Var.z2() ? vxb.be : vxb.ae, yd2Var.ic));
                vxb.H2.setColor(vxb.u0(yd2Var.z2() ? vxb.ee : vxb.de, yd2Var.ic));
                radialProgress2.d = vxb.u0((yd2Var.z2() || yd2Var.S3) ? vxb.Ud : vxb.Td, yd2Var.ic);
            } else {
                vxb.I2.setColor(wj9Var.h());
                vxb.J2.setColor(vxb.b(vxb.u0(yd2Var.z2() ? vxb.be : vxb.ae, yd2Var.ic), yd2Var.t8.h()));
                vxb.H2.setColor(vxb.b(vxb.u0(yd2Var.z2() ? vxb.ee : vxb.de, yd2Var.ic), yd2Var.t8.h()));
                radialProgress2.d = vxb.b(vxb.u0((yd2Var.z2() || yd2Var.S3) ? vxb.Ud : vxb.Td, yd2Var.ic), yd2Var.t8.h());
                nd2 nd2Var2 = yd2Var.G4;
                int b = vxb.b(vxb.u0(vxb.fe, yd2Var.ic), yd2Var.t8.h());
                int b2 = vxb.b(vxb.u0(vxb.ge, yd2Var.ic), yd2Var.t8.h());
                int i = vxb.ie;
                nd2Var2.f(b, b2, vxb.b(vxb.u0(i, yd2Var.ic), yd2Var.t8.h()), vxb.b(vxb.u0(i, yd2Var.ic), yd2Var.t8.h()), vxb.b(vxb.u0(vxb.he, yd2Var.ic), yd2Var.t8.h()));
            }
        }
        float f3 = fe2Var.x0 ? fe2Var.h0 : 0.0f;
        w97 w97Var = yd2Var.z2() ? yd2Var.R6 : yd2Var.Q6;
        radialProgress2.i.B = w97Var;
        radialProgress2.j.B = w97Var;
        radialProgress2.I = 1.0f;
        if (yd2Var.O1 && (xa7Var = yd2Var.T5) != null && xa7Var.u2() && yd2Var.T5.q4()) {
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
                canvas.saveLayerAlpha(f10, f9, (nd2Var.f - m7a.E) + f10 + bm.M(24.0f), bm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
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
                float z = go4.z(1.0f, f12, 0.3f, 0.7f);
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
        if (yd2Var.L3()) {
            if (yd2Var.T5.Q3()) {
                drawable = yd2Var.b2(yd2Var.z2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = yd2Var.z2() ? vxb.X3 : vxb.W3;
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
            drawable.setAlpha(ov7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float U1;
        float f3;
        float f4;
        canvas.save();
        yd2 yd2Var = this.a;
        fe2 fe2Var = yd2Var.Ab;
        int M = (bm.M(yd2Var.F ? 6.0f : 0.0f) + (yd2Var.getCurrentBackgroundRight() - yd2Var.getCurrentBackgroundLeft())) - bm.M((yd2Var.R1 ? 10 : 0) + 128);
        if (yd2Var.M4 == null) {
            gd2 gd2Var = new gd2(this, yd2Var, yd2Var.H4);
            yd2Var.M4 = gd2Var;
            xa7 xa7Var = yd2Var.T5;
            TLRPC.Message message = xa7Var.k;
            gd2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && tcc.p(xa7Var), false);
            yd2Var.M4.w(tcc.o(yd2Var.T5), false);
            yd2Var.M4.x(tcc.A(yd2Var.T5), false);
        }
        if (yd2Var.W8 != 0) {
            this.b = bm.U1(ms9.v(21.0f, i, M), yd2Var.i9, 1.0f - yd2Var.getVideoTranscriptionProgress());
            U1 = bm.U1(bm.M(3.0f) + yd2Var.K4, yd2Var.j9 - bm.M(40.0f), 1.0f - yd2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float v = ms9.v(21.0f, i, M);
            xa7 xa7Var2 = yd2Var.T5;
            this.b = bm.U1(v, (xa7Var2 == null || !xa7Var2.Q3()) ? yd2Var.u2() ? Math.min(yd2Var.getPhotoImage().w() + bm.M(8.0f), yd2Var.getCompactRight() - bm.M(32.0f)) : (bm.M(8.0f) + yd2Var.getCurrentBackgroundRight()) - (bm.M(40.0f) * f2) : (bm.M(28.0f) * f2) + (yd2Var.getCurrentBackgroundLeft() - bm.M(40.0f)), 1.0f - yd2Var.getVideoTranscriptionProgress());
            float M2 = (yd2Var.j7 + fe2Var.j0) - bm.M(28 - (yd2Var.J ? 2 : 0));
            vd9 vd9Var = yd2Var.O;
            if (!vd9Var.p) {
                M2 -= vd9Var.i(fe2Var.L1);
            }
            U1 = bm.U1(bm.M(3.0f) + yd2Var.K4, ((bm.U1(M2, (yd2Var.getMediaOffsetY() + (bm.M(44.0f) + yd2Var.mb)) - bm.M(1.7f), yd2Var.getVideoTranscriptionProgress()) + bm.M(1.7f)) - bm.M(12.0f)) - (yd2Var.T5.Q3() ? 0.0f : bm.M(28.0f) * f2), 1.0f - yd2Var.getVideoTranscriptionProgress());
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
        int min = Math.min(Math.min(X1, X12) / 2, X13);
        gd2Var2.E = min;
        gd2Var2.F = min << 1;
        gd2 gd2Var3 = yd2Var.M4;
        int f8 = hp2.f(yd2Var.M1 == 3 ? f4 : yd2Var.getVideoTranscriptionProgress(), vxb.u0(yd2Var.u2() ? vxb.Na : vxb.Tc, yd2Var.ic), vxb.u0(yd2Var.T5.Q3() ? vxb.Dc : vxb.lk, yd2Var.ic));
        vxb.u0(vxb.s6, yd2Var.ic);
        yd2Var.T5.P3();
        float videoTranscriptionProgress = yd2Var.M1 == 3 ? 0.0f : f4 - yd2Var.getVideoTranscriptionProgress();
        ab9 ab9Var = gd2Var3.p;
        ab9 ab9Var2 = gd2Var3.n;
        boolean z = gd2Var3.b != f8;
        gd2Var3.b = f8;
        gd2Var3.c = f8;
        int o = hp2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        gd2Var3.a = o;
        gd2Var3.e = videoTranscriptionProgress;
        gd2Var3.d = vxb.s(o, hp2.o(f8, (int) (Color.alpha(f8) * (vxb.I.o() ? 0.3f : 0.2f))));
        Paint paint = gd2Var3.f;
        if (paint == null) {
            paint = new Paint();
            gd2Var3.f = paint;
        }
        paint.setColor(gd2Var3.a);
        gd2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || gd2Var3.q == null) {
            int M3 = bm.M(f3);
            int i4 = gd2Var3.d;
            tv9 g0 = vxb.g0(M3, M3, M3, M3, 0, i4, i4);
            gd2Var3.q = g0;
            g0.setCallback(gd2Var3.r);
        }
        if (z) {
            ab9Var2.a0 = true;
            ab9Var2.M(gd2Var3.c, "Artboard Outlines");
            ab9Var2.j();
            ab9Var2.F(true);
            ab9Var2.R(0L);
            int alpha = Color.alpha(f8);
            gd2Var3.m = alpha;
            ab9Var2.setAlpha(alpha);
            ab9Var.a0 = true;
            ab9Var.M(gd2Var3.c, "Artboard Outlines");
            ab9Var.j();
            ab9Var.F(true);
            ab9Var.R(0L);
            int alpha2 = Color.alpha(f8);
            gd2Var3.o = alpha2;
            ab9Var.setAlpha(alpha2);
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
        xa7 xa7Var = yd2Var.T5;
        if (xa7Var.D == 0 || !xa7Var.k.media_unread) {
            return;
        }
        vxb.Q1.setColor(vxb.u0(xa7Var.Q3() ? vxb.nc : vxb.le, yd2Var.ic));
        canvas.drawCircle(bm.M(6.0f) + i + yd2Var.Q4, yd2Var.getMediaOffsetY() + bm.M(51.0f) + yd2Var.mb, bm.M(3.0f), vxb.Q1);
    }

    public final void d(xa7 xa7Var, boolean z) {
        pa7 pa7Var;
        int M;
        sa7 sa7Var;
        yd2 yd2Var = this.a;
        vd9 vd9Var = yd2Var.O;
        int i = 0;
        yd2Var.K9 = (yd2Var.x6 || xa7Var.k.fwd_from == null) ? false : true;
        yd2Var.A9 = (yd2Var.k6 && !xa7Var.Q3() && (xa7Var.Q1() < 0 || xa7Var.Q1() == 2666000)) || (((xa7Var.q3() && xa7Var.B4()) || (xa7Var.A3() && xa7Var.k.fwd_from.from_id == null)) && ((pa7Var = yd2Var.L) == null || (pa7Var.l & 4) != 0));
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
        int v0 = yd2Var.v0(M, xa7Var);
        yd2Var.setMessageObjectInternal(xa7Var);
        yd2Var.v0 = bm.M(82.0f) + yd2Var.mb;
        if (bm.M(76.0f) + v0 >= (yd2Var.g7 - yd2Var.S9) - bm.M(12.0f)) {
            yd2Var.v0 = bm.M(14.0f) + yd2Var.v0;
        }
        if (yd2Var.L != null && (sa7Var = yd2Var.K) != null && sa7Var.d.size() > 1) {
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
        vd9Var.getClass();
        vd9Var.o(M - bm.M(24.0f), 3);
        if (vd9Var.p) {
            return;
        }
        vd9Var.n = bm.M(12.0f) + vd9Var.m;
        yd2Var.Z2(xa7Var);
        int i2 = vd9Var.o;
        if (i2 > yd2Var.g7) {
            yd2Var.g7 = i2;
        }
        if (bm.M(24.0f) + vd9Var.r + yd2Var.S9 > yd2Var.g7) {
            vd9Var.n = bm.M(12.0f) + vd9Var.n;
            vd9Var.k -= bm.M(12.0f);
        }
        if (!xa7Var.G0 && xa7Var.z != null) {
            vd9Var.k = bm.M(14.0f) + vd9Var.k;
        }
        yd2Var.v0 += vd9Var.n;
    }

    public final void e(xa7 xa7Var, boolean z) {
        int min;
        yd2 yd2Var = this.a;
        vd9 vd9Var = yd2Var.O;
        boolean z2 = true;
        yd2Var.K9 = !yd2Var.x6;
        int i = 0;
        if ((!yd2Var.k6 || xa7Var.Q3() || (xa7Var.Q1() >= 0 && xa7Var.Q1() != 2666000)) && ((!xa7Var.q3() || !xa7Var.B4()) && ((!xa7Var.A3() || xa7Var.k.fwd_from.from_id != null) && (!yd2Var.d7 || xa7Var.Q3() || (!yd2Var.o6 && (!yd2Var.p6 || !yd2Var.b7)))))) {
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
        yd2Var.v0(min, xa7Var);
        yd2Var.setMessageObjectInternal(xa7Var);
        int M = bm.M(70.0f);
        int i2 = yd2Var.mb;
        yd2Var.v0 = M + i2;
        if (yd2Var.I) {
            yd2Var.mb = i2 - bm.M(1.0f);
        }
        vd9Var.getClass();
        vd9Var.o(min - bm.M(xa7Var.Q3() ? 32.0f : 24.0f), 3);
        if (vd9Var.p) {
            return;
        }
        vd9Var.n = vd9Var.m;
        if (TextUtils.isEmpty(xa7Var.z)) {
            vd9Var.n = bm.M(12.0f) + vd9Var.n;
        } else {
            vd9Var.n = bm.M(8.0f) + vd9Var.n;
        }
        int i3 = vd9Var.o;
        if (i3 > yd2Var.g7) {
            yd2Var.g7 = i3;
        }
        int M2 = bm.M(6.0f) + yd2Var.S9;
        if (xa7.c4(xa7Var.k) && !xa7Var.o4()) {
            M2 -= bm.M(3.0f);
        } else if (xa7Var.Q3()) {
            M2 += bm.M(20.5f);
        }
        int extraTimeX = yd2Var.getExtraTimeX() + M2;
        if (!yd2Var.x2() && vd9Var.r + extraTimeX >= yd2Var.g7) {
            vd9Var.n = bm.M(12.0f) + vd9Var.n;
            vd9Var.k -= bm.M(12.0f);
        }
        yd2Var.v0 += vd9Var.n;
    }
}
