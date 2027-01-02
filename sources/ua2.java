// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ua2 {
    public final nb2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public ua2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x01cb, code lost:
    
        if (r3 < 1.0f) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f, float f2) {
        Drawable drawable;
        n57 n57Var;
        nb2 nb2Var = this.a;
        cb2 cb2Var = nb2Var.J4;
        tb2 tb2Var = nb2Var.Vb;
        RadialProgress2 radialProgress2 = nb2Var.T0;
        if (nb2Var.W5.c4()) {
            eve.I2.setColor(eve.u0(eve.ec, nb2Var.Dc));
            eve.J2.setColor(eve.u0(nb2Var.M2() ? eve.Xb : eve.Wb, nb2Var.Dc));
            eve.H2.setColor(eve.u0(nb2Var.M2() ? eve.gc : eve.fc, nb2Var.Dc));
            radialProgress2.d = eve.u0((nb2Var.M2() || nb2Var.V3) ? eve.cc : eve.bc, nb2Var.Dc);
        } else {
            wb9 wb9Var = nb2Var.w8;
            if (wb9Var == null || !nb2Var.U1) {
                eve.I2.setColor(eve.u0(eve.ce, nb2Var.Dc));
                eve.J2.setColor(eve.u0(nb2Var.M2() ? eve.be : eve.ae, nb2Var.Dc));
                eve.H2.setColor(eve.u0(nb2Var.M2() ? eve.ee : eve.de, nb2Var.Dc));
                radialProgress2.d = eve.u0((nb2Var.M2() || nb2Var.V3) ? eve.Ud : eve.Td, nb2Var.Dc);
            } else {
                eve.I2.setColor(wb9Var.h());
                eve.J2.setColor(eve.b(eve.u0(nb2Var.M2() ? eve.be : eve.ae, nb2Var.Dc), nb2Var.w8.h()));
                eve.H2.setColor(eve.b(eve.u0(nb2Var.M2() ? eve.ee : eve.de, nb2Var.Dc), nb2Var.w8.h()));
                radialProgress2.d = eve.b(eve.u0((nb2Var.M2() || nb2Var.V3) ? eve.Ud : eve.Td, nb2Var.Dc), nb2Var.w8.h());
                cb2 cb2Var2 = nb2Var.J4;
                int b = eve.b(eve.u0(eve.fe, nb2Var.Dc), nb2Var.w8.h());
                int b2 = eve.b(eve.u0(eve.ge, nb2Var.Dc), nb2Var.w8.h());
                int i = eve.ie;
                cb2Var2.f(b, b2, eve.b(eve.u0(i, nb2Var.Dc), nb2Var.w8.h()), eve.b(eve.u0(i, nb2Var.Dc), nb2Var.w8.h()), eve.b(eve.u0(eve.he, nb2Var.Dc), nb2Var.w8.h()));
            }
        }
        float f3 = tb2Var.x0 ? tb2Var.h0 : 0.0f;
        q47 q47Var = nb2Var.M2() ? nb2Var.U6 : nb2Var.T6;
        radialProgress2.i.B = q47Var;
        radialProgress2.j.B = q47Var;
        radialProgress2.I = 1.0f;
        if (nb2Var.R1 && (n57Var = nb2Var.W5) != null && n57Var.E2() && nb2Var.W5.C4()) {
            if (nb2Var.W5.O0) {
                float f4 = nb2Var.ya;
                if (f4 != 0.0f) {
                }
            }
            radialProgress2.I *= nb2Var.ya;
        }
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(nb2Var.U4 + f3 + this.e, nb2Var.getMediaOffsetY() + pm.M(13.0f) + nb2Var.Gb);
        this.d.draw(canvas);
        canvas.restore();
        boolean H = MediaController.x().H(nb2Var.W5);
        float f5 = this.h;
        if (H) {
            if (f5 != 1.0f) {
                float f6 = f5 + 0.16f;
                this.h = f6;
                if (f6 > 1.0f) {
                    this.h = 1.0f;
                }
                nb2Var.invalidate();
            }
        } else if (f5 != 0.0f) {
            float f7 = f5 - 0.16f;
            this.h = f7;
            if (f7 < 0.0f) {
                this.h = 0.0f;
            }
            nb2Var.invalidate();
        }
        float f8 = this.h;
        if (f8 > 0.0f) {
            float f9 = nb2Var.N4;
            if (tb2Var.x0) {
                f9 += tb2Var.k0;
            }
            if (f8 != 1.0f) {
                float f10 = nb2Var.M4 + f3;
                canvas.saveLayerAlpha(f10, f9, (cb2Var.f - hy9.E) + f10 + pm.M(24.0f), pm.M(24.0f) + f9, (int) (this.h * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.translate(nb2Var.M4 + f3, f9);
            cb2Var.b(canvas);
            canvas.restore();
        }
        if (this.h < 1.0f) {
            float f11 = nb2Var.U4 + f3 + this.g;
            float mediaOffsetY = nb2Var.getMediaOffsetY() + pm.M(35.0f) + nb2Var.Gb;
            if (this.h != 0.0f) {
                canvas.saveLayerAlpha(f11, mediaOffsetY, this.f.getWidth() + f11, this.f.getHeight() + mediaOffsetY, (int) ((1.0f - this.h) * 255.0f), 31);
            } else {
                canvas.save();
            }
            float f12 = this.h;
            if (f12 != 0.0f) {
                float A = vd4.A(1.0f, f12, 0.3f, 0.7f);
                canvas.scale(A, A, f11, (this.f.getHeight() / 2.0f) + mediaOffsetY);
            }
            canvas.translate(f11, mediaOffsetY);
            this.f.draw(canvas);
            canvas.restore();
        }
        canvas.save();
        canvas.translate(f3 + nb2Var.U4, nb2Var.getMediaOffsetY() + pm.M(57.0f) + nb2Var.Gb);
        nb2Var.R4.draw(canvas);
        canvas.restore();
        if (nb2Var.b4()) {
            if (nb2Var.W5.c4()) {
                drawable = nb2Var.i2(nb2Var.M2() ? "drawableMsgOutMenuSelected" : "drawableMsgOutMenu");
            } else {
                drawable = nb2Var.M2() ? eve.X3 : eve.W3;
            }
            int M = ((((int) f) + nb2Var.j7) - pm.M(nb2Var.W5.D == 0 ? 58.0f : 48.0f)) - pm.M(nb2Var.U1 ? 18.0f : 0.0f);
            nb2Var.Y3 = M;
            int M2 = ((int) f2) - pm.M(2.0f);
            nb2Var.Z3 = M2;
            ah0.q(M, M2, drawable);
            float f13 = tb2Var.N1;
            if (f13 != 1.0f && tb2Var.k2) {
                drawable.setAlpha((int) (f13 * 255.0f));
            }
            drawable.draw(canvas);
            if (tb2Var.N1 == 1.0f || !tb2Var.k2) {
                return;
            }
            drawable.setAlpha(jq7.d4);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float V1;
        float f3;
        float f4;
        float f5;
        canvas.save();
        nb2 nb2Var = this.a;
        tb2 tb2Var = nb2Var.Vb;
        int min = Math.min(nb2Var.m2(i), pm.M(nb2Var.I ? 6.0f : 0.0f) + (nb2Var.getCurrentBackgroundRight() - nb2Var.getCurrentBackgroundLeft())) - pm.M((nb2Var.U1 ? 10 : 0) + 128);
        if (nb2Var.P4 == null) {
            ta2 ta2Var = new ta2(this, nb2Var, nb2Var.K4);
            nb2Var.P4 = ta2Var;
            n57 n57Var = nb2Var.W5;
            a9c a9cVar = n57Var.k;
            ta2Var.y(a9cVar != null && a9cVar.voiceTranscriptionOpen && a9cVar.voiceTranscriptionFinal && l9f.p(n57Var), false);
            nb2Var.P4.w(l9f.o(nb2Var.W5), false);
            nb2Var.P4.x(l9f.A(nb2Var.W5), false);
        }
        if (nb2Var.m9 != 0) {
            this.b = pm.V1(s98.u(21.0f, i, min), nb2Var.y9, 1.0f - nb2Var.getVideoTranscriptionProgress());
            V1 = pm.V1(pm.M(3.0f) + nb2Var.N4, nb2Var.z9 - pm.M(40.0f), 1.0f - nb2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float u = s98.u(21.0f, i, min);
            n57 n57Var2 = nb2Var.W5;
            this.b = pm.V1(u, (n57Var2 == null || !n57Var2.c4()) ? nb2Var.E2() ? Math.min(nb2Var.getPhotoImage().v() + pm.M(8.0f), nb2Var.getCompactRight() - pm.M(32.0f)) : (pm.M(8.0f) + nb2Var.getCurrentBackgroundRight()) - (pm.M(40.0f) * f2) : (pm.M(28.0f) * f2) + (nb2Var.getCurrentBackgroundLeft() - pm.M(40.0f)), 1.0f - nb2Var.getVideoTranscriptionProgress());
            float M = (nb2Var.m7 + tb2Var.j0) - pm.M(28 - (nb2Var.M ? 2 : 0));
            b69 b69Var = nb2Var.R;
            if (!b69Var.p) {
                M -= b69Var.i(tb2Var.N1);
            }
            V1 = pm.V1(pm.M(3.0f) + nb2Var.N4, ((pm.V1(M, (nb2Var.getMediaOffsetY() + (pm.M(44.0f) + nb2Var.Gb)) - pm.M(1.7f), nb2Var.getVideoTranscriptionProgress()) + pm.M(1.7f)) - pm.M(12.0f)) - (nb2Var.W5.c4() ? 0.0f : pm.M(28.0f) * f2), 1.0f - nb2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        ta2 ta2Var2 = nb2Var.P4;
        int i2 = (int) this.b;
        int i3 = (int) V1;
        int Y1 = pm.Y1(1.0f - nb2Var.getVideoTranscriptionProgress(), pm.M(30.0f), pm.M(32.0f));
        int Y12 = pm.Y1(1.0f - nb2Var.getVideoTranscriptionProgress(), pm.M(24.0f), pm.M(32.0f));
        int Y13 = pm.Y1(1.0f - nb2Var.getVideoTranscriptionProgress(), pm.M(8.0f), pm.M(16.0f));
        Rect rect = ta2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f3 = 8.0f;
            f4 = 1.0f;
        } else {
            float f6 = Y1 / 2.0f;
            float f7 = Y13;
            float f8 = Y12 / 2.0f;
            f3 = 8.0f;
            f4 = 1.0f;
            ta2Var2.H = (float) ((Math.atan((f6 - f7) / f8) * 180.0d) / 3.141592653589793d);
            ta2Var2.I = (float) ((Math.atan(f6 / (f8 - f7)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i2, i3, i2 + Y1, i3 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        ta2Var2.F = min2;
        ta2Var2.G = min2 << 1;
        ta2 ta2Var3 = nb2Var.P4;
        if (nb2Var.F2()) {
            f5 = (nb2Var.W5.c4() ? 0.02f : 0.0f) + 0.06f;
        } else {
            f5 = 0.156f;
        }
        ta2Var3.B = f5;
        ta2 ta2Var4 = nb2Var.P4;
        int f9 = im2.f(nb2Var.P1 == 3 ? f4 : nb2Var.getVideoTranscriptionProgress(), eve.u0(nb2Var.E2() ? eve.Na : eve.Tc, nb2Var.Dc), eve.u0(nb2Var.W5.c4() ? eve.Dc : eve.lk, nb2Var.Dc));
        eve.u0(eve.s6, nb2Var.Dc);
        nb2Var.W5.b4();
        float videoTranscriptionProgress = nb2Var.P1 == 3 ? 0.0f : f4 - nb2Var.getVideoTranscriptionProgress();
        n39 n39Var = ta2Var4.p;
        n39 n39Var2 = ta2Var4.n;
        boolean z = ta2Var4.b != f9;
        ta2Var4.b = f9;
        ta2Var4.c = f9;
        int p = im2.p(f9, (int) (Color.alpha(f9) * ta2Var4.B));
        ta2Var4.a = p;
        ta2Var4.e = videoTranscriptionProgress;
        ta2Var4.d = eve.s(p, im2.p(f9, (int) (Color.alpha(f9) * (eve.I.o() ? 0.3f : 0.2f))));
        Paint paint = ta2Var4.f;
        if (paint == null) {
            paint = new Paint();
            ta2Var4.f = paint;
        }
        paint.setColor(ta2Var4.a);
        ta2Var4.f.setAlpha((int) ((f4 - videoTranscriptionProgress) * r5.getAlpha()));
        if (z || ta2Var4.q == null) {
            int M2 = pm.M(f3);
            int i4 = ta2Var4.d;
            km9 h0 = eve.h0(M2, M2, M2, M2, 0, i4, i4);
            ta2Var4.q = h0;
            h0.setCallback(ta2Var4.r);
        }
        if (z) {
            n39Var2.d0 = true;
            n39Var2.M(ta2Var4.c, "Artboard Outlines");
            n39Var2.j();
            n39Var2.F(true);
            n39Var2.R(0L);
            int alpha = Color.alpha(f9);
            ta2Var4.m = alpha;
            n39Var2.setAlpha(alpha);
            n39Var.d0 = true;
            n39Var.M(ta2Var4.c, "Artboard Outlines");
            n39Var.j();
            n39Var.F(true);
            n39Var.R(0L);
            int alpha2 = Color.alpha(f9);
            ta2Var4.o = alpha2;
            n39Var.setAlpha(alpha2);
        }
        if (ta2Var4.g == null) {
            Paint paint2 = new Paint(1);
            ta2Var4.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            ta2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        ta2Var4.g.setColor(f9);
        nb2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        canvas.save();
        int M = pm.M(44.0f);
        nb2 nb2Var = this.a;
        canvas.translate(i, nb2Var.getMediaOffsetY() + M + nb2Var.Gb + f);
        nb2Var.R4.draw(canvas);
        canvas.restore();
        n57 n57Var = nb2Var.W5;
        if (n57Var.D == 0 || !n57Var.k.media_unread) {
            return;
        }
        eve.Q1.setColor(eve.u0(n57Var.c4() ? eve.nc : eve.le, nb2Var.Dc));
        canvas.drawCircle(pm.M(6.0f) + i + nb2Var.T4, nb2Var.getMediaOffsetY() + pm.M(51.0f) + nb2Var.Gb, pm.M(3.0f), eve.Q1);
    }

    public final void d(n57 n57Var, boolean z) {
        f57 f57Var;
        int M;
        i57 i57Var;
        nb2 nb2Var = this.a;
        b69 b69Var = nb2Var.R;
        boolean z2 = false;
        nb2Var.aa = (nb2Var.A6 || n57Var.k.fwd_from == null) ? false : true;
        if ((nb2Var.n6 && !n57Var.c4() && (n57Var.X1() < 0 || n57Var.X1() == 2666000)) || (((n57Var.C3() && n57Var.N4()) || (n57Var.M3() && n57Var.k.fwd_from.from_id == null)) && ((f57Var = nb2Var.O) == null || (f57Var.l & 4) != 0))) {
            z2 = true;
        }
        nb2Var.Q9 = z2;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (nb2Var.f7) {
                i = 71;
            } else if (!z) {
                i = nb2Var.getCompactAvatarColumnDp();
            }
            M = S0 - pm.M(i + 50);
            nb2Var.j7 = Math.min(pm.M(270.0f), M);
        } else {
            int parentWidth = nb2Var.getParentWidth();
            if (nb2Var.f7) {
                i = 71;
            } else if (!z) {
                i = nb2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - pm.M(i + 50);
            nb2Var.j7 = Math.min(pm.M(270.0f), M);
        }
        if (nb2Var.O != null) {
            nb2Var.j7 = M;
        }
        int v0 = nb2Var.v0(M, n57Var);
        nb2Var.setMessageObjectInternal(n57Var);
        nb2Var.y0 = pm.M(82.0f) + nb2Var.Gb;
        if (pm.M(76.0f) + v0 >= (nb2Var.j7 - nb2Var.ia) - pm.M(12.0f)) {
            nb2Var.y0 = pm.M(14.0f) + nb2Var.y0;
        }
        if (nb2Var.O != null && (i57Var = nb2Var.N) != null && i57Var.d.size() > 1) {
            if ((nb2Var.O.l & 4) == 0) {
                nb2Var.y0 -= pm.M(6.0f);
                nb2Var.a2 -= pm.M(6.0f);
            }
            if ((nb2Var.O.l & 8) == 0) {
                nb2Var.y0 -= pm.M(6.0f);
            }
        }
        if (nb2Var.L) {
            nb2Var.Gb -= pm.M(1.0f);
        }
        b69Var.getClass();
        b69Var.o(M - pm.M(24.0f), 3);
        if (b69Var.p) {
            return;
        }
        b69Var.n = pm.M(12.0f) + b69Var.m;
        nb2Var.n3(n57Var);
        int i2 = b69Var.o;
        if (i2 > nb2Var.j7) {
            nb2Var.j7 = i2;
        }
        if (pm.M(24.0f) + b69Var.r + nb2Var.ia > nb2Var.j7) {
            b69Var.n = pm.M(12.0f) + b69Var.n;
            b69Var.k -= pm.M(12.0f);
        }
        if (!n57Var.G0 && n57Var.z != null) {
            b69Var.k = pm.M(14.0f) + b69Var.k;
        }
        nb2Var.y0 += b69Var.n;
    }

    public final void e(n57 n57Var, boolean z) {
        int min;
        nb2 nb2Var = this.a;
        b69 b69Var = nb2Var.R;
        boolean z2 = true;
        nb2Var.aa = !nb2Var.A6;
        if ((!nb2Var.n6 || n57Var.c4() || (n57Var.X1() >= 0 && n57Var.X1() != 2666000)) && ((!n57Var.C3() || !n57Var.N4()) && ((!n57Var.M3() || n57Var.k.fwd_from.from_id != null) && (!nb2Var.g7 || n57Var.c4() || (!nb2Var.r6 && (!nb2Var.s6 || !nb2Var.e7)))))) {
            z2 = false;
        }
        nb2Var.Q9 = z2;
        int i = 52;
        if (pm.S1()) {
            int S0 = pm.S0();
            if (nb2Var.f7) {
                i = 71;
            } else if (!z) {
                i = nb2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - pm.M(i + 50), pm.M(270.0f));
            nb2Var.j7 = min;
        } else {
            int parentWidth = nb2Var.getParentWidth();
            if (nb2Var.f7) {
                i = 71;
            } else if (!z) {
                i = nb2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - pm.M(i + 50), pm.M(270.0f));
            nb2Var.j7 = min;
        }
        nb2Var.v0(min, n57Var);
        nb2Var.setMessageObjectInternal(n57Var);
        int M = pm.M(70.0f);
        int i2 = nb2Var.Gb;
        nb2Var.y0 = M + i2;
        if (nb2Var.L) {
            nb2Var.Gb = i2 - pm.M(1.0f);
        }
        b69Var.getClass();
        b69Var.o(min - pm.M(n57Var.c4() ? 32.0f : 24.0f), 3);
        if (b69Var.p) {
            return;
        }
        b69Var.n = b69Var.m;
        if (TextUtils.isEmpty(n57Var.z)) {
            b69Var.n = pm.M(12.0f) + b69Var.n;
        } else {
            b69Var.n = pm.M(8.0f) + b69Var.n;
        }
        int i3 = b69Var.o;
        if (i3 > nb2Var.j7) {
            nb2Var.j7 = i3;
        }
        int M2 = pm.M(6.0f) + nb2Var.ia;
        if (n57.o4(n57Var.k) && !n57Var.A4()) {
            M2 -= pm.M(3.0f);
        } else if (n57Var.c4()) {
            M2 += pm.M(20.5f);
        }
        int extraTimeX = nb2Var.getExtraTimeX() + M2;
        if (!nb2Var.J2() && b69Var.r + extraTimeX >= nb2Var.j7) {
            b69Var.n = pm.M(12.0f) + b69Var.n;
            b69Var.k -= pm.M(12.0f);
        }
        nb2Var.y0 += b69Var.n;
    }
}
