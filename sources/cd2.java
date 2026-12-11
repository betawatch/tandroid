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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cd2 {
    public final td2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public cd2(td2 td2Var) {
        this.a = td2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        ca7 ca7Var;
        td2 td2Var = this.a;
        id2 id2Var = td2Var.F4;
        ae2 ae2Var = td2Var.xb;
        RadialProgress2 radialProgress2 = td2Var.P0;
        if (td2Var.S5.P3()) {
            jwb.O2.setColor(jwb.w0(jwb.kc, td2Var.fc));
            jwb.P2.setColor(jwb.w0(td2Var.B2() ? jwb.dc : jwb.cc, td2Var.fc));
            jwb.N2.setColor(jwb.w0(td2Var.B2() ? jwb.mc : jwb.lc, td2Var.fc));
            radialProgress2.d = jwb.w0((td2Var.B2() || td2Var.R3) ? jwb.ic : jwb.hc, td2Var.fc);
        } else {
            ui9 ui9Var = td2Var.q8;
            if (ui9Var == null || !td2Var.Q1) {
                jwb.O2.setColor(jwb.w0(jwb.ie, td2Var.fc));
                jwb.P2.setColor(jwb.w0(td2Var.B2() ? jwb.he : jwb.ge, td2Var.fc));
                jwb.N2.setColor(jwb.w0(td2Var.B2() ? jwb.ke : jwb.je, td2Var.fc));
                radialProgress2.d = jwb.w0((td2Var.B2() || td2Var.R3) ? jwb.ae : jwb.Zd, td2Var.fc);
            } else {
                jwb.O2.setColor(ui9Var.h());
                jwb.P2.setColor(jwb.b(jwb.w0(td2Var.B2() ? jwb.he : jwb.ge, td2Var.fc), td2Var.q8.h()));
                jwb.N2.setColor(jwb.b(jwb.w0(td2Var.B2() ? jwb.ke : jwb.je, td2Var.fc), td2Var.q8.h()));
                radialProgress2.d = jwb.b(jwb.w0((td2Var.B2() || td2Var.R3) ? jwb.ae : jwb.Zd, td2Var.fc), td2Var.q8.h());
                id2 id2Var2 = td2Var.F4;
                int b = jwb.b(jwb.w0(jwb.le, td2Var.fc), td2Var.q8.h());
                int b2 = jwb.b(jwb.w0(jwb.me, td2Var.fc), td2Var.q8.h());
                int i = jwb.oe;
                id2Var2.f(b, b2, jwb.b(jwb.w0(i, td2Var.fc), td2Var.q8.h()), jwb.b(jwb.w0(i, td2Var.fc), td2Var.q8.h()), jwb.b(jwb.w0(jwb.ne, td2Var.fc), td2Var.q8.h()));
            }
        }
        float f3 = ae2Var.x0 ? ae2Var.h0 : 0.0f;
        b97 b97Var = td2Var.B2() ? td2Var.O6 : td2Var.N6;
        radialProgress2.i.B = b97Var;
        radialProgress2.j.B = b97Var;
        radialProgress2.I = 1.0f;
        if (td2Var.N1 && (ca7Var = td2Var.S5) != null && ca7Var.u2() && td2Var.S5.p4()) {
            if (td2Var.S5.O0) {
                float f4 = td2Var.ba;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= td2Var.ba;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(td2Var.Q4 + f3 + this.e, td2Var.getMediaOffsetY() + am.M(13.0f) + td2Var.jb);
        this.d.draw(canvas);
        canvas.restore();
        boolean I = MediaController.y().I(td2Var.S5);
        float f5 = this.h;
        if (I) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                td2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            td2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = td2Var.J4;
            if (ae2Var.x0) {
                f9 += ae2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = td2Var.I4 + f3;
                canvas.saveLayerAlpha(f10, f9, (id2Var.f - i6a.E) + f10 + am.M(24.0f), am.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(td2Var.I4 + f3, f9);
            id2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = td2Var.Q4 + f3 + this.g;
            float mediaOffsetY = td2Var.getMediaOffsetY() + am.M(35.0f) + td2Var.jb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = ah4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + td2Var.Q4, td2Var.getMediaOffsetY() + am.M(57.0f) + td2Var.jb);
        td2Var.N4.draw(canvas);
        canvas.restore();
        if (td2Var.J3()) {
            if (td2Var.S5.P3()) {
                drawable = td2Var.d2(td2Var.B2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = td2Var.B2() ? jwb.d4 : jwb.c4;
            }
            int M = ((((int) f) + td2Var.d7) - am.M(td2Var.S5.D == 0 ? 58.0f : 48.0f)) - am.M(td2Var.Q1 ? 18.0f : 0.0f);
            td2Var.U3 = M;
            int M2 = ((int) f2) - am.M(2.0f);
            td2Var.V3 = M2;
            rg0.s(M, M2, drawable);
            float f13 = ae2Var.L1;
            if (f13 != 1.0f && ae2Var.i2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (ae2Var.L1 == 1.0f || !ae2Var.i2) {
                return;
            }
            drawable.setAlpha(ru7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float U1;
        float f3;
        float f4;
        canvas.save();
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        int M = (am.M(td2Var.F ? 6.0f : 0.0f) + (td2Var.getCurrentBackgroundRight() - td2Var.getCurrentBackgroundLeft())) - am.M((td2Var.Q1 ? 10 : 0) + 128);
        if (td2Var.L4 == null) {
            bd2 bd2Var = new bd2(this, td2Var, td2Var.G4);
            td2Var.L4 = bd2Var;
            ca7 ca7Var = td2Var.S5;
            TLRPC.Message message = ca7Var.k;
            bd2Var.y(message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && abc.p(ca7Var), false);
            td2Var.L4.w(abc.o(td2Var.S5), false);
            td2Var.L4.x(abc.A(td2Var.S5), false);
        }
        if (td2Var.T8 != 0) {
            this.b = am.U1(gp9.w(21.0f, i, M), td2Var.f9, 1.0f - td2Var.getVideoTranscriptionProgress());
            U1 = am.U1(am.M(3.0f) + td2Var.J4, td2Var.g9 - am.M(40.0f), 1.0f - td2Var.getVideoTranscriptionProgress());
            this.c = U1;
        } else {
            float w = gp9.w(21.0f, i, M);
            ca7 ca7Var2 = td2Var.S5;
            this.b = am.U1(w, (ca7Var2 == null || !ca7Var2.P3()) ? td2Var.w2() ? Math.min(td2Var.getPhotoImage().w() + am.M(8.0f), td2Var.getCompactRight() - am.M(32.0f)) : (am.M(8.0f) + td2Var.getCurrentBackgroundRight()) - (am.M(40.0f) * f2) : (am.M(28.0f) * f2) + (td2Var.getCurrentBackgroundLeft() - am.M(40.0f)), 1.0f - td2Var.getVideoTranscriptionProgress());
            float M2 = (td2Var.g7 + ae2Var.j0) - am.M(28 - (td2Var.J ? 2 : 0));
            tc9 tc9Var = td2Var.N;
            if (!tc9Var.p) {
                M2 -= tc9Var.i(ae2Var.L1);
            }
            U1 = am.U1(am.M(3.0f) + td2Var.J4, ((am.U1(M2, (td2Var.getMediaOffsetY() + (am.M(44.0f) + td2Var.jb)) - am.M(1.7f), td2Var.getVideoTranscriptionProgress()) + am.M(1.7f)) - am.M(12.0f)) - (td2Var.S5.P3() ? 0.0f : am.M(28.0f) * f2), 1.0f - td2Var.getVideoTranscriptionProgress());
            this.c = U1;
        }
        bd2 bd2Var2 = td2Var.L4;
        int i2 = (int) this.b;
        int i3 = (int) U1;
        int X1 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(30.0f), am.M(32.0f));
        int X12 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(24.0f), am.M(32.0f));
        int X13 = am.X1(1.0f - td2Var.getVideoTranscriptionProgress(), am.M(8.0f), am.M(16.0f));
        Rect rect = bd2Var2.u;
        if (X1 == rect.width() && X12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f5 = X1 / 2.0f;
            float f6 = X13;
            float f7 = X12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            bd2Var2.G = (float) ((Math.atan((f5 - f6) / f7) * 180.0d) / 3.141592653589793d);
            bd2Var2.H = (float) ((Math.atan(f5 / (f7 - f6)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + X1, i3 + X12);
        int min = Math.min(Math.min(X1, X12) / 2, X13);
        bd2Var2.E = min;
        bd2Var2.F = min << 1;
        bd2 bd2Var3 = td2Var.L4;
        int f8 = vo2.f(td2Var.L1 == 3 ? f4 : td2Var.getVideoTranscriptionProgress(), jwb.w0(td2Var.w2() ? jwb.Ta : jwb.Zc, td2Var.fc), jwb.w0(td2Var.S5.P3() ? jwb.Jc : jwb.rk, td2Var.fc));
        jwb.w0(jwb.y6, td2Var.fc);
        td2Var.S5.O3();
        float videoTranscriptionProgress = td2Var.L1 == 3 ? 0.0f : f4 - td2Var.getVideoTranscriptionProgress();
        z99 z99Var = bd2Var3.p;
        z99 z99Var2 = bd2Var3.n;
        boolean z = bd2Var3.b != f8;
        bd2Var3.b = f8;
        bd2Var3.c = f8;
        int o = vo2.o(f8, (int) (Color.alpha(f8) * 0.156f));
        bd2Var3.a = o;
        bd2Var3.e = videoTranscriptionProgress;
        bd2Var3.d = jwb.v(o, vo2.o(f8, (int) (Color.alpha(f8) * (jwb.I.o() ? 0.3f : 0.2f))));
        Paint paint = bd2Var3.f;
        if (paint == null) {
            paint = new Paint();
            bd2Var3.f = paint;
        }
        paint.setColor(bd2Var3.a);
        bd2Var3.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || bd2Var3.q == null) {
            int M3 = am.M(f3);
            int i4 = bd2Var3.d;
            pg0 i0 = jwb.i0(M3, M3, M3, M3, 0, i4, i4);
            bd2Var3.q = i0;
            i0.setCallback(bd2Var3.r);
        }
        if (z) {
            z99Var2.a0 = true;
            z99Var2.M(bd2Var3.c, "Artboard Outlines");
            z99Var2.j();
            z99Var2.F(true);
            z99Var2.R(0L);
            int alpha = Color.alpha(f8);
            bd2Var3.m = alpha;
            z99Var2.setAlpha(alpha);
            z99Var.a0 = true;
            z99Var.M(bd2Var3.c, "Artboard Outlines");
            z99Var.j();
            z99Var.F(true);
            z99Var.R(0L);
            int alpha2 = Color.alpha(f8);
            bd2Var3.o = alpha2;
            z99Var.setAlpha(alpha2);
        }
        if (bd2Var3.g == null) {
            Paint paint2 = new Paint(1);
            bd2Var3.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            bd2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        bd2Var3.g.setColor(f8);
        td2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = am.M(44.0f);
        td2 td2Var = this.a;
        canvas.translate(i, td2Var.getMediaOffsetY() + M + td2Var.jb + f);
        td2Var.N4.draw(canvas);
        canvas.restore();
        ca7 ca7Var = td2Var.S5;
        if (ca7Var.D == 0 || !ca7Var.k.media_unread) {
            return;
        }
        jwb.S1.setColor(jwb.w0(ca7Var.P3() ? jwb.tc : jwb.re, td2Var.fc));
        canvas.drawCircle(am.M(6.0f) + i + td2Var.P4, td2Var.getMediaOffsetY() + am.M(51.0f) + td2Var.jb, am.M(3.0f), jwb.S1);
    }

    public final void d(ca7 ca7Var, boolean z) {
        u97 u97Var;
        int M;
        x97 x97Var;
        td2 td2Var = this.a;
        tc9 tc9Var = td2Var.N;
        int i = 0;
        td2Var.H9 = (td2Var.w6 || ca7Var.k.fwd_from == null) ? false : true;
        td2Var.x9 = (td2Var.j6 && !ca7Var.P3() && (ca7Var.Q1() < 0 || ca7Var.Q1() == 2666000)) || (((ca7Var.p3() && ca7Var.A4()) || (ca7Var.z3() && ca7Var.k.fwd_from.from_id == null)) && ((u97Var = td2Var.L) == null || (u97Var.l & 4) != 0));
        if (am.R1()) {
            int R0 = am.R0();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = R0 - am.M(i + 50);
            td2Var.d7 = Math.min(am.M(270.0f), M);
        } else {
            int parentWidth = td2Var.getParentWidth();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - am.M(i + 50);
            td2Var.d7 = Math.min(am.M(270.0f), M);
        }
        if (td2Var.L != null) {
            td2Var.d7 = M;
        }
        int w0 = td2Var.w0(M, ca7Var);
        td2Var.setMessageObjectInternal(ca7Var);
        td2Var.u0 = am.M(82.0f) + td2Var.jb;
        if (am.M(76.0f) + w0 >= (td2Var.d7 - td2Var.P9) - am.M(12.0f)) {
            td2Var.u0 = am.M(14.0f) + td2Var.u0;
        }
        if (td2Var.L != null && (x97Var = td2Var.K) != null && x97Var.d.size() > 1) {
            if ((td2Var.L.l & 4) == 0) {
                td2Var.u0 -= am.M(6.0f);
                td2Var.W1 -= am.M(6.0f);
            }
            if ((td2Var.L.l & 8) == 0) {
                td2Var.u0 -= am.M(6.0f);
            }
        }
        if (td2Var.I) {
            td2Var.jb -= am.M(1.0f);
        }
        tc9Var.getClass();
        tc9Var.o(M - am.M(24.0f), 3);
        if (tc9Var.p) {
            return;
        }
        tc9Var.n = am.M(12.0f) + tc9Var.m;
        td2Var.b3(ca7Var);
        int i2 = tc9Var.o;
        if (i2 > td2Var.d7) {
            td2Var.d7 = i2;
        }
        if (am.M(24.0f) + tc9Var.r + td2Var.P9 > td2Var.d7) {
            tc9Var.n = am.M(12.0f) + tc9Var.n;
            tc9Var.k -= am.M(12.0f);
        }
        if (!ca7Var.G0 && ca7Var.z != null) {
            tc9Var.k = am.M(14.0f) + tc9Var.k;
        }
        td2Var.u0 += tc9Var.n;
    }

    public final void e(ca7 ca7Var, boolean z) {
        int min;
        td2 td2Var = this.a;
        tc9 tc9Var = td2Var.N;
        boolean z2 = true;
        td2Var.H9 = !td2Var.w6;
        int i = 0;
        if ((!td2Var.j6 || ca7Var.P3() || (ca7Var.Q1() >= 0 && ca7Var.Q1() != 2666000)) && ((!ca7Var.p3() || !ca7Var.A4()) && ((!ca7Var.z3() || ca7Var.k.fwd_from.from_id != null) && (!td2Var.a7 || ca7Var.P3() || (!td2Var.n6 && (!td2Var.o6 || !td2Var.Y6)))))) {
            z2 = false;
        }
        td2Var.x9 = z2;
        if (am.R1()) {
            int R0 = am.R0();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(R0 - am.M(i + 50), am.M(270.0f));
            td2Var.d7 = min;
        } else {
            int parentWidth = td2Var.getParentWidth();
            if (td2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - am.M(i + 50), am.M(270.0f));
            td2Var.d7 = min;
        }
        td2Var.w0(min, ca7Var);
        td2Var.setMessageObjectInternal(ca7Var);
        int M = am.M(70.0f);
        int i2 = td2Var.jb;
        td2Var.u0 = M + i2;
        if (td2Var.I) {
            td2Var.jb = i2 - am.M(1.0f);
        }
        tc9Var.getClass();
        tc9Var.o(min - am.M(ca7Var.P3() ? 32.0f : 24.0f), 3);
        if (tc9Var.p) {
            return;
        }
        tc9Var.n = tc9Var.m;
        if (TextUtils.isEmpty(ca7Var.z)) {
            tc9Var.n = am.M(12.0f) + tc9Var.n;
        } else {
            tc9Var.n = am.M(8.0f) + tc9Var.n;
        }
        int i3 = tc9Var.o;
        if (i3 > td2Var.d7) {
            td2Var.d7 = i3;
        }
        int M2 = am.M(6.0f) + td2Var.P9;
        if (ca7.b4(ca7Var.k) && !ca7Var.n4()) {
            M2 -= am.M(3.0f);
        } else if (ca7Var.P3()) {
            M2 += am.M(20.5f);
        }
        int extraTimeX = td2Var.getExtraTimeX() + M2;
        if (!td2Var.z2() && tc9Var.r + extraTimeX >= td2Var.d7) {
            tc9Var.n = am.M(12.0f) + tc9Var.n;
            tc9Var.k -= am.M(12.0f);
        }
        td2Var.u0 += tc9Var.n;
    }
}
