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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ke2 {
    public final bf2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ke2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        ug7 ug7Var;
        bf2 bf2Var = this.a;
        qe2 qe2Var = bf2Var.J4;
        if2 if2Var = bf2Var.Hb;
        RadialProgress2 radialProgress2 = bf2Var.T0;
        if (bf2Var.W5.T3()) {
            j6c.I2.setColor(j6c.u0(j6c.ec, bf2Var.pc));
            j6c.J2.setColor(j6c.u0(bf2Var.B2() ? j6c.Xb : j6c.Wb, bf2Var.pc));
            j6c.H2.setColor(j6c.u0(bf2Var.B2() ? j6c.gc : j6c.fc, bf2Var.pc));
            radialProgress2.d = j6c.u0((bf2Var.B2() || bf2Var.V3) ? j6c.cc : j6c.bc, bf2Var.pc);
        } else {
            ar9 ar9Var = bf2Var.w8;
            if (ar9Var == null || !bf2Var.U1) {
                j6c.I2.setColor(j6c.u0(j6c.ce, bf2Var.pc));
                j6c.J2.setColor(j6c.u0(bf2Var.B2() ? j6c.be : j6c.ae, bf2Var.pc));
                j6c.H2.setColor(j6c.u0(bf2Var.B2() ? j6c.ee : j6c.de, bf2Var.pc));
                radialProgress2.d = j6c.u0((bf2Var.B2() || bf2Var.V3) ? j6c.Ud : j6c.Td, bf2Var.pc);
            } else {
                j6c.I2.setColor(ar9Var.h());
                j6c.J2.setColor(j6c.b(j6c.u0(bf2Var.B2() ? j6c.be : j6c.ae, bf2Var.pc), bf2Var.w8.h()));
                j6c.H2.setColor(j6c.b(j6c.u0(bf2Var.B2() ? j6c.ee : j6c.de, bf2Var.pc), bf2Var.w8.h()));
                radialProgress2.d = j6c.b(j6c.u0((bf2Var.B2() || bf2Var.V3) ? j6c.Ud : j6c.Td, bf2Var.pc), bf2Var.w8.h());
                qe2 qe2Var2 = bf2Var.J4;
                int b = j6c.b(j6c.u0(j6c.fe, bf2Var.pc), bf2Var.w8.h());
                int b2 = j6c.b(j6c.u0(j6c.ge, bf2Var.pc), bf2Var.w8.h());
                int i = j6c.ie;
                qe2Var2.f(b, b2, j6c.b(j6c.u0(i, bf2Var.pc), bf2Var.w8.h()), j6c.b(j6c.u0(i, bf2Var.pc), bf2Var.w8.h()), j6c.b(j6c.u0(j6c.he, bf2Var.pc), bf2Var.w8.h()));
            }
        }
        float f3 = if2Var.x0 ? if2Var.h0 : 0.0f;
        sf7 sf7Var = bf2Var.B2() ? bf2Var.U6 : bf2Var.T6;
        radialProgress2.i.B = sf7Var;
        radialProgress2.j.B = sf7Var;
        radialProgress2.I = 1.0f;
        if (bf2Var.R1 && (ug7Var = bf2Var.W5) != null && ug7Var.x2() && bf2Var.W5.t4()) {
            if (bf2Var.W5.O0) {
                float f4 = bf2Var.la;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= bf2Var.la;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(bf2Var.U4 + f3 + this.e, bf2Var.getMediaOffsetY() + cm.M(13.0f) + bf2Var.tb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(bf2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                bf2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            bf2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = bf2Var.N4;
            if (if2Var.x0) {
                f9 += if2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = bf2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (qe2Var.f - jfa.E) + f10 + cm.M(24.0f), cm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(bf2Var.M4 + f3, f9);
            qe2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = bf2Var.U4 + f3 + this.g;
            float mediaOffsetY = bf2Var.getMediaOffsetY() + cm.M(35.0f) + bf2Var.tb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float z = nk4.z(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(z, z, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + bf2Var.U4, bf2Var.getMediaOffsetY() + cm.M(57.0f) + bf2Var.tb);
        bf2Var.R4.draw(canvas);
        canvas.restore();
        if (bf2Var.O3()) {
            if (bf2Var.W5.T3()) {
                drawable = bf2Var.c2(bf2Var.B2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = bf2Var.B2() ? j6c.X3 : j6c.W3;
            }
            int M = ((((int) f) + bf2Var.j7) - cm.M(bf2Var.W5.D == 0 ? 58.0f : 48.0f)) - cm.M(bf2Var.U1 ? 18.0f : 0.0f);
            bf2Var.Y3 = M;
            int M2 = ((int) f2) - cm.M(2.0f);
            bf2Var.Z3 = M2;
            ch0.r(M, M2, drawable);
            float f13 = if2Var.L1;
            if (f13 != 1.0f && if2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (if2Var.L1 == 1.0f || !if2Var.i2) {
                return;
            }
            drawable.setAlpha(v18.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float U1;
        float f3;
        float f4;
        canvas.save();
        bf2 bf2Var = this.a;
        if2 if2Var = bf2Var.Hb;
        int min = Math.min(bf2Var.g2(i), cm.M(bf2Var.I ? 6.0f : 0.0f) + (bf2Var.getCurrentBackgroundRight() - bf2Var.getCurrentBackgroundLeft())) - cm.M((bf2Var.U1 ? 10 : 0) + 128);
        if (bf2Var.P4 == null) {
            je2 je2Var = new je2(this, bf2Var, bf2Var.K4);
            bf2Var.P4 = je2Var;
            ug7 ug7Var = bf2Var.W5;
            TLRPC.Message message = ug7Var.k;
            je2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && nlc.p(ug7Var), false);
            bf2Var.P4.w(nlc.o(bf2Var.W5), false);
            bf2Var.P4.x(nlc.A(bf2Var.W5), false);
        }
        if (bf2Var.Z8 != 0) {
            this.b = cm.U1(le9.w(21.0f, i, min), bf2Var.l9, 1.0f - bf2Var.getVideoTranscriptionProgress());
            U1 = cm.U1(cm.M(3.0f) + bf2Var.N4, bf2Var.m9 - cm.M(40.0f), 1.0f - bf2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = le9.w(21.0f, i, min);
            ug7 ug7Var2 = bf2Var.W5;
            this.b = cm.U1(w, (ug7Var2 == null || !ug7Var2.T3()) ? bf2Var.w2() ? Math.min(bf2Var.getPhotoImage().v() + cm.M(8.0f), bf2Var.getCompactRight() - cm.M(32.0f)) : (cm.M(8.0f) + bf2Var.getCurrentBackgroundRight()) - (cm.M(40.0f) * f2) : (cm.M(28.0f) * f2) + (bf2Var.getCurrentBackgroundLeft() - cm.M(40.0f)), 1.0f - bf2Var.getVideoTranscriptionProgress());
            float M = (bf2Var.m7 + if2Var.j0) - cm.M(28 - (bf2Var.M ? 2 : 0));
            wk9 wk9Var = bf2Var.R;
            if (!wk9Var.p) {
                M -= wk9Var.i(if2Var.L1);
            }
            U1 = cm.U1(cm.M(3.0f) + bf2Var.N4, ((cm.U1(M, (bf2Var.getMediaOffsetY() + (cm.M(44.0f) + bf2Var.tb)) - cm.M(1.7f), bf2Var.getVideoTranscriptionProgress()) + cm.M(1.7f)) - cm.M(12.0f)) - (bf2Var.W5.T3() ? 0.0f : cm.M(28.0f) * f2), 1.0f - bf2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        je2 je2Var2 = bf2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) U1;
        int X1 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(30.0f), cm.M(32.0f));
        int X12 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(24.0f), cm.M(32.0f));
        int X13 = cm.X1(1.0f - bf2Var.getVideoTranscriptionProgress(), cm.M(8.0f), cm.M(16.0f));
        Rect rect = je2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = X1 / 2.0f;
            float f6 = X13;
            float f7 = X12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            je2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            je2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + X1, i3 + X12);
        int min2 = Math.min(Math.min(X1, X12) / 2, X13);
        je2Var2.E = min2;
        je2Var2.F = min2 << 1;
        je2 je2Var3 = bf2Var.P4;
        int f8 = lq2.f(bf2Var.P1 == 3 ? f4 : bf2Var.getVideoTranscriptionProgress(), j6c.u0(bf2Var.w2() ? j6c.Na : j6c.Tc, bf2Var.pc), j6c.u0(bf2Var.W5.T3() ? j6c.Dc : j6c.lk, bf2Var.pc));
        j6c.u0(j6c.s6, bf2Var.pc);
        bf2Var.W5.S3();
        float videoTranscriptionProgress = bf2Var.P1 == 3 ? 0.0f : f4 - bf2Var.getVideoTranscriptionProgress();
        bi9 bi9Var = je2Var3.p;
        bi9 bi9Var2 = je2Var3.n;
        boolean z = je2Var3.b != f8;
        je2Var3.b = f8;
        je2Var3.c = f8;
        int o = lq2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        je2Var3.a = o;
        je2Var3.e = videoTranscriptionProgress;
        je2Var3.d = j6c.s(o, lq2.o(f8, (int) (Color.alpha(f8) * (j6c.I.o() ? 0.3f : 0.2f))));
        Paint paint = je2Var3.f;
        if (paint == null) {
            paint = new Paint();
            je2Var3.f = paint;
        }
        paint.setColor(je2Var3.a);
        je2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || je2Var3.q == null) {
            int M2 = cm.M(f3);
            int i4 = je2Var3.d;
            w2a g0 = j6c.g0(M2, M2, M2, M2, 0, i4, i4);
            je2Var3.q = g0;
            g0.setCallback(je2Var3.r);
        }
        if (z) {
            bi9Var2.d0 = true;
            bi9Var2.M(je2Var3.c, "Artboard Outlines");
            bi9Var2.j();
            bi9Var2.F(true);
            bi9Var2.R(0L);
            int alpha = Color.alpha(f8);
            je2Var3.m = alpha;
            bi9Var2.setAlpha(alpha);
            bi9Var.d0 = true;
            bi9Var.M(je2Var3.c, "Artboard Outlines");
            bi9Var.j();
            bi9Var.F(true);
            bi9Var.R(0L);
            int alpha2 = Color.alpha(f8);
            je2Var3.o = alpha2;
            bi9Var.setAlpha(alpha2);
        }
        if (je2Var3.g == null) {
            Paint paint2 = new Paint(1);
            je2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            je2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        je2Var3.g.setColor(f8);
        bf2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = cm.M(44.0f);
        bf2 bf2Var = this.a;
        canvas.translate(i, bf2Var.getMediaOffsetY() + M + bf2Var.tb + f);
        bf2Var.R4.draw(canvas);
        canvas.restore();
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var.D == 0 || !ug7Var.k.media_unread) {
            return;
        }
        j6c.Q1.setColor(j6c.u0(ug7Var.T3() ? j6c.nc : j6c.le, bf2Var.pc));
        canvas.drawCircle(cm.M(6.0f) + i + bf2Var.T4, bf2Var.getMediaOffsetY() + cm.M(51.0f) + bf2Var.tb, cm.M(3.0f), j6c.Q1);
    }

    public final void d(ug7 ug7Var, boolean z) {
        mg7 mg7Var;
        int M;
        pg7 pg7Var;
        bf2 bf2Var = this.a;
        wk9 wk9Var = bf2Var.R;
        int i = 0;
        bf2Var.N9 = (bf2Var.A6 || ug7Var.k.fwd_from == null) ? false : true;
        bf2Var.D9 = (bf2Var.n6 && !ug7Var.T3() && (ug7Var.S1() < 0 || ug7Var.S1() == 2666000)) || (((ug7Var.t3() && ug7Var.E4()) || (ug7Var.D3() && ug7Var.k.fwd_from.from_id == null)) && ((mg7Var = bf2Var.O) == null || (mg7Var.l & 4) != 0));
        if (cm.R1()) {
            int R0 = cm.R0();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - cm.M(i + 50);
            bf2Var.j7 = Math.min(cm.M(270.0f), M);
        } else {
            int parentWidth = bf2Var.getParentWidth();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - cm.M(i + 50);
            bf2Var.j7 = Math.min(cm.M(270.0f), M);
        }
        if (bf2Var.O != null) {
            bf2Var.j7 = M;
        }
        int u0 = bf2Var.u0(M, ug7Var);
        bf2Var.setMessageObjectInternal(ug7Var);
        bf2Var.y0 = cm.M(82.0f) + bf2Var.tb;
        if (cm.M(76.0f) + u0 >= (bf2Var.j7 - bf2Var.V9) - cm.M(12.0f)) {
            bf2Var.y0 = cm.M(14.0f) + bf2Var.y0;
        }
        if (bf2Var.O != null && (pg7Var = bf2Var.N) != null && pg7Var.d.size() > 1) {
            if ((bf2Var.O.l & 4) == 0) {
                bf2Var.y0 -= cm.M(6.0f);
                bf2Var.a2 -= cm.M(6.0f);
            }
            if ((bf2Var.O.l & 8) == 0) {
                bf2Var.y0 -= cm.M(6.0f);
            }
        }
        if (bf2Var.L) {
            bf2Var.tb -= cm.M(1.0f);
        }
        wk9Var.getClass();
        wk9Var.o(M - cm.M(24.0f), 3);
        if (wk9Var.p) {
            return;
        }
        wk9Var.n = cm.M(12.0f) + wk9Var.m;
        bf2Var.c3(ug7Var);
        int i2 = wk9Var.o;
        if (i2 > bf2Var.j7) {
            bf2Var.j7 = i2;
        }
        if (cm.M(24.0f) + wk9Var.r + bf2Var.V9 > bf2Var.j7) {
            wk9Var.n = cm.M(12.0f) + wk9Var.n;
            wk9Var.k -= cm.M(12.0f);
        }
        if (!ug7Var.G0 && ug7Var.z != null) {
            wk9Var.k = cm.M(14.0f) + wk9Var.k;
        }
        bf2Var.y0 += wk9Var.n;
    }

    public final void e(ug7 ug7Var, boolean z) {
        int min;
        bf2 bf2Var = this.a;
        wk9 wk9Var = bf2Var.R;
        boolean z2 = true;
        bf2Var.N9 = !bf2Var.A6;
        int i = 0;
        if ((!bf2Var.n6 || ug7Var.T3() || (ug7Var.S1() >= 0 && ug7Var.S1() != 2666000)) && ((!ug7Var.t3() || !ug7Var.E4()) && ((!ug7Var.D3() || ug7Var.k.fwd_from.from_id != null) && (!bf2Var.g7 || ug7Var.T3() || (!bf2Var.r6 && (!bf2Var.s6 || !bf2Var.e7)))))) {
            z2 = false;
        }
        bf2Var.D9 = z2;
        if (cm.R1()) {
            int R0 = cm.R0();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - cm.M(i + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        } else {
            int parentWidth = bf2Var.getParentWidth();
            if (bf2Var.f7) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - cm.M(i + 50), cm.M(270.0f));
            bf2Var.j7 = min;
        }
        bf2Var.u0(min, ug7Var);
        bf2Var.setMessageObjectInternal(ug7Var);
        int M = cm.M(70.0f);
        int i2 = bf2Var.tb;
        bf2Var.y0 = M + i2;
        if (bf2Var.L) {
            bf2Var.tb = i2 - cm.M(1.0f);
        }
        wk9Var.getClass();
        wk9Var.o(min - cm.M(ug7Var.T3() ? 32.0f : 24.0f), 3);
        if (wk9Var.p) {
            return;
        }
        wk9Var.n = wk9Var.m;
        if (TextUtils.isEmpty(ug7Var.z)) {
            wk9Var.n = cm.M(12.0f) + wk9Var.n;
        } else {
            wk9Var.n = cm.M(8.0f) + wk9Var.n;
        }
        int i3 = wk9Var.o;
        if (i3 > bf2Var.j7) {
            bf2Var.j7 = i3;
        }
        int M2 = cm.M(6.0f) + bf2Var.V9;
        if (ug7.f4(ug7Var.k) && !ug7Var.r4()) {
            M2 -= cm.M(3.0f);
        } else if (ug7Var.T3()) {
            M2 += cm.M(20.5f);
        }
        int extraTimeX = bf2Var.getExtraTimeX() + M2;
        if (!bf2Var.z2() && wk9Var.r + extraTimeX >= bf2Var.j7) {
            wk9Var.n = cm.M(12.0f) + wk9Var.n;
            wk9Var.k -= cm.M(12.0f);
        }
        bf2Var.y0 += wk9Var.n;
    }
}
