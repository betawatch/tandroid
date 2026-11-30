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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oj8 extends Drawable implements tq3, b1a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public y57 I;
    public double J;
    public int K;
    public final c1a L;
    public float M;
    public float N;
    public wib O;
    public rj2 P;
    public Drawable Q;
    public ud4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final fm0 a;
    public final ImageReceiver b;
    public int b0;
    public final int c;
    public int c0;
    public final ViewGroup d;
    public String e;
    public final int e0;
    public String f;
    public int f0;
    public byte g0;
    public String h;
    public int h0;
    public enb n;
    public enb r;
    public enb s;
    public enb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = ep7.d4;

    public oj8(int i, ViewGroup viewGroup, kqb kqbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, kqbVar);
        this.d = viewGroup;
        c1a c1aVar = new c1a(viewGroup);
        this.L = c1aVar;
        c1aVar.h = this;
        this.a = new fm0(180L, viewGroup, tn.a);
        this.e0 = vq3.q(i).k();
    }

    @Override // tq3
    public final void B(boolean z) {
        c();
    }

    @Override // tq3
    public final void M(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        enb enbVar = this.n;
        if (enbVar != null) {
            enbVar.m(pqb.w0(null, z ? pqb.wc : pqb.ue, false));
        }
        this.x.setColor(1711276032);
        enb enbVar2 = this.w;
        if (enbVar2 != null) {
            enbVar2.m(-1);
        }
        wib wibVar = this.O;
        if (wibVar != null) {
            wibVar.m = z ? pqb.Gc : pqb.hf;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(pqb.cf, pqb.df, pqb.ef, pqb.ff);
            return;
        }
        c1a c1aVar = this.L;
        if (z) {
            int w0 = pqb.w0(null, pqb.nc, false);
            int w02 = pqb.w0(null, pqb.oc, false);
            int i = pqb.qc;
            c1aVar.f(w0, w02, pqb.w0(null, i, false), pqb.w0(null, i, false), pqb.w0(null, pqb.pc, false));
            radialProgress2.g(pqb.Ec, pqb.Fc, pqb.Gb, pqb.Hb);
            return;
        }
        radialProgress2.g(pqb.Ze, pqb.af, pqb.ld, pqb.md);
        int w03 = pqb.w0(null, pqb.le, false);
        int w04 = pqb.w0(null, pqb.me, false);
        int i2 = pqb.oe;
        c1aVar.f(w03, w04, pqb.w0(null, i2, false), pqb.w0(null, i2, false), pqb.w0(null, pqb.ne, false));
    }

    public final void c() {
        ud4 ud4Var = this.R;
        if (ud4Var != null) {
            ud4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        int width = getBounds().width() - gl.M(this.E ? 64.0f : 72.0f);
        if (this.a0 != width || z) {
            this.a0 = width;
            String str = this.e;
            if (str != null) {
                enb enbVar = this.n;
                if (enbVar == null) {
                    enbVar = new enb(str, 15.0f, gl.o());
                    this.n = enbVar;
                }
                enbVar.p(TextUtils.ellipsize(this.e, enbVar.a, width, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                enb enbVar2 = this.r;
                if (enbVar2 == null) {
                    enbVar2 = new enb(str2, 14.0f, null);
                    this.r = enbVar2;
                }
                enbVar2.p(TextUtils.ellipsize(this.f, enbVar2.a, width, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                enb enbVar3 = this.s;
                if (enbVar3 == null) {
                    enbVar3 = new enb(str3, 12.0f, null);
                    this.s = enbVar3;
                }
                enbVar3.p(TextUtils.ellipsize(this.h, enbVar3.a, width, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new enb(gl.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.d0 == 0 || bounds.isEmpty()) {
            return;
        }
        d(false);
        boolean z = this.X;
        int i = 2;
        RadialProgress2 radialProgress2 = this.y;
        if (z || this.Y) {
            int i2 = bounds.left;
            boolean z2 = this.E;
            int M = i2 + (z2 ? 0 : gl.M(8.0f));
            int M2 = bounds.top + (z2 ? 0 : gl.M(3.0f));
            int M3 = this.Y ? 0 : gl.M(3.0f);
            enb enbVar = this.n;
            if (enbVar != null) {
                enbVar.e(canvas, gl.M(56.0f) + M, gl.M(15.0f) + M2 + M3);
            }
            if (this.Y) {
                float f = this.a.e;
                if (this.r != null && f < 1.0f) {
                    canvas.save();
                    float f2 = 1.0f - f;
                    int i3 = M2 + M3;
                    canvas.scale(f2, f2, gl.M(56.0f) + M, gl.M(35.0f) + i3);
                    this.r.a.setAlpha((int) (f2 * 255.0f));
                    this.r.e(canvas, gl.M(56.0f) + M, gl.M(35.0f) + i3);
                    canvas.restore();
                }
                if (f > 0.0f) {
                    c1a c1aVar = this.L;
                    c1aVar.t = f;
                    c1aVar.h(km8.B(56.0f, M, bounds.right), gl.M(30.0f));
                    canvas.save();
                    float M4 = gl.M(45.0f) + M;
                    this.M = M4;
                    float M5 = gl.M(21.0f) + M2 + M3;
                    this.N = M5;
                    canvas.translate(M4, M5);
                    c1aVar.b(canvas);
                    canvas.restore();
                }
            }
            enb enbVar2 = this.s;
            if (enbVar2 != null) {
                enbVar2.e(canvas, gl.M(56.0f) + M, gl.M((this.Y ? 20 : 2) + 34) + M3 + M2);
            }
            int M6 = gl.M(2.0f) + M;
            this.b0 = M6;
            int M7 = gl.M(5.0f) + M2;
            this.c0 = M7;
            radialProgress2.p(M6, M7, gl.M(44.0f) + gl.M(2.0f) + M, gl.M(44.0f) + gl.M(5.0f) + M2);
        } else {
            ImageReceiver imageReceiver = this.b;
            imageReceiver.setAlpha(this.d0 / 255.0f);
            imageReceiver.j0(bounds);
            imageReceiver.h(canvas, null);
            if (this.Z && (drawable = this.Q) != null) {
                int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                int z3 = (int) dp1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - t43.k.getInterpolation(imageReceiver.i1)) * gl.M(16.0f)));
                this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                this.Q.setBounds(z3, interpolation, intrinsicWidth + z3, intrinsicHeight + interpolation);
                this.Q.draw(canvas);
            }
            radialProgress2.p(bounds.centerX() - gl.M(22.0f), bounds.centerY() - gl.M(22.0f), gl.M(22.0f) + bounds.centerX(), gl.M(22.0f) + bounds.centerY());
            if (this.H && this.w != null) {
                canvas.drawRoundRect(gl.M(6.0f) + bounds.left, gl.M(6.0f) + bounds.top, bounds.left + this.w.c + gl.M(18.0f), gl.M(23.0f) + bounds.top, gl.M(8.5f), gl.M(8.5f), this.x);
                this.w.e(canvas, gl.M(12.0f) + bounds.left, gl.M(15.0f) + bounds.top);
            }
        }
        if (this.Z) {
            return;
        }
        y57 y57Var = this.I;
        if (y57Var == null || !y57Var.n4()) {
            ud4 ud4Var = this.R;
            if (ud4Var == null || !ud4Var.g) {
                if (this.Y) {
                    if (ud4Var != null && ud4Var.f) {
                        i = 4;
                    }
                    n(i, true);
                } else {
                    m(e());
                }
            } else if (this.Y) {
                n(3, true);
            } else {
                m(3);
            }
        } else if (ho5.z().t(this.G) == null) {
            radialProgress2.o(true, 1.0f);
            if (this.Y) {
                n(6, true);
            } else {
                m(6);
            }
        }
        if (this.Y) {
            m(e());
        }
        radialProgress2.draw(canvas);
    }

    public final int e() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.z().G() ? 1 : 0;
        }
        if (this.H || z) {
            return 0;
        }
        if (!this.X) {
            return 4;
        }
        ud4 ud4Var = this.R;
        return (ud4Var == null || !ud4Var.f) ? 2 : 5;
    }

    public final int f(int i) {
        if (this.Y) {
            return gl.M(63.0f);
        }
        if (this.X) {
            return gl.M(56.0f);
        }
        int i2 = this.V;
        if (i2 == 0) {
            return gl.M(100.0f);
        }
        return Math.min(Math.round((i / i2) * this.W), this.E ? (i << 2) / 5 : (i * 5) / 4);
    }

    @Override // b1a
    public final void g(float f) {
        if (j()) {
            MediaController.z().l0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.d0;
    }

    @Override // tq3
    public final int getObserverTag() {
        return this.e0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // b1a
    public final void h(float f) {
        if (j()) {
            y57 y57Var = MediaController.z().v0;
            y57Var.b0 = f;
            y57Var.i0 = (int) (y57Var.L0() * f);
            p(true);
        }
    }

    @Override // tq3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        ud4 ud4Var = this.R;
        if (ud4Var != null) {
            ud4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final boolean j() {
        return this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = gl.M(36.0f);
            int M2 = gl.M(27.0f);
            if (f >= this.b0 + M2 && f <= r4 + M) {
                if (f2 >= this.c0 + M2 && f2 <= r7 + M) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                ud4 ud4Var = this.R;
                if (ud4Var != null) {
                    TLRPC.Document document = ud4Var.b;
                    int i2 = ud4Var.a;
                    if (ud4Var.g) {
                        tc4.H(i2).g(document);
                        ud4Var.a();
                    } else if (!ud4Var.f) {
                        tc4.H(i2).Y(document, ud4Var.d, 2, 0);
                        ud4Var.a();
                    }
                    c();
                }
                this.S = false;
                return true;
            }
            if (i == 3) {
                this.S = false;
                return true;
            }
        }
        return z;
    }

    @Override // tq3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.y.o(true, min);
        ud4 ud4Var = this.R;
        if (ud4Var != null) {
            ud4Var.a();
        }
        if (this.Y) {
            n(min >= 1.0f ? 4 : 3, true);
        } else {
            m(min >= 1.0f ? e() : 3);
        }
        this.d.invalidate();
    }

    public final void m(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(y57 y57Var, TLRPC.MessageMedia messageMedia, y57 y57Var2, int i, String str, boolean z) {
        boolean z2;
        boolean z3;
        TLRPC.Document document;
        int i2;
        double d;
        String str2 = this.F;
        this.V = 0;
        this.W = 0;
        this.I = y57Var;
        this.U = messageMedia;
        this.X = false;
        this.Y = false;
        this.H = false;
        this.Z = false;
        this.J = 0.0d;
        this.K = 0;
        this.G = str;
        this.F = null;
        this.R = null;
        int i3 = this.c;
        RadialProgress2 radialProgress2 = this.y;
        ImageReceiver imageReceiver = this.b;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) messageMedia).photo;
                TLRPC.PhotoSize x = tc4.x(photo.sizes, 40, false, null, false);
                TLRPC.PhotoSize x2 = tc4.x(photo.sizes, gl.Z0(false), true, x, true);
                if (x2 != null) {
                    int i4 = x2.w;
                    this.V = i4;
                    int i5 = x2.h;
                    this.W = i5;
                    Locale locale = Locale.US;
                    float f = gl.p;
                    String m = me4.m((int) (i4 / f), (int) (i5 / f), "_");
                    String concat = m.concat("_b");
                    this.F = !TextUtils.isEmpty(str) ? str : y57.U0(messageMedia);
                    z3 = true;
                    imageReceiver.Z(io5.f(x2, photo), m, io5.f(x, photo), concat, null, x2.size, null, y57Var2, 1);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) {
                z3 = true;
                if (messageMedia.geo != null) {
                    if (this.O == null) {
                        wib c = vp3.c((pqb.I.o() ? 3 : 6) * 0.12f, pqb.Gc);
                        this.O = c;
                        c.t = true;
                        this.P = new rj2(c);
                    }
                    if (this.Q == null) {
                        this.Q = this.d.getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                    }
                    this.Z = true;
                    this.V = i;
                    int i6 = (i * 9) / 16;
                    this.W = i6;
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    float f2 = gl.p;
                    imageReceiver.a0(io5.p(g0d.b(geoPoint, (int) (i / f2), (int) (i6 / f2), 15, Math.min(2, (int) Math.ceil(f2)))), null, null, null, this.P, y57Var2, 0);
                    z2 = z3;
                }
            } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (document = ((TLRPC.TL_messageMediaDocument) messageMedia).document) != null) {
                this.R = new ud4(i3, y57Var, document, str);
                this.F = !TextUtils.isEmpty(str) ? str : y57.U0(messageMedia);
                if (y57.J3(document)) {
                    this.Y = true;
                    this.e = y57.x1(document);
                    this.f = y57.v1(document);
                    int i7 = 0;
                    while (true) {
                        if (i7 >= document.attributes.size()) {
                            d = 0.0d;
                            break;
                        }
                        TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i7);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            d = documentAttribute.duration;
                            break;
                        }
                        i7++;
                    }
                    if (y57.W2(document)) {
                        TLRPC.PhotoSize x3 = tc4.x(document.thumbs, gl.M(22.0f), true, null, false);
                        radialProgress2.j(tc4.x(document.thumbs, gl.M(44.0f), true, x3, true), x3, document, this.I);
                    } else {
                        String t0 = y57.t0(document, true);
                        if (TextUtils.isEmpty(t0)) {
                            radialProgress2.i(null, null, null);
                        } else {
                            radialProgress2.h(t0);
                        }
                    }
                    this.J = d;
                    this.h = gl.l0(j() ? MediaController.z().v0.i0 : 0, (int) this.J);
                    z3 = true;
                } else if (y57.J4(document)) {
                    this.K = (int) Math.max(1L, Math.round(y57.H0(document)));
                    this.H = true;
                    TLRPC.PhotoSize x4 = tc4.x(document.thumbs, gl.Z0(false), true, null, true);
                    float f3 = i;
                    TLRPC.PhotoSize x5 = tc4.x(document.thumbs, (int) (f3 / gl.p), false, x4, false);
                    io5 c2 = io5.c(x4, document);
                    io5 c3 = io5.c(x5, document);
                    int i8 = (int) (f3 / gl.p);
                    if (x4 != null) {
                        int i9 = x4.w;
                        this.V = i9;
                        int i10 = x4.h;
                        this.W = i10;
                        if (i9 != 0) {
                            i2 = (i10 * i8) / i9;
                            String m2 = me4.m(i8, i2, "_");
                            z3 = true;
                            imageReceiver.Y(null, m2, c2, m2, c3, m2, null, 0L, null, y57Var2, 0);
                        }
                        i2 = i8;
                        String m22 = me4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m22, c2, m22, c3, m22, null, 0L, null, y57Var2, 0);
                    } else {
                        if (x5 != null) {
                            int i11 = x5.w;
                            this.V = i11;
                            int i12 = x5.h;
                            this.W = i12;
                            if (i11 != 0) {
                                i2 = (i12 * i8) / i11;
                                String m222 = me4.m(i8, i2, "_");
                                z3 = true;
                                imageReceiver.Y(null, m222, c2, m222, c3, m222, null, 0L, null, y57Var2, 0);
                            }
                        }
                        i2 = i8;
                        String m2222 = me4.m(i8, i2, "_");
                        z3 = true;
                        imageReceiver.Y(null, m2222, c2, m2222, c3, m2222, null, 0L, null, y57Var2, 0);
                    }
                } else {
                    z3 = true;
                    this.X = true;
                    this.e = tc4.C(document);
                    String str3 = gl.j0(document.size, false, false) + " " + tc4.B(document);
                    this.h = str3;
                    this.f = str3;
                }
                d(z3);
                z2 = z3;
            }
            this.T = z2;
            if (!z2) {
                imageReceiver.f();
            }
            if (!TextUtils.equals(str2, this.F)) {
                if (!TextUtils.isEmpty(str2)) {
                    vq3.q(i3).v(this);
                }
                if (!TextUtils.isEmpty(this.F)) {
                    vq3.q(i3).a(this.F, null, this);
                }
            }
            if (!this.Y) {
                radialProgress2.i(null, null, null);
                n(4, false);
            }
            p(z);
        }
        z2 = false;
        this.T = z2;
        if (!z2) {
        }
        if (!TextUtils.equals(str2, this.F)) {
        }
        if (!this.Y) {
        }
        p(z);
    }

    public final void p(boolean z) {
        int i;
        if (!this.Y || this.I == null) {
            return;
        }
        y57 y57Var = MediaController.z().v0;
        boolean j = j();
        this.a.a(j, z);
        if (y57Var == null || !j) {
            i = 0;
        } else {
            i = y57Var.i0;
            c1a c1aVar = this.L;
            if (!c1aVar.e) {
                c1aVar.g(y57Var.b0);
                c1aVar.q = y57Var.g0;
            }
            c1aVar.i(y57Var);
        }
        if (this.h0 != i) {
            this.h0 = i;
            this.h = gl.l0(i, (int) this.J);
            d(true);
            this.d.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d0 = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
