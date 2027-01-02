// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ak8 extends Drawable implements ar3, gy9 {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public n57 L;
    public double M;
    public int N;
    public final hy9 O;
    public float P;
    public float Q;
    public aeb R;
    public ui2 S;
    public Drawable T;
    public wd4 U;
    public boolean V;
    public boolean W;
    public fec X;
    public int Y;
    public int Z;
    public final wn0 a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ViewGroup d;
    public String e;
    public int e0;
    public String f;
    public int f0;
    public String h;
    public final int h0;
    public int i0;
    public byte j0;
    public int k0;
    public tre n;
    public tre r;
    public tre s;
    public tre w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = jq7.d4;

    public ak8(int i, ViewGroup viewGroup, ave aveVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, aveVar);
        this.d = viewGroup;
        hy9 hy9Var = new hy9(viewGroup);
        this.O = hy9Var;
        hy9Var.h = this;
        this.a = new wn0(180L, viewGroup, jp.a);
        this.h0 = cr3.q(i).k();
    }

    @Override // ar3
    public final void F(boolean z) {
        c();
    }

    @Override // ar3
    public final void T(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        tre treVar = this.n;
        if (treVar != null) {
            treVar.m(eve.v0(null, z ? eve.qc : eve.oe, false));
        }
        this.x.setColor(1711276032);
        tre treVar2 = this.w;
        if (treVar2 != null) {
            treVar2.m(-1);
        }
        aeb aebVar = this.R;
        if (aebVar != null) {
            aebVar.l = z ? eve.Ac : eve.bf;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(eve.We, eve.Xe, eve.Ye, eve.Ze);
            return;
        }
        hy9 hy9Var = this.O;
        if (z) {
            int v0 = eve.v0(null, eve.hc, false);
            int v02 = eve.v0(null, eve.ic, false);
            int i = eve.kc;
            hy9Var.f(v0, v02, eve.v0(null, i, false), eve.v0(null, i, false), eve.v0(null, eve.jc, false));
            radialProgress2.f(eve.yc, eve.zc, eve.Ab, eve.Bb);
            return;
        }
        radialProgress2.f(eve.Te, eve.Ue, eve.fd, eve.gd);
        int v03 = eve.v0(null, eve.fe, false);
        int v04 = eve.v0(null, eve.ge, false);
        int i2 = eve.ie;
        hy9Var.f(v03, v04, eve.v0(null, i2, false), eve.v0(null, i2, false), eve.v0(null, eve.he, false));
    }

    public final void c() {
        wd4 wd4Var = this.U;
        if (wd4Var != null) {
            wd4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - pm.M(this.H ? 64.0f : 72.0f);
        if (this.d0 != width || z) {
            this.d0 = width;
            String str = this.e;
            if (str != null) {
                tre treVar = this.n;
                if (treVar == null) {
                    treVar = new tre(str, 15.0f, pm.o());
                    this.n = treVar;
                }
                treVar.p(TextUtils.ellipsize(this.e, treVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                tre treVar2 = this.r;
                if (treVar2 == null) {
                    treVar2 = new tre(str2, 14.0f, null);
                    this.r = treVar2;
                }
                treVar2.p(TextUtils.ellipsize(this.f, treVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                tre treVar3 = this.s;
                if (treVar3 == null) {
                    treVar3 = new tre(str3, 12.0f, null);
                    this.s = treVar3;
                }
                treVar3.p(TextUtils.ellipsize(this.h, treVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new tre(pm.h0(this.N, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.g0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.a0;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.b0) {
            int i2 = bounds.left;
            boolean z2 = this.H;
            int M = i2 + (z2 ? 0 : pm.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : pm.M(3.0f));
            int M3 = this.b0 ? 0 : pm.M(3.0f);
            tre treVar = this.n;
            if (treVar != null) {
                treVar.e(canvas, pm.M(56.0f) + M, pm.M(15.0f) + M2 + M3);
            }
            if (this.b0) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, pm.M(56.0f) + M, pm.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, pm.M(56.0f) + M, pm.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    hy9 hy9Var = this.O;
                    hy9Var.t = f;
                    hy9Var.h(qm8.C(56.0f, M, bounds.right), pm.M(30.0f));
                    canvas.save();
                    float M4 = pm.M(45.0f) + M;
                    this.P = M4;
                    float M5 = pm.M(21.0f) + M2 + M3;
                    this.Q = M5;
                    canvas.translate(M4, M5);
                    hy9Var.b(canvas);
                    canvas.restore();
                }
            }
            tre treVar2 = this.s;
            if (treVar2 != null) {
                treVar2.e(canvas, pm.M(56.0f) + M, pm.M((this.b0 ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = pm.M(2.0f) + M;
            this.e0 = M6;
            int M7 = pm.M(5.0f) + M2;
            this.f0 = M7;
            radialProgress2.o(M6, M7, pm.M(44.0f) + pm.M(2.0f) + M, pm.M(44.0f) + pm.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.g0 / 255.0f);
            imageReceiver.h0(bounds);
            imageReceiver.g(canvas);
            if (this.c0 && (drawable = this.T) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                int x = (int) op1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - q33.k.getInterpolation(imageReceiver.l1)) * pm.M(16.0f)));
                this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                this.T.draw(canvas);
            }
            radialProgress2.o(bounds.centerX() - pm.M(22.0f), bounds.centerY() - pm.M(22.0f), pm.M(22.0f) + bounds.centerX(), pm.M(22.0f) + bounds.centerY());
            if (this.K && this.w != null) {
                canvas.drawRoundRect(pm.M(6.0f) + bounds.left, pm.M(6.0f) + bounds.top, bounds.left + this.w.c + pm.M(18.0f), pm.M(23.0f) + bounds.top, pm.M(8.5f), pm.M(8.5f), this.x);
                this.w.e(canvas, pm.M(12.0f) + bounds.left, pm.M(15.0f) + bounds.top);
            }
        }
        if (this.c0) {
            return;
        }
        n57 n57Var = this.L;
        if (n57Var == null || !n57Var.B4()) {
            wd4 wd4Var = this.U;
            if (wd4Var == null || !wd4Var.g) {
                if (this.b0) {
                    if (wd4Var != null && wd4Var.f) {
                        i = 4;
                    }
                    m(i, true);
                } else {
                    l(g());
                }
            } else if (this.b0) {
                m(3, true);
            } else {
                l(3);
            }
        } else if (uo5.z().t(this.J) == null) {
            radialProgress2.n(true, 1.0f);
            if (this.b0) {
                m(6, true);
            } else {
                l(6);
            }
        }
        if (this.b0) {
            l(g());
        }
        radialProgress2.draw(canvas);
    }

    @Override // gy9
    public final void e(float f) {
        if (j()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    @Override // ar3
    public final void f(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        wd4 wd4Var = this.U;
        if (wd4Var != null) {
            wd4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? g() : 3);
        }
        this.d.invalidate();
    }

    public final int g() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G() ? 1 : 0;
        }
        if (this.K || z) {
            return 0;
        }
        if (!this.a0) {
            return 4;
        }
        wd4 wd4Var = this.U;
        return (wd4Var == null || !wd4Var.f) ? 2 : 5;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g0;
    }

    @Override // ar3
    public final int getObserverTag() {
        return this.h0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // gy9
    public final void h(float f) {
        if (j()) {
            n57 n57Var = MediaController.x().y0;
            n57Var.b0 = f;
            n57Var.i0 = (int) (n57Var.P0() * f);
            p(true);
        }
    }

    public final int i(int i) {
        if (this.b0) {
            return pm.M(63.0f);
        }
        if (this.a0) {
            return pm.M(56.0f);
        }
        int i2 = this.Y;
        if (i2 == 0) {
            return pm.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.Z), this.H ? (i << 2) / 5 : (i * 5) / 4);
    }

    public final boolean j() {
        return this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = pm.M(36.0f);
            int M2 = pm.M(27.0f);
            if (f >= this.e0 + M2 && f <= r4 + M) {
                if (f2 >= this.f0 + M2 && f2 <= r7 + M) {
                    this.V = true;
                    return true;
                }
            }
        }
        boolean z = this.V;
        if (z) {
            if (i == 1) {
                wd4 wd4Var = this.U;
                if (wd4Var != null) {
                    dsb dsbVar = wd4Var.b;
                    int i2 = wd4Var.a;
                    if (wd4Var.g) {
                        sc4.I(i2).g(dsbVar);
                        wd4Var.a();
                    } else if (!wd4Var.f) {
                        sc4.I(i2).a0(dsbVar, wd4Var.d, 2, 0);
                        wd4Var.a();
                    }
                    c();
                }
                this.V = false;
                return true;
            }
            if (i == 3) {
                this.V = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.i0 != i) {
            this.i0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(n57 n57Var, fec fecVar, Object obj, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        dsb dsbVar;
        int i2;
        double d;
        String str2 = this.I;
        this.Y = 0;
        this.Z = 0;
        this.L = n57Var;
        this.X = fecVar;
        this.a0 = false;
        this.b0 = false;
        this.K = false;
        this.c0 = false;
        this.M = 0.0d;
        this.N = 0;
        this.J = str;
        this.I = null;
        this.U = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (fecVar != null && !(fecVar instanceof nec)) {
            if (fecVar instanceof zec) {
                TLRPC.Photo photo = ((zec) fecVar).photo;
                qnc y = sc4.y(photo.sizes, 40, false, null, false);
                qnc y2 = sc4.y(photo.sizes, pm.b1(false), true, y, true);
                if (y2 != null) {
                    int i4 = y2.w;
                    this.Y = i4;
                    int i5 = y2.h;
                    this.Z = i5;
                    Locale locale = Locale.US;
                    float f = pm.p;
                    String p = vd4.p((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = p.concat("_b");
                    this.I = !TextUtils.isEmpty(str) ? str : n57.Y0(fecVar);
                    z3 = true;
                    imageReceiver.X(vo5.f(y2, photo), p, vo5.f(y, photo), concat, null, y2.size, null, obj, 1);
                    z2 = z3;
                }
            } else if ((fecVar instanceof pec) || (fecVar instanceof gfc)) {
                z3 = true;
                if (fecVar.geo != null) {
                    if (this.R == null) {
                        aeb c = iuh.c((eve.I.o() ? 3 : 6) * 0.12f, eve.Ac);
                        this.R = c;
                        c.s = true;
                        this.S = new ui2(c);
                    }
                    if (this.T == null) {
                        this.T = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.c0 = true;
                    this.Y = i;
                    int i6 = (i * 9) / 16;
                    this.Z = i6;
                    dwb dwbVar = fecVar.geo;
                    float f2 = pm.p;
                    imageReceiver.Y(vo5.p(k6g.b(dwbVar, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.S, obj, 0);
                    z2 = z3;
                }
            } else if ((fecVar instanceof kec) && (dsbVar = ((kec) fecVar).document) != null) {
                this.U = new wd4(i3, n57Var, dsbVar, str);
                this.I = !TextUtils.isEmpty(str) ? str : n57.Y0(fecVar);
                if (n57.X3(dsbVar)) {
                    this.b0 = true;
                    this.e = n57.C1(dsbVar);
                    this.f = n57.A1(dsbVar);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= dsbVar.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        esb esbVar = dsbVar.attributes.get(i7);
                        if (esbVar instanceof gsb) {
                            d = esbVar.duration;
                            break;
                        }
                        i7++;
                    }
                    if (n57.k3(dsbVar)) {
                        qnc y3 = sc4.y(dsbVar.thumbs, pm.M(22.0f), true, null, false);
                        radialProgress2.h(sc4.y(dsbVar.thumbs, pm.M(44.0f), true, y3, true), y3, dsbVar, this.L);
                    } else {
                        String u0 = n57.u0(dsbVar, true);
                        if (TextUtils.isEmpty(u0)) {
                            radialProgress2.g(null, null, null);
                        } else {
                            radialProgress2.i(u0);
                        }
                    }
                    this.M = d;
                    this.h = pm.l0(j() ? MediaController.x().y0.i0 : 0, (int) this.M);
                    z3 = true;
                } else if (n57.Y4(dsbVar)) {
                    this.N = (int) Math.max(1L, Math.round(n57.K0(dsbVar)));
                    this.K = true;
                    qnc y4 = sc4.y(dsbVar.thumbs, pm.b1(false), true, null, true);
                    float f3 = i;
                    qnc y5 = sc4.y(dsbVar.thumbs, (int) (f3 / pm.p), false, y4, false);
                    vo5 c2 = vo5.c(y4, dsbVar);
                    vo5 c3 = vo5.c(y5, dsbVar);
                    int i8 = (int) (f3 / pm.p);
                    if (y4 != null) {
                        int i9 = y4.w;
                        this.Y = i9;
                        int i10 = y4.h;
                        this.Z = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String p2 = vd4.p(i8, i2, "_");
                            z3 = true;
                            imageReceiver.W(null, p2, c2, p2, c3, p2, null, 0L, null, obj, 0);
                        }
                        i2 = i8;
                        String p22 = vd4.p(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, p22, c2, p22, c3, p22, null, 0L, null, obj, 0);
                    } else {
                        if (y5 != null) {
                            int i11 = y5.w;
                            this.Y = i11;
                            int i12 = y5.h;
                            this.Z = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String p222 = vd4.p(i8, i2, "_");
                                z3 = true;
                                imageReceiver.W(null, p222, c2, p222, c3, p222, null, 0L, null, obj, 0);
                            }
                        }
                        i2 = i8;
                        String p2222 = vd4.p(i8, i2, "_");
                        z3 = true;
                        imageReceiver.W(null, p2222, c2, p2222, c3, p2222, null, 0L, null, obj, 0);
                    }
                } else {
                    z3 = true;
                    this.a0 = true;
                    this.e = sc4.D(dsbVar);
                    String str3 = pm.j0(dsbVar.size, false, false) + " " + sc4.C(dsbVar);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.W = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.I)) {
                if (!TextUtils.isEmpty(str2)) {
                    cr3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.I)) {
                    cr3.q(i3).a(this.I, null, this);
                }
            }
            if (!this.b0) {
                radialProgress2.g(null, null, null);
                m(4, false);
            }
            p(z);
        }
        z2 = false;
        this.W = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        if (!this.b0) {
        }
        p(z);
    }

    @Override // ar3
    public final void o(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.n(true, min);
        wd4 wd4Var = this.U;
        if (wd4Var != null) {
            wd4Var.a();
        }
        if (this.b0) {
            m(min >= 1.0f ? 4 : 3, true);
        } else {
            l(min >= 1.0f ? g() : 3);
        }
        this.d.invalidate();
    }

    public final void p(boolean z) {
        int i;
        if (!this.b0 || this.L == null) {
            return;
        }
        n57 n57Var = MediaController.x().y0;
        boolean j = j();
        this.a.a(j, z);
        if (n57Var == null || !j) {
            i = 0;
        } else {
            i = n57Var.i0;
            hy9 hy9Var = this.O;
            if (!hy9Var.e) {
                hy9Var.g(n57Var.b0);
                hy9Var.q = n57Var.g0;
            }
            hy9Var.i(n57Var);
        }
        if (this.k0 != i) {
            this.k0 = i;
            this.h = pm.l0(i, (int) this.M);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
