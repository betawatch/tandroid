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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lf2 {
    public final eg2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public lf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        fi7 fi7Var;
        eg2 eg2Var = this.a;
        tf2 tf2Var = eg2Var.J4;
        lg2 lg2Var = eg2Var.Hb;
        RadialProgress2 radialProgress2 = eg2Var.T0;
        if (eg2Var.W5.a4()) {
            l8c.I2.setColor(l8c.u0(l8c.ec, eg2Var.pc));
            l8c.J2.setColor(l8c.u0(eg2Var.J2() ? l8c.Xb : l8c.Wb, eg2Var.pc));
            l8c.H2.setColor(l8c.u0(eg2Var.J2() ? l8c.gc : l8c.fc, eg2Var.pc));
            radialProgress2.d = l8c.u0((eg2Var.J2() || eg2Var.V3) ? l8c.cc : l8c.bc, eg2Var.pc);
        } else {
            ss9 ss9Var = eg2Var.w8;
            if (ss9Var == null || !eg2Var.U1) {
                l8c.I2.setColor(l8c.u0(l8c.ce, eg2Var.pc));
                l8c.J2.setColor(l8c.u0(eg2Var.J2() ? l8c.be : l8c.ae, eg2Var.pc));
                l8c.H2.setColor(l8c.u0(eg2Var.J2() ? l8c.ee : l8c.de, eg2Var.pc));
                radialProgress2.d = l8c.u0((eg2Var.J2() || eg2Var.V3) ? l8c.Ud : l8c.Td, eg2Var.pc);
            } else {
                l8c.I2.setColor(ss9Var.h());
                l8c.J2.setColor(l8c.b(l8c.u0(eg2Var.J2() ? l8c.be : l8c.ae, eg2Var.pc), eg2Var.w8.h()));
                l8c.H2.setColor(l8c.b(l8c.u0(eg2Var.J2() ? l8c.ee : l8c.de, eg2Var.pc), eg2Var.w8.h()));
                radialProgress2.d = l8c.b(l8c.u0((eg2Var.J2() || eg2Var.V3) ? l8c.Ud : l8c.Td, eg2Var.pc), eg2Var.w8.h());
                tf2 tf2Var2 = eg2Var.J4;
                int b = l8c.b(l8c.u0(l8c.fe, eg2Var.pc), eg2Var.w8.h());
                int b2 = l8c.b(l8c.u0(l8c.ge, eg2Var.pc), eg2Var.w8.h());
                int i = l8c.ie;
                tf2Var2.f(b, b2, l8c.b(l8c.u0(i, eg2Var.pc), eg2Var.w8.h()), l8c.b(l8c.u0(i, eg2Var.pc), eg2Var.w8.h()), l8c.b(l8c.u0(l8c.he, eg2Var.pc), eg2Var.w8.h()));
            }
        }
        float f3 = lg2Var.x0 ? lg2Var.h0 : 0.0f;
        fh7 fh7Var = eg2Var.J2() ? eg2Var.U6 : eg2Var.T6;
        radialProgress2.i.B = fh7Var;
        radialProgress2.j.B = fh7Var;
        radialProgress2.I = 1.0f;
        if (eg2Var.R1 && (fi7Var = eg2Var.W5) != null && fi7Var.C2() && eg2Var.W5.A4()) {
            if (eg2Var.W5.O0) {
                float f4 = eg2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= eg2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(eg2Var.U4 + f3 + this.e, eg2Var.getMediaOffsetY() + cn.M(13.0f) + eg2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(eg2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                eg2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            eg2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = eg2Var.N4;
            if (lg2Var.x0) {
                f9 += lg2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = eg2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (tf2Var.f - zga.E) + f10 + cn.M(24.0f), cn.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(eg2Var.M4 + f3, f9);
            tf2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = eg2Var.U4 + f3 + this.g;
            float mediaOffsetY = eg2Var.getMediaOffsetY() + cn.M(35.0f) + eg2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = rl4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + eg2Var.U4, eg2Var.getMediaOffsetY() + cn.M(57.0f) + eg2Var.tb);
        eg2Var.R4.draw(canvas);
        canvas.restore();
        if (eg2Var.X3()) {
            if (eg2Var.W5.a4()) {
                drawable = eg2Var.f2(eg2Var.J2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = eg2Var.J2() ? l8c.X3 : l8c.W3;
            }
            int M = ((((int) f) + eg2Var.j7) - cn.M(eg2Var.W5.D == 0 ? 58.0f : 48.0f)) - cn.M(eg2Var.U1 ? 18.0f : 0.0f);
            eg2Var.Y3 = M;
            int M2 = ((int) f2) - cn.M(2.0f);
            eg2Var.Z3 = M2;
            di0.o(M, M2, drawable);
            float f13 = lg2Var.N1;
            if (f13 != 1.0f && lg2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (lg2Var.N1 == 1.0f || !lg2Var.k2) {
                return;
            }
            drawable.setAlpha(j38.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        eg2 eg2Var = this.a;
        lg2 lg2Var = eg2Var.Hb;
        int min = Math.min(eg2Var.j2(i), cn.M(eg2Var.I ? 6.0f : 0.0f) + (eg2Var.getCurrentBackgroundRight() - eg2Var.getCurrentBackgroundLeft())) - cn.M((eg2Var.U1 ? 10 : 0) + 128);
        if (eg2Var.P4 == null) {
            kf2 kf2Var = new kf2(this, eg2Var, eg2Var.K4);
            eg2Var.P4 = kf2Var;
            fi7 fi7Var = eg2Var.W5;
            TLRPC.Message message = fi7Var.k;
            kf2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && rnc.p(fi7Var), false);
            eg2Var.P4.w(rnc.o(eg2Var.W5), false);
            eg2Var.P4.x(rnc.A(eg2Var.W5), false);
        }
        if (eg2Var.Z8 != 0) {
            this.b = cn.V1(dg9.w(21.0f, i, min), eg2Var.l9, 1.0f - eg2Var.getVideoTranscriptionProgress());
            V1 = cn.V1(cn.M(3.0f) + eg2Var.N4, eg2Var.m9 - cn.M(40.0f), 1.0f - eg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float w = dg9.w(21.0f, i, min);
            fi7 fi7Var2 = eg2Var.W5;
            this.b = cn.V1(w, (fi7Var2 == null || !fi7Var2.a4()) ? eg2Var.B2() ? Math.min(eg2Var.getPhotoImage().v() + cn.M(8.0f), eg2Var.getCompactRight() - cn.M(32.0f)) : (cn.M(8.0f) + eg2Var.getCurrentBackgroundRight()) - (cn.M(40.0f) * f2) : (cn.M(28.0f) * f2) + (eg2Var.getCurrentBackgroundLeft() - cn.M(40.0f)), 1.0f - eg2Var.getVideoTranscriptionProgress());
            float M = (eg2Var.m7 + lg2Var.j0) - cn.M(28 - (eg2Var.M ? 2 : 0));
            qm9 qm9Var = eg2Var.R;
            if (!qm9Var.p) {
                M -= qm9Var.i(lg2Var.N1);
            }
            V1 = cn.V1(cn.M(3.0f) + eg2Var.N4, ((cn.V1(M, (eg2Var.getMediaOffsetY() + (cn.M(44.0f) + eg2Var.tb)) - cn.M(1.7f), eg2Var.getVideoTranscriptionProgress()) + cn.M(1.7f)) - cn.M(12.0f)) - (eg2Var.W5.a4() ? 0.0f : cn.M(28.0f) * f2), 1.0f - eg2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        kf2 kf2Var2 = eg2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(30.0f), cn.M(32.0f));
        int Y12 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(24.0f), cn.M(32.0f));
        int Y13 = cn.Y1(1.0f - eg2Var.getVideoTranscriptionProgress(), cn.M(8.0f), cn.M(16.0f));
        Rect rect = kf2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            kf2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            kf2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        kf2Var2.F = min2;
        kf2Var2.G = min2 << 1;
        kf2 kf2Var3 = eg2Var.P4;
        if (eg2Var.C2()) {
            f5 = (eg2Var.W5.a4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        kf2Var3.B = f5;
        kf2 kf2Var4 = eg2Var.P4;
        int f9 = or2.f(eg2Var.P1 == 3 ? f4 : eg2Var.getVideoTranscriptionProgress(), l8c.u0(eg2Var.B2() ? l8c.Na : l8c.Tc, eg2Var.pc), l8c.u0(eg2Var.W5.a4() ? l8c.Dc : l8c.lk, eg2Var.pc));
        l8c.u0(l8c.s6, eg2Var.pc);
        eg2Var.W5.Z3();
        float videoTranscriptionProgress = eg2Var.P1 == 3 ? 0.0f : f4 - eg2Var.getVideoTranscriptionProgress();
        vj9 vj9Var = kf2Var4.p;
        vj9 vj9Var2 = kf2Var4.n;
        boolean z = kf2Var4.b != f9;
        kf2Var4.b = f9;
        kf2Var4.c = f9;
        int p = or2.p(f9, (int) (Color.alpha(f9) * kf2Var4.B));
        kf2Var4.a = p;
        kf2Var4.e = videoTranscriptionProgress;
        kf2Var4.d = l8c.s(p, or2.p(f9, (int) (Color.alpha(f9) * (l8c.I.o() ? 0.3f : 0.2f))));
        Paint paint = kf2Var4.f;
        if (paint == null) {
            paint = new Paint();
            kf2Var4.f = paint;
        }
        paint.setColor(kf2Var4.a);
        kf2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || kf2Var4.q == null) {
            int M2 = cn.M(f3);
            int i4 = kf2Var4.d;
            l4a h0 = l8c.h0(M2, M2, M2, M2, 0, i4, i4);
            kf2Var4.q = h0;
            h0.setCallback(kf2Var4.r);
        }
        if (z) {
            vj9Var2.d0 = true;
            vj9Var2.M(kf2Var4.c, "Artboard Outlines");
            vj9Var2.j();
            vj9Var2.F(true);
            vj9Var2.R(0L);
            int alpha = Color.alpha(f9);
            kf2Var4.m = alpha;
            vj9Var2.setAlpha(alpha);
            vj9Var.d0 = true;
            vj9Var.M(kf2Var4.c, "Artboard Outlines");
            vj9Var.j();
            vj9Var.F(true);
            vj9Var.R(0L);
            int alpha2 = Color.alpha(f9);
            kf2Var4.o = alpha2;
            vj9Var.setAlpha(alpha2);
        }
        if (kf2Var4.g == null) {
            Paint paint2 = new Paint(1);
            kf2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            kf2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        kf2Var4.g.setColor(f9);
        eg2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = cn.M(44.0f);
        eg2 eg2Var = this.a;
        canvas.translate(i, eg2Var.getMediaOffsetY() + M + eg2Var.tb + f);
        eg2Var.R4.draw(canvas);
        canvas.restore();
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var.D == 0 || !fi7Var.k.media_unread) {
            return;
        }
        l8c.Q1.setColor(l8c.u0(fi7Var.a4() ? l8c.nc : l8c.le, eg2Var.pc));
        canvas.drawCircle(cn.M(6.0f) + i + eg2Var.T4, eg2Var.getMediaOffsetY() + cn.M(51.0f) + eg2Var.tb, cn.M(3.0f), l8c.Q1);
    }

    public final void d(fi7 fi7Var, boolean z) {
        xh7 xh7Var;
        int M;
        ai7 ai7Var;
        eg2 eg2Var = this.a;
        qm9 qm9Var = eg2Var.R;
        boolean z2 = false;
        eg2Var.N9 = (eg2Var.A6 || fi7Var.k.fwd_from == null) ? false : true;
        if ((eg2Var.n6 && !fi7Var.a4() && (fi7Var.W1() < 0 || fi7Var.W1() == 2666000)) || (((fi7Var.A3() && fi7Var.L4()) || (fi7Var.K3() && fi7Var.k.fwd_from.from_id == null)) && ((xh7Var = eg2Var.O) == null || (xh7Var.l & 4) != 0))) {
            z2 = true;
        }
        eg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            M = S0 - cn.M(i + 50);
            eg2Var.j7 = Math.min(cn.M(270.0f), M);
        } else {
            int parentWidth = eg2Var.getParentWidth();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - cn.M(i + 50);
            eg2Var.j7 = Math.min(cn.M(270.0f), M);
        }
        if (eg2Var.O != null) {
            eg2Var.j7 = M;
        }
        int w0 = eg2Var.w0(M, fi7Var);
        eg2Var.setMessageObjectInternal(fi7Var);
        eg2Var.y0 = cn.M(82.0f) + eg2Var.tb;
        if (cn.M(76.0f) + w0 >= (eg2Var.j7 - eg2Var.V9) - cn.M(12.0f)) {
            eg2Var.y0 = cn.M(14.0f) + eg2Var.y0;
        }
        if (eg2Var.O != null && (ai7Var = eg2Var.N) != null && ai7Var.d.size() > 1) {
            if ((eg2Var.O.l & 4) == 0) {
                eg2Var.y0 -= cn.M(6.0f);
                eg2Var.a2 -= cn.M(6.0f);
            }
            if ((eg2Var.O.l & 8) == 0) {
                eg2Var.y0 -= cn.M(6.0f);
            }
        }
        if (eg2Var.L) {
            eg2Var.tb -= cn.M(1.0f);
        }
        qm9Var.getClass();
        qm9Var.o(M - cn.M(24.0f), 3);
        if (qm9Var.p) {
            return;
        }
        qm9Var.n = cn.M(12.0f) + qm9Var.m;
        eg2Var.k3(fi7Var);
        int i2 = qm9Var.o;
        if (i2 > eg2Var.j7) {
            eg2Var.j7 = i2;
        }
        if (cn.M(24.0f) + qm9Var.r + eg2Var.V9 > eg2Var.j7) {
            qm9Var.n = cn.M(12.0f) + qm9Var.n;
            qm9Var.k -= cn.M(12.0f);
        }
        if (!fi7Var.G0 && fi7Var.z != null) {
            qm9Var.k = cn.M(14.0f) + qm9Var.k;
        }
        eg2Var.y0 += qm9Var.n;
    }

    public final void e(fi7 fi7Var, boolean z) {
        int min;
        eg2 eg2Var = this.a;
        qm9 qm9Var = eg2Var.R;
        boolean z2 = true;
        eg2Var.N9 = !eg2Var.A6;
        if ((!eg2Var.n6 || fi7Var.a4() || (fi7Var.W1() >= 0 && fi7Var.W1() != 2666000)) && ((!fi7Var.A3() || !fi7Var.L4()) && ((!fi7Var.K3() || fi7Var.k.fwd_from.from_id != null) && (!eg2Var.g7 || fi7Var.a4() || (!eg2Var.r6 && (!eg2Var.s6 || !eg2Var.e7)))))) {
            z2 = false;
        }
        eg2Var.D9 = z2;
        int i = 52;
        if (cn.S1()) {
            int S0 = cn.S0();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - cn.M(i + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        } else {
            int parentWidth = eg2Var.getParentWidth();
            if (eg2Var.f7) {
                i = 71;
            } else if (!z) {
                i = eg2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - cn.M(i + 50), cn.M(270.0f));
            eg2Var.j7 = min;
        }
        eg2Var.w0(min, fi7Var);
        eg2Var.setMessageObjectInternal(fi7Var);
        int M = cn.M(70.0f);
        int i2 = eg2Var.tb;
        eg2Var.y0 = M + i2;
        if (eg2Var.L) {
            eg2Var.tb = i2 - cn.M(1.0f);
        }
        qm9Var.getClass();
        qm9Var.o(min - cn.M(fi7Var.a4() ? 32.0f : 24.0f), 3);
        if (qm9Var.p) {
            return;
        }
        qm9Var.n = qm9Var.m;
        if (TextUtils.isEmpty(fi7Var.z)) {
            qm9Var.n = cn.M(12.0f) + qm9Var.n;
        } else {
            qm9Var.n = cn.M(8.0f) + qm9Var.n;
        }
        int i3 = qm9Var.o;
        if (i3 > eg2Var.j7) {
            eg2Var.j7 = i3;
        }
        int M2 = cn.M(6.0f) + eg2Var.V9;
        if (fi7.m4(fi7Var.k) && !fi7Var.y4()) {
            M2 -= cn.M(3.0f);
        } else if (fi7Var.a4()) {
            M2 += cn.M(20.5f);
        }
        int extraTimeX = eg2Var.getExtraTimeX() + M2;
        if (!eg2Var.G2() && qm9Var.r + extraTimeX >= eg2Var.j7) {
            qm9Var.n = cn.M(12.0f) + qm9Var.n;
            qm9Var.k -= cn.M(12.0f);
        }
        eg2Var.y0 += qm9Var.n;
    }
}
