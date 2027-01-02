// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qj9 implements ar3 {
    public static ColorMatrixColorFilter Y;
    public final boolean H;
    public final float I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public final int R;
    public final int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public View W;
    public final wk9 X;
    public final al9 a;
    public final oic b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public Bitmap e;
    public RadialProgress2 f;
    public final TLRPC.Photo h;
    public final qnc n;
    public final znc r;
    public final dsb s;
    public final qnc w;
    public final znc x;
    public final boolean y;

    public qj9(al9 al9Var, okc okcVar) {
        float f;
        int i;
        this.c = new ImageReceiver(null);
        this.d = new ImageReceiver(null);
        this.O = -1;
        this.R = pm.M(48.0f);
        this.X = new wk9();
        this.a = al9Var;
        this.b = okcVar;
        this.h = null;
        this.n = null;
        this.r = null;
        dsb s = al9Var.s(okcVar.video_id);
        this.s = s;
        boolean Y4 = n57.Y4(s);
        this.H = Y4;
        this.y = Y4 || n57.F3(s, false);
        if (s != null) {
            this.w = sc4.y(s.thumbs, jq7.q5, false, null, true);
            this.x = sc4.T(s.thumbs);
        } else {
            this.w = null;
            this.x = null;
        }
        if (s != null) {
            for (int i2 = 0; i2 < this.s.attributes.size(); i2++) {
                esb esbVar = this.s.attributes.get(i2);
                if ((esbVar instanceof psb) && (i = esbVar.h) > 0) {
                    f = esbVar.w / i;
                    break;
                }
            }
        }
        f = 1.0f;
        this.I = f;
        this.S = cr3.q(al9Var.a).k();
        ImageReceiver imageReceiver = this.c;
        imageReceiver.C1 = true;
        this.d.C1 = true;
        imageReceiver.k1 = new dk8(this, (byte) 12);
    }

    @Override // ar3
    public final void F(boolean z) {
        m(this.W, false);
    }

    @Override // ar3
    public final void T(String str) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.n(true, 1.0f);
        }
        if (this.y && (a() || this.V)) {
            b(true);
        }
        m(this.W, true);
    }

    public final boolean a() {
        if (this.H) {
            boolean z = yda.a;
            return a3i.e(1024);
        }
        boolean z2 = yda.a;
        return a3i.e(2048);
    }

    public final void b(boolean z) {
        qnc qncVar;
        ImageReceiver imageReceiver = this.c;
        al9 al9Var = this.a;
        TLRPC.Photo photo = this.h;
        if (photo != null && (qncVar = this.n) != null) {
            znc zncVar = this.r;
            vo5 h = zncVar != null ? vo5.h(zncVar, photo) : null;
            imageReceiver.R = vo5.h(qncVar, photo);
            if (z) {
                imageReceiver.W(null, null, vo5.h(qncVar, photo), null, h, "b1", null, qncVar.size, null, al9Var.b, 1);
                return;
            } else {
                imageReceiver.W(null, null, null, null, h, "b1", null, qncVar.size, null, al9Var.b, 1);
                return;
            }
        }
        dsb dsbVar = this.s;
        if (dsbVar != null) {
            znc zncVar2 = this.x;
            vo5 c = zncVar2 != null ? vo5.c(zncVar2, dsbVar) : null;
            qnc qncVar2 = this.w;
            vo5 c2 = qncVar2 != null ? vo5.c(qncVar2, dsbVar) : null;
            imageReceiver.R = vo5.b(dsbVar);
            if (!z || !this.y || (!a() && !this.V)) {
                imageReceiver.W(null, null, c2, null, c, "b1", null, dsbVar.size, "mp4", al9Var.b, 1);
                return;
            }
            imageReceiver.x0 = true;
            imageReceiver.L(1);
            imageReceiver.W(vo5.b(dsbVar), "g", c2, null, c, "b1", null, dsbVar.size, "mp4", al9Var.b, 1);
        }
    }

    public final void c(Canvas canvas) {
        Bitmap m;
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g(canvas);
        if (i()) {
            wk9 wk9Var = this.X;
            if (!wk9Var.b()) {
                ImageReceiver imageReceiver2 = this.d;
                if ((imageReceiver2.m() == null || imageReceiver.l() == null) && (m = imageReceiver.m()) != null && !m.isRecycled() && (m != this.e || imageReceiver2.m() == null)) {
                    this.e = m;
                    imageReceiver2.d0(Utilities.E(m, false));
                    ColorMatrixColorFilter colorMatrixColorFilter = Y;
                    if (colorMatrixColorFilter == null) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        pm.p2(colorMatrix, 0.9f);
                        pm.i(colorMatrix, 0.6f);
                        ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                        Y = colorMatrixColorFilter2;
                        colorMatrixColorFilter = colorMatrixColorFilter2;
                    }
                    imageReceiver2.r1 = colorMatrixColorFilter;
                }
                float f = imageReceiver.O0;
                float f2 = imageReceiver.P0;
                float f3 = imageReceiver.Q0;
                float f4 = imageReceiver.R0;
                if (f3 <= 0.0f || f4 <= 0.0f) {
                    return;
                }
                canvas.save();
                canvas.clipRect(f, f2, f + f3, f2 + f4);
                wk9Var.a(canvas);
                if (imageReceiver2.m() != null) {
                    imageReceiver2.g0(f, f2, f3, f4);
                    imageReceiver2.setAlpha(imageReceiver.l1);
                    imageReceiver2.g(canvas);
                }
                al9 al9Var = this.a;
                View view = al9Var.Q;
                vna vnaVar = null;
                if (view != null) {
                    vna vnaVar2 = al9Var.R;
                    if (vnaVar2 == null || !vnaVar2.i) {
                        vnaVar = vnaVar2;
                    } else {
                        al9Var.R = null;
                    }
                    if (vnaVar == null) {
                        vnaVar = vna.e(view);
                        al9Var.R = vnaVar;
                    }
                }
                if (vnaVar != null) {
                    canvas.translate(f, f2);
                    vnaVar.c(canvas, this.W, Math.round(f3), Math.round(f4), imageReceiver.l1, false);
                }
                canvas.restore();
                View view2 = this.W;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            }
        }
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 == null || this.O == -1) {
            return;
        }
        radialProgress2.draw(canvas);
    }

    public final void d(View view) {
        RadialProgress2 radialProgress2 = this.f;
        int i = this.R;
        if (radialProgress2 != null || view == null) {
            if (radialProgress2 == null || view == null) {
                return;
            }
            radialProgress2.l(view);
            RadialProgress2 radialProgress22 = this.f;
            int i2 = this.P;
            int i3 = this.Q;
            radialProgress22.o(i2, i3, i2 + i, i + i3);
            return;
        }
        RadialProgress2 radialProgress23 = new RadialProgress2(view, null);
        this.f = radialProgress23;
        radialProgress23.d = -1;
        radialProgress23.setColors(1711276032, 2130706432, -1, -2500135);
        RadialProgress2 radialProgress24 = this.f;
        int i4 = this.P;
        int i5 = this.Q;
        radialProgress24.o(i4, i5, i4 + i, i + i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        int i = this.a.a;
        qnc qncVar = this.n;
        if (qncVar != null) {
            sc4.I(i);
            File M = sc4.M(qncVar, null, true, true);
            sc4.I(i);
            File M2 = sc4.M(qncVar, null, false, true);
            return M.exists() || (M2 != null && M2.exists());
        }
        dsb dsbVar = this.s;
        if (dsbVar != null) {
            sc4.I(i);
            File L = sc4.L(dsbVar);
            sc4.I(i);
            File M3 = sc4.M(dsbVar, null, true, true);
            if ((L == null || !L.exists()) && (M3 == null || !M3.exists())) {
            }
        }
    }

    @Override // ar3
    public final void f(long j, long j2) {
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.n(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        }
        if (this.O != 1) {
            m(this.W, true);
        }
    }

    public final CharSequence g() {
        String M0 = md6.M0(this.y ? 2131753886 : 2131753901, null);
        return (!i() || this.X.b()) ? M0 : TextUtils.concat(M0, ", ", md6.M0(2131744679, null));
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.S;
    }

    public final boolean h(float f, float f2) {
        if (f < this.J || f > r0 + this.L) {
            return false;
        }
        int i = this.K;
        return f2 >= ((float) i) && f2 <= ((float) (i + this.M));
    }

    public final boolean i() {
        oic oicVar = this.b;
        if (oicVar instanceof bkc) {
            return ((bkc) oicVar).spoiler;
        }
        if (oicVar instanceof okc) {
            return ((okc) oicVar).spoiler;
        }
        return false;
    }

    public final boolean j(View view) {
        if (i()) {
            wk9 wk9Var = this.X;
            if (!wk9Var.b && wk9Var.f == null) {
                ImageReceiver imageReceiver = this.c;
                float f = imageReceiver.Q0;
                float f2 = imageReceiver.R0;
                wk9Var.c(view, (f / 2.0f) + imageReceiver.O0, (f2 / 2.0f) + imageReceiver.P0, f, f2);
                return true;
            }
        }
        al9 al9Var = this.a;
        gb2 gb2Var = al9Var.F;
        if (gb2Var == null) {
            return false;
        }
        gb2Var.S0(al9Var.E, this.b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(View view, MotionEvent motionEvent) {
        boolean z;
        gb2 gb2Var;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean h = h(x, y);
        int i = this.O;
        if (i != -1) {
            if (x >= this.P) {
                int i2 = this.R;
                if (x <= r10 + i2) {
                    if (y >= this.Q && y <= r3 + i2) {
                        z = true;
                        if (actionMasked != 0) {
                            if (h) {
                                if (!z && i != 0 && i != 2) {
                                    this.U = true;
                                    return true;
                                }
                                this.T = true;
                                if (view != null) {
                                    view.invalidate();
                                    return true;
                                }
                            }
                        }
                        if (actionMasked != 1) {
                            if (actionMasked != 3) {
                                return this.U || this.T;
                            }
                            this.U = false;
                            this.T = false;
                            return false;
                        }
                        boolean z2 = this.T;
                        oic oicVar = this.b;
                        al9 al9Var = this.a;
                        ImageReceiver imageReceiver = this.c;
                        if (!z2) {
                            if (this.U) {
                                this.U = false;
                                if (h) {
                                    if (view != null) {
                                        view.playSoundEffect(0);
                                    }
                                    if (i()) {
                                        wk9 wk9Var = this.X;
                                        if (!wk9Var.b && wk9Var.f == null) {
                                            float f = imageReceiver.Q0;
                                            float f2 = imageReceiver.R0;
                                            wk9Var.c(view, imageReceiver.O0 + (f / 2.0f), (f2 / 2.0f) + imageReceiver.P0, f, f2);
                                            return true;
                                        }
                                    }
                                    gb2 gb2Var2 = al9Var.F;
                                    if (gb2Var2 != null) {
                                        gb2Var2.S0(al9Var.E, oicVar);
                                        return true;
                                    }
                                }
                            }
                        }
                        this.T = false;
                        if (view != null) {
                            view.playSoundEffect(0);
                            view.invalidate();
                        }
                        int i3 = this.O;
                        if (i3 == 0) {
                            this.V = true;
                            RadialProgress2 radialProgress2 = this.f;
                            if (radialProgress2 != null) {
                                radialProgress2.n(true, 0.0f);
                            }
                            b(true);
                            this.O = 1;
                            RadialProgress2 radialProgress22 = this.f;
                            if (radialProgress22 != null) {
                                radialProgress22.setIcon(3, true, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 1) {
                            this.V = false;
                            imageReceiver.c();
                            this.O = 0;
                            RadialProgress2 radialProgress23 = this.f;
                            if (radialProgress23 != null) {
                                radialProgress23.setIcon(2, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 2) {
                            this.V = true;
                            imageReceiver.x0 = true;
                            b(true);
                            imageReceiver.u0(false);
                            this.O = -1;
                            RadialProgress2 radialProgress24 = this.f;
                            if (radialProgress24 != null) {
                                radialProgress24.setIcon(4, false, true);
                            }
                            if (view != null) {
                                view.invalidate();
                                return true;
                            }
                        } else if (i3 == 3 && (gb2Var = al9Var.F) != null) {
                            gb2Var.S0(al9Var.E, oicVar);
                            return true;
                        }
                    }
                }
            }
        }
        z = false;
        if (actionMasked != 0) {
        }
    }

    public final void l(int i, int i2, int i3, int i4) {
        this.J = i;
        this.K = i2;
        this.L = i3;
        this.M = i4;
        this.c.g0(i, i2, i3, i4);
        int i5 = this.R;
        int h = qm8.h(i3, i5, 2, i);
        this.P = h;
        int h2 = qm8.h(i4, i5, 2, i2);
        this.Q = h2;
        RadialProgress2 radialProgress2 = this.f;
        if (radialProgress2 != null) {
            radialProgress2.o(h, h2, h + i5, i5 + h2);
        }
        int i6 = this.a.a;
        boolean z = true;
        dsb dsbVar = this.s;
        boolean z2 = dsbVar == null ? (cr3.q(i6).m() & 1) != 0 : !(this.y && !(a() && cr3.q(i6).c(4, dsbVar.size)));
        this.N = z2;
        if (!z2 && !e()) {
            z = false;
        }
        b(z);
    }

    public final void m(View view, boolean z) {
        String t;
        int i = this.a.a;
        if (view == null) {
            view = this.W;
        }
        d(view);
        qnc qncVar = this.n;
        if (qncVar != null) {
            t = sc4.t(null, qncVar);
        } else {
            dsb dsbVar = this.s;
            t = dsbVar != null ? sc4.t(null, dsbVar) : null;
        }
        if (TextUtils.isEmpty(t)) {
            this.O = -1;
            RadialProgress2 radialProgress2 = this.f;
            if (radialProgress2 != null) {
                radialProgress2.setIcon(4, false, false);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.c;
        tn l = imageReceiver.l();
        boolean z2 = l != null && (l.s() || imageReceiver.E());
        boolean e = e();
        boolean z3 = this.H;
        boolean z4 = this.y;
        if (e || (z4 && z2)) {
            cr3.q(i).v(this);
            if (z3 && !z2) {
                this.O = 3;
                RadialProgress2 radialProgress22 = this.f;
                if (radialProgress22 != null) {
                    radialProgress22.setIcon(0, false, z);
                }
            } else if (!z4 || z2 || a() || this.V) {
                this.O = -1;
                RadialProgress2 radialProgress23 = this.f;
                if (radialProgress23 != null) {
                    radialProgress23.setIcon(4, false, z);
                }
            } else {
                this.O = 2;
                RadialProgress2 radialProgress24 = this.f;
                if (radialProgress24 != null) {
                    radialProgress24.setIcon(8, false, z);
                }
            }
        } else {
            cr3.q(i).a(t, null, this);
            if (this.N || this.V || sc4.I(i).V(t)) {
                this.O = 1;
                Float s = uo5.z().s(t);
                r3 = s != null ? s.floatValue() : 0.0f;
                RadialProgress2 radialProgress25 = this.f;
                if (radialProgress25 != null) {
                    radialProgress25.setIcon(3, true, z);
                }
            } else if (z3) {
                this.O = 3;
                RadialProgress2 radialProgress26 = this.f;
                if (radialProgress26 != null) {
                    radialProgress26.setIcon(0, true, z);
                }
            } else {
                this.O = 0;
                RadialProgress2 radialProgress27 = this.f;
                if (radialProgress27 != null) {
                    radialProgress27.setIcon(2, true, z);
                }
            }
            RadialProgress2 radialProgress28 = this.f;
            if (radialProgress28 != null) {
                radialProgress28.n(false, r3);
            }
        }
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }

    public qj9(al9 al9Var, bkc bkcVar) {
        qnc qncVar;
        int i;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.O = -1;
        this.R = pm.M(48.0f);
        this.X = new wk9();
        this.a = al9Var;
        this.b = bkcVar;
        TLRPC.Photo u = al9Var.u(bkcVar.photo_id);
        this.h = u;
        if (u != null) {
            qncVar = sc4.y(u.sizes, pm.b1(false), false, null, false);
            this.n = qncVar;
            this.r = sc4.T(u.sizes);
        } else {
            this.n = null;
            this.r = null;
            qncVar = null;
        }
        this.s = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.H = false;
        this.I = (qncVar == null || (i = qncVar.h) <= 0) ? 1.0f : qncVar.w / i;
        this.S = cr3.q(al9Var.a).k();
        imageReceiver.C1 = true;
        imageReceiver2.C1 = true;
    }
}
